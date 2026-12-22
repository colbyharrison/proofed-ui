// Verified checker for received screens and runner events.
// The checker does not case on component names or screens. It looks at ids,
// children, described ranges, enabled flags, and bank rules.
// A new component is a JSON arrangement of primitives; Dafny stays
// fixed when that arrangement changes.
//
// Check leaves the bank unchanged. Apply of an allowed action updates
// the app and writes the next screen JSON from GetScreenJson. Run
// rejects without changing the bank, and applies only an allowed action.
//
// The mock server and the network are not proved.

include "App.dfy"
include "JsonParse.dfy"

module Checker {
  import opened Json
  import opened JsonParse
  import opened Parse
  import opened Bank
  import BankApp

  datatype Event =
    | Tap(tapId: int)
    | Edit(fieldId: int, text: string)
    | Slide(sliderId: int, value: int)

  datatype CheckResult = CheckResult(ok: bool, reason: string)

  datatype Node = Node(
    id: string,
    props: seq<(string, JsonVal)>,
    children: seq<string>,
    tapId: int,
    fieldId: int,
    sliderId: int,
    hasTap: bool,
    hasField: bool,
    hasSlider: bool
  )

  datatype Screen = Screen(root: string, nodes: seq<Node>)

  function Accept(): CheckResult { CheckResult(true, "") }
  function Reject(reason: string): CheckResult { CheckResult(false, reason) }

  function AsInt(v: JsonVal): (bool, int)
  {
    if v.JInt? then (true, v.n) else (false, 0)
  }

  function AsString(v: JsonVal): (bool, string)
  {
    if v.JStr? then (true, v.s) else (false, "")
  }

  function PropValue(props: seq<(string, JsonVal)>, key: string): JsonVal
    decreases |props|
  {
    if |props| == 0 then JNull
    else if props[0].0 == key then props[0].1
    else PropValue(props[1..], key)
  }

  function StringsFrom(v: JsonVal): (bool, seq<string>)
    decreases v, 0
  {
    if v.JNull? then (true, [])
    else if !v.JArr? then (false, [])
    else StringsFromSeq(v.items)
  }

  function StringsFromSeq(items: seq<JsonVal>): (bool, seq<string>)
    decreases items, 1
  {
    if |items| == 0 then (true, [])
    else if !items[0].JStr? then (false, [])
    else
      var rest := StringsFromSeq(items[1..]);
      if rest.0 then (true, [items[0].s] + rest.1) else (false, [])
  }

  function ParseActionIds(v: JsonVal): (bool, int, int, int, bool, bool, bool)
  {
    if v.JNull? then
      (true, 0, 0, 0, false, false, false)
    else if !v.JObj? then
      (false, 0, 0, 0, false, false, false)
    else
      var nameVal := Field(v.fields, "action");
      var paramsVal := Field(v.fields, "params");
      if !nameVal.JStr? || !(paramsVal.JObj? || paramsVal.JNull?) then
        (false, 0, 0, 0, false, false, false)
      else
        var params := if paramsVal.JObj? then paramsVal.fields else [];
        var name := nameVal.s;
        if name == "tap" then
          var tap := AsInt(Field(params, "tapId"));
          if tap.0 then (true, tap.1, 0, 0, true, false, false)
          else (false, 0, 0, 0, false, false, false)
        else if name == "edit" then
          var field := AsInt(Field(params, "fieldId"));
          if field.0 then (true, 0, field.1, 0, false, true, false)
          else (false, 0, 0, 0, false, false, false)
        else if name == "slide" then
          var slider := AsInt(Field(params, "sliderId"));
          if slider.0 then (true, 0, 0, slider.1, false, false, true)
          else (false, 0, 0, 0, false, false, false)
        else
          (false, 0, 0, 0, false, false, false)
  }

  function ParseNode(id: string, v: JsonVal): (bool, Node)
  {
    if !v.JObj? then
      (false, Node(id, [], [], 0, 0, 0, false, false, false))
    else
      var propsVal := Field(v.fields, "props");
      var props := if propsVal.JObj? then propsVal.fields else [];
      var children := StringsFrom(if HasField(v.fields, "children") then Field(v.fields, "children") else JArr([]));
      var onVal := if HasField(v.fields, "on") then Field(v.fields, "on") else JNull;
      if !children.0 || !(propsVal.JObj? || propsVal.JNull?) || !(onVal.JObj? || onVal.JNull?) then
        (false, Node(id, [], [], 0, 0, 0, false, false, false))
      else
        var press := if onVal.JObj? then Field(onVal.fields, "press") else JNull;
        var change := if onVal.JObj? then Field(onVal.fields, "change") else JNull;
        var pressIds := ParseActionIds(press);
        var changeIds := ParseActionIds(change);
        if !pressIds.0 || !changeIds.0 then
          (false, Node(id, [], [], 0, 0, 0, false, false, false))
        else
          (true, Node(
            id,
            props,
            children.1,
            pressIds.1,
            changeIds.2,
            changeIds.3,
            pressIds.4,
            changeIds.5,
            changeIds.6))
  }

  function ParseNodes(fields: seq<(string, JsonVal)>): (bool, seq<Node>)
    decreases |fields|
  {
    if |fields| == 0 then (true, [])
    else
      var node := ParseNode(fields[0].0, fields[0].1);
      if !node.0 then (false, [])
      else
        var rest := ParseNodes(fields[1..]);
        if rest.0 then (true, [node.1] + rest.1) else (false, [])
  }

  function ScreenFromJson(v: JsonVal): (bool, Screen)
  {
    if !v.JObj? then (false, Screen("", []))
    else
      var root := AsString(Field(v.fields, "root"));
      var elementsVal := Field(v.fields, "elements");
      if !root.0 || !elementsVal.JObj? then (false, Screen("", []))
      else
        var nodes := ParseNodes(elementsVal.fields);
        if nodes.0 then (true, Screen(root.1, nodes.1))
        else (false, Screen("", []))
  }

  function ParseScreen(json: string): (bool, Screen)
  {
    var parsed := ParseJson(json);
    if !parsed.0 then (false, Screen("", []))
    else ScreenFromJson(parsed.1)
  }

  function FindNode(nodes: seq<Node>, id: string): int
    decreases |nodes|
  {
    if |nodes| == 0 then -1
    else if nodes[0].id == id then 0
    else
      var rest := FindNode(nodes[1..], id);
      if rest < 0 then -1 else rest + 1
  }

  function UniqueIds(nodes: seq<Node>): bool
    decreases |nodes|
  {
    |nodes| == 0 ||
    (FindNode(nodes[1..], nodes[0].id) < 0 && UniqueIds(nodes[1..]))
  }

  function ChildrenExist(nodes: seq<Node>, children: seq<string>): bool
    decreases |children|
  {
    |children| == 0 ||
    (FindNode(nodes, children[0]) >= 0 && ChildrenExist(nodes, children[1..]))
  }

  function AllChildrenExist(all: seq<Node>, nodes: seq<Node>): bool
    decreases |nodes|
  {
    |nodes| == 0 ||
    (ChildrenExist(all, nodes[0].children) && AllChildrenExist(all, nodes[1..]))
  }

  function RangeDescribed(node: Node): bool
  {
    var minimum := AsInt(PropValue(node.props, "min"));
    var maximum := AsInt(PropValue(node.props, "max"));
    var value := AsInt(PropValue(node.props, "value"));
    if node.hasSlider then
      minimum.0 && maximum.0 && value.0 &&
      minimum.1 <= maximum.1 &&
      minimum.1 <= value.1 <= maximum.1
    else
      true
  }

  function RangesOk(nodes: seq<Node>): bool
    decreases |nodes|
  {
    |nodes| == 0 || (RangeDescribed(nodes[0]) && RangesOk(nodes[1..]))
  }

  function ScreenOk(screen: Screen): bool
  {
    FindNode(screen.nodes, screen.root) >= 0 &&
    UniqueIds(screen.nodes) &&
    AllChildrenExist(screen.nodes, screen.nodes) &&
    RangesOk(screen.nodes)
  }

  function CheckScreenJson(json: string): CheckResult
  {
    var parsed := ParseScreen(json);
    if !parsed.0 then
      Reject("The payload is not a json-render screen.")
    else if FindNode(parsed.1.nodes, parsed.1.root) < 0 then
      Reject("The screen root id is missing.")
    else if !UniqueIds(parsed.1.nodes) then
      Reject("The screen has a bad or duplicate id.")
    else if !AllChildrenExist(parsed.1.nodes, parsed.1.nodes) then
      Reject("The screen has a bad child id.")
    else if !RangesOk(parsed.1.nodes) then
      Reject("A described range is missing or inconsistent.")
    else
      Accept()
  }

  function FindTap(nodes: seq<Node>, tapId: int): (bool, Node)
    decreases |nodes|
  {
    if |nodes| == 0 then
      (false, Node("", [], [], 0, 0, 0, false, false, false))
    else if nodes[0].hasTap && nodes[0].tapId == tapId then
      (true, nodes[0])
    else
      FindTap(nodes[1..], tapId)
  }

  function FindField(nodes: seq<Node>, fieldId: int): bool
    decreases |nodes|
  {
    |nodes| > 0 &&
    ((nodes[0].hasField && nodes[0].fieldId == fieldId) ||
     FindField(nodes[1..], fieldId))
  }

  function FindSlider(nodes: seq<Node>, sliderId: int): (bool, Node)
    decreases |nodes|
  {
    if |nodes| == 0 then
      (false, Node("", [], [], 0, 0, 0, false, false, false))
    else if nodes[0].hasSlider && nodes[0].sliderId == sliderId then
      (true, nodes[0])
    else
      FindSlider(nodes[1..], sliderId)
  }

  function NodeDisabled(node: Node): bool
  {
    var disabled := PropValue(node.props, "disabled");
    var enabled := PropValue(node.props, "enabled");
    (disabled.JBool? && disabled.b) || (enabled.JBool? && !enabled.b)
  }

  function HasEnabledTap(screen: Screen, tapId: int): bool
  {
    var found := FindTap(screen.nodes, tapId);
    found.0 && !NodeDisabled(found.1)
  }

  function SliderRangeOk(node: Node, value: int): bool
  {
    var minimum := AsInt(PropValue(node.props, "min"));
    var maximum := AsInt(PropValue(node.props, "max"));
    minimum.0 && maximum.0 && minimum.1 <= value <= maximum.1
  }

  function BankSliderRule(sliderId: int, value: int): bool
  {
    if sliderId == BankApp.BonusSliderId then
      0 <= value <= 50
    else if sliderId == BankApp.TermSliderId then
      6 <= value <= 60
    else
      true
  }

  function PositiveAmount(s: string): (bool, int)
  {
    if |s| > 0 && AllDigits(s) && ParseNat(s) > 0 then (true, ParseNat(s)) else (false, 0)
  }

  function SelectedAccount(bank: Bank, selected: int): (bool, Account)
    reads bank, bank`model
  {
    var index := FindAccount(bank.model.accounts, selected);
    if 0 <= index < |bank.model.accounts| then
      (true, bank.model.accounts[index])
    else
      (false, Account(0, "", Status.Closed, 0, [], 0, 0))
  }

  function CheckTapBank(app: BankApp.App, tapId: int): CheckResult
    reads app, app.bank, app.bank`model, app.bank`history
    requires app.ValidApp()
  {
    if tapId == BankApp.UndoId && !app.bank.CanUndo() then
      Reject("Undo would break the bank rule that there is a prior state.")
    else if tapId == BankApp.SubmitOpenAccountId then
      var limit := PositiveAmount(app.limitText);
      if |app.nameText| == 0 then
        Reject("Opening an account requires a name.")
      else if !limit.0 then
        Reject("Opening an account requires a positive daily limit.")
      else
        Accept()
    else if tapId == BankApp.DepositId || tapId == BankApp.WithdrawId ||
            tapId == BankApp.PlaceHoldId || tapId == BankApp.TransferId ||
            tapId == BankApp.CaptureHoldId || tapId == BankApp.ReleaseHoldId ||
            tapId == BankApp.CloseAccountId then
      var selected := SelectedAccount(app.bank, app.selected);
      if !selected.0 then
        Reject("That account does not exist.")
      else if !selected.1.status.Open? then
        Reject("That account is closed.")
      else if tapId == BankApp.CloseAccountId then
        if selected.1.balance != 0 then
          Reject("Closing an account would break the zero-balance rule.")
        else if |selected.1.holds| != 0 then
          Reject("Closing an account would break the no-holds rule.")
        else
          Accept()
      else if tapId == BankApp.CaptureHoldId || tapId == BankApp.ReleaseHoldId then
        var hold := PositiveAmount(app.holdText);
        if !hold.0 then
          Reject("A hold id must be a positive whole number.")
        else if FindHold(selected.1.holds, hold.1) < 0 then
          Reject("That hold does not exist.")
        else
          Accept()
      else
        var amount := PositiveAmount(app.amountText);
        if !amount.0 then
          Reject("Amounts must be positive whole numbers.")
        else if tapId == BankApp.WithdrawId && amount.1 > Available(selected.1) then
          Reject("Withdraw would break the available-funds rule.")
        else if tapId == BankApp.WithdrawId &&
                selected.1.withdrawnToday + amount.1 > selected.1.dailyLimit then
          Reject("Withdraw would break the daily-limit rule.")
        else if tapId == BankApp.PlaceHoldId && amount.1 > Available(selected.1) then
          Reject("A hold would break the available-funds rule.")
        else if tapId == BankApp.TransferId then
          var target := PositiveAmount(app.targetText);
          if !target.0 then
            Reject("A transfer needs a positive target account id.")
          else if target.1 == app.selected then
            Reject("A transfer cannot use the same account twice.")
          else
            var dest := SelectedAccount(app.bank, target.1);
            if !dest.0 then
              Reject("The target account does not exist.")
            else if !dest.1.status.Open? then
              Reject("The target account is closed.")
            else if amount.1 > Available(selected.1) then
              Reject("Transfer would break the available-funds rule.")
            else if selected.1.withdrawnToday + amount.1 > selected.1.dailyLimit then
              Reject("Transfer would break the daily-limit rule.")
            else
              Accept()
        else
          Accept()
    else
      Accept()
  }

  function CheckEvent(screen: Screen, event: Event, app: BankApp.App): CheckResult
    reads app, app.bank, app.bank`model, app.bank`history
    requires app.ValidApp()
  {
    if !ScreenOk(screen) then
      Reject("The current screen is not valid.")
    else
      match event
      case Tap(tapId) =>
        var found := FindTap(screen.nodes, tapId);
        if !found.0 then
          Reject("That tap id is not on the current screen.")
        else if NodeDisabled(found.1) then
          Reject("That action is disabled.")
        else
          CheckTapBank(app, tapId)
      case Edit(fieldId, _) =>
        if !FindField(screen.nodes, fieldId) then
          Reject("That field id is not on the current screen.")
        else
          Accept()
      case Slide(sliderId, value) =>
        var found := FindSlider(screen.nodes, sliderId);
        if !found.0 then
          Reject("That slider id is not on the current screen.")
        else if !SliderRangeOk(found.1, value) then
          Reject("That slider value is outside the described range.")
        else if !BankSliderRule(sliderId, value) then
          Reject("That slider value would break the bank rule for this slider.")
        else
          Accept()
  }

  class Gate {
    var app: BankApp.App
    var screen: Screen
    var json: string
    var ready: bool

    ghost predicate Valid()
      reads this, app, app.bank
    {
      app.ValidApp() &&
      (!ready ==> screen == Screen("", []) && json == "") &&
      (ready ==> ScreenOk(screen) && |json| > 0)
    }

    constructor()
      ensures Valid()
      ensures !ready
      ensures fresh(app)
    {
      app := new BankApp.App();
      screen := Screen("", []);
      json := "";
      ready := false;
    }

    method AcceptScreen(received: string) returns (result: CheckResult)
      requires Valid()
      modifies this
      ensures Valid()
      ensures result.ok ==> ready
      ensures result.ok ==> json == received
      ensures result.ok ==> ScreenOk(screen)
      ensures !result.ok ==> ready == old(ready) && json == old(json) && screen == old(screen)
    {
      var checked := CheckScreenJson(received);
      if !checked.ok {
        result := checked;
        return;
      }
      var parsed := ParseScreen(received);
      screen := parsed.1;
      json := received;
      ready := true;
      result := Accept();
    }

    method Check(event: Event) returns (result: CheckResult)
      requires Valid()
      requires ready
      ensures app.bank.model == old(app.bank.model)
      ensures app.bank.history == old(app.bank.history)
      ensures screen == old(screen)
      ensures json == old(json)
      ensures result == CheckEvent(screen, event, app)
    {
      result := CheckEvent(screen, event, app);
    }

    method Apply(event: Event)
      requires Valid()
      requires ready
      requires CheckEvent(screen, event, app).ok
      modifies this, app, app.bank, app.bank`model, app.bank`history
      ensures Valid()
      ensures ready
      ensures app.ValidApp()
      ensures event.Edit? || event.Slide? ==> app.bank.model == old(app.bank.model)
      ensures event.Edit? && event.fieldId == BankApp.NameFieldId ==> app.nameText == event.text
      ensures event.Edit? && event.fieldId == BankApp.LimitFieldId ==> app.limitText == event.text
      ensures event.Edit? && event.fieldId == BankApp.AmountFieldId ==> app.amountText == event.text
      ensures event.Edit? && event.fieldId == BankApp.TargetFieldId ==> app.targetText == event.text
      ensures event.Edit? && event.fieldId == BankApp.HoldFieldId ==> app.holdText == event.text
      ensures event.Slide? && event.sliderId == BankApp.BonusSliderId ==>
        app.bonusMin == event.value && 0 <= app.bonusMin <= 50
      ensures event.Slide? && event.sliderId == BankApp.TermSliderId ==>
        app.termMonths == event.value && 6 <= app.termMonths <= 60
      ensures event.Tap? && event.tapId == BankApp.ShowHomeId && old(app.sheet).NoSheet? ==>
        app.page == BankApp.Home
      ensures event.Tap? && event.tapId == BankApp.ShowDealsId && old(app.sheet).NoSheet? ==>
        app.page == BankApp.Deals
      ensures event.Tap? && event.tapId == BankApp.ShowJournalId && old(app.sheet).NoSheet? ==>
        app.page == BankApp.Journal
      ensures (event.Tap? && event.tapId == BankApp.ShowNewAccountId &&
        old(app.page).Home? && old(app.sheet).NoSheet?) ==>
        app.page == BankApp.NewAccount
      ensures (event.Tap? && event.tapId == BankApp.NextDayId &&
        old(app.page).Home? && old(app.sheet).NoSheet?) ==>
        app.bank.model.day == old(app.bank.model).day + 1
      ensures (event.Tap? && event.tapId == BankApp.DepositId &&
        old(app.page).Detail? && old(app.AccountOpen()) && old(app.sheet).NoSheet? &&
        PositiveAmount(old(app.amountText)).0) ==>
        TotalBalance(app.bank.model.accounts) ==
          TotalBalance(old(app.bank.model).accounts) + PositiveAmount(old(app.amountText)).1
      ensures (event.Tap? && event.tapId == BankApp.WithdrawId &&
        old(app.page).Detail? && old(app.AccountOpen()) && old(app.sheet).NoSheet? &&
        PositiveAmount(old(app.amountText)).0 &&
        PositiveAmount(old(app.amountText)).1 <=
          Available(old(app.bank.model).accounts[FindAccount(old(app.bank.model).accounts, old(app.selected))]) &&
        old(app.bank.model).accounts[FindAccount(old(app.bank.model).accounts, old(app.selected))].withdrawnToday +
          PositiveAmount(old(app.amountText)).1 <=
          old(app.bank.model).accounts[FindAccount(old(app.bank.model).accounts, old(app.selected))].dailyLimit) ==>
        TotalBalance(app.bank.model.accounts) ==
          TotalBalance(old(app.bank.model).accounts) - PositiveAmount(old(app.amountText)).1
      ensures screen == old(screen)
      ensures |json| >= 2
      ensures json[0] == '{'
      ensures json[|json| - 1] == '}'
    {
      match event {
        case Tap(tapId) =>
          app.Tap(tapId);
        case Edit(fieldId, text) =>
          app.Edit(fieldId, text);
        case Slide(sliderId, value) =>
          SlideRequiresScreenSlider(screen, sliderId, value, app);
          app.SetSlider(sliderId, value);
          if sliderId == BankApp.BonusSliderId {
            assert 0 <= value <= 50;
            assert app.bonusMin == app.Clamp(value, 0, 50);
          }
          if sliderId == BankApp.TermSliderId {
            assert 6 <= value <= 60;
            assert app.termMonths == app.Clamp(value, 6, 60);
          }
      }
      json := app.GetScreenJson();
    }

    method Run(event: Event) returns (result: CheckResult)
      requires Valid()
      requires ready
      modifies this, app, app.bank, app.bank`model, app.bank`history
      ensures Valid()
      ensures ready
      ensures result == old(CheckEvent(screen, event, app))
      ensures !result.ok ==>
        app.bank.model == old(app.bank.model) &&
        app.bank.history == old(app.bank.history) &&
        screen == old(screen) &&
        json == old(json)
      ensures result.ok ==> app.ValidApp()
      ensures result.ok ==> |json| >= 2 && json[0] == '{' && json[|json| - 1] == '}'
      ensures result.ok && (event.Edit? || event.Slide?) ==> app.bank.model == old(app.bank.model)
    {
      result := Check(event);
      if result.ok {
        Apply(event);
      }
    }

    method ScreenJson() returns (current: string)
      requires Valid()
      requires ready
      ensures current == json
    {
      current := json;
    }
  }

  lemma CheckScreenAcceptsWellFormed(json: string)
    ensures CheckScreenJson(json).ok ==>
      ParseScreen(json).0 && ScreenOk(ParseScreen(json).1)
  {
  }

  lemma SlideRequiresScreenSlider(screen: Screen, sliderId: int, value: int, app: BankApp.App)
    requires app.ValidApp()
    requires ScreenOk(screen)
    requires CheckEvent(screen, Slide(sliderId, value), app).ok
    ensures FindSlider(screen.nodes, sliderId).0
    ensures SliderRangeOk(FindSlider(screen.nodes, sliderId).1, value)
    ensures BankSliderRule(sliderId, value)
  {
  }

  lemma DisabledTapRejected(screen: Screen, tapId: int, app: BankApp.App)
    requires app.ValidApp()
    requires ScreenOk(screen)
    requires FindTap(screen.nodes, tapId).0
    requires NodeDisabled(FindTap(screen.nodes, tapId).1)
    ensures !CheckEvent(screen, Tap(tapId), app).ok
  {
  }

  lemma AllowedSlideProducesNextValue(screen: Screen, sliderId: int, value: int, app: BankApp.App)
    requires app.ValidApp()
    requires ScreenOk(screen)
    requires CheckEvent(screen, Slide(sliderId, value), app).ok
    ensures FindSlider(screen.nodes, sliderId).0
    ensures SliderRangeOk(FindSlider(screen.nodes, sliderId).1, value)
    ensures BankSliderRule(sliderId, value)
    ensures sliderId == BankApp.BonusSliderId ==> 0 <= value <= 50
    ensures sliderId == BankApp.TermSliderId ==> 6 <= value <= 60
  {
  }

  lemma AllowedDepositReady(screen: Screen, app: BankApp.App)
    requires app.ValidApp()
    requires ScreenOk(screen)
    requires CheckEvent(screen, Tap(BankApp.DepositId), app).ok
    ensures SelectedAccount(app.bank, app.selected).0
    ensures SelectedAccount(app.bank, app.selected).1.status.Open?
    ensures PositiveAmount(app.amountText).0
  {
  }

  lemma AllowedWithdrawReady(screen: Screen, app: BankApp.App)
    requires app.ValidApp()
    requires ScreenOk(screen)
    requires CheckEvent(screen, Tap(BankApp.WithdrawId), app).ok
    ensures SelectedAccount(app.bank, app.selected).0
    ensures SelectedAccount(app.bank, app.selected).1.status.Open?
    ensures PositiveAmount(app.amountText).0
    ensures PositiveAmount(app.amountText).1 <= Available(SelectedAccount(app.bank, app.selected).1)
    ensures SelectedAccount(app.bank, app.selected).1.withdrawnToday + PositiveAmount(app.amountText).1 <=
      SelectedAccount(app.bank, app.selected).1.dailyLimit
  {
  }
}
