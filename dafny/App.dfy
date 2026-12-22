// Verified application layer.
// GetScreen returns a json-render spec. GetScreenJson serializes it.
// Tap, Edit, and SetSlider are the only inputs. Compose draws the JSON.

include "Parse.dfy"
include "Format.dfy"
include "Bank.dfy"
include "Json.dfy"
include "Screen.dfy"

module {:extern "proofed.ledger.dafny"} BankApp {
  import opened Parse
  import opened Format
  import opened Bank
  import opened Json
  import opened Screen

  datatype Page =
    | Home
    | NewAccount
    | Detail
    | Journal
    | Deals
    | DealDetail
    | Bounds
    | Help

  datatype Sheet = NoSheet | ApplySheet | BoundsSheet

  const ShowNewAccountId: int := 1
  const ShowJournalId: int := 2
  const UndoId: int := 3
  const NextDayId: int := 4
  const SubmitOpenAccountId: int := 5
  const ShowHomeId: int := 6
  const DepositId: int := 7
  const WithdrawId: int := 8
  const PlaceHoldId: int := 9
  const TransferId: int := 10
  const CaptureHoldId: int := 11
  const ReleaseHoldId: int := 12
  const CloseAccountId: int := 13
  const ShowDealsId: int := 14
  const ShowBoundsId: int := 15
  const ConfirmApplyId: int := 16
  const CancelSheetId: int := 17
  const PlayVideoId: int := 18
  const PauseVideoId: int := 19
  const OpenBoundsSheetId: int := 20
  const ShowHelpId: int := 21
  const SelectAccountBase: int := 1000
  const SelectDealBase: int := 2000
  const ApplyDealBase: int := 3000
  const WatchDealBase: int := 4000

  const NameFieldId: int := 1
  const LimitFieldId: int := 2
  const AmountFieldId: int := 3
  const TargetFieldId: int := 4
  const HoldFieldId: int := 5

  const BonusSliderId: int := 1
  const TermSliderId: int := 2

  const DealHighYield: int := 1
  const DealTravel: int := 2
  const DealTerm: int := 3
  const DealWelcome: int := 4
  const DealLoyalty: int := 5

  predicate KnownCommand(tapId: int)
  {
    1 <= tapId <= 21
  }

  predicate KnownField(fieldId: int)
  {
    1 <= fieldId <= 5
  }

  predicate KnownSlider(sliderId: int)
  {
    sliderId == BonusSliderId || sliderId == TermSliderId
  }

  class SpecBuilder {
    var elements: seq<(string, Element)>
    var nextId: int

    constructor()
      ensures elements == []
      ensures nextId == 1
    {
      elements := [];
      nextId := 1;
    }

    method Fresh(prefix: string) returns (id: string)
      requires nextId >= 0
      modifies this
      ensures nextId == old(nextId) + 1
      ensures elements == old(elements)
    {
      NatToStringNonEmpty(nextId);
      id := prefix + NatToString(nextId);
      nextId := nextId + 1;
    }

    method Add(id: string, el: Element)
      requires nextId >= 0
      modifies this
      ensures elements == old(elements) + [(id, el)]
      ensures nextId == old(nextId)
      ensures forall t :: old(HasEnabledTapIn(elements, t)) ==> HasEnabledTapIn(elements, t)
      ensures forall t :: old(HasTapIn(elements, t)) ==> HasTapIn(elements, t)
      ensures old(HeadingTextIn(elements)) != "" ==> HeadingTextIn(elements) == old(HeadingTextIn(elements))
      ensures el.typ != "Drawer" && !old(HasTypeIn(elements, "Drawer")) ==> !HasTypeIn(elements, "Drawer")
      ensures old(HasTypeIn(elements, "Drawer")) ==> HasTypeIn(elements, "Drawer")
      ensures el.typ == "Drawer" ==> HasTypeIn(elements, "Drawer")
    {
      elements := elements + [(id, el)];
      forall t | old(HasEnabledTapIn(elements, t))
        ensures HasEnabledTapIn(elements, t)
      {
        HasEnabledTapAppend(old(elements), (id, el), t);
      }
      forall t | old(HasTapIn(elements, t))
        ensures HasTapIn(elements, t)
      {
        HasTapAppend(old(elements), (id, el), t);
      }
      if old(HeadingTextIn(elements)) != "" {
        HeadingTextAppend(old(elements), (id, el));
      }
      HasTypeAppend(old(elements), (id, el), "Drawer");
    }

    method AddFresh(prefix: string, el: Element) returns (id: string)
      requires nextId >= 0
      modifies this
      ensures nextId >= 0
      ensures |elements| == |old(elements)| + 1
      ensures elements == old(elements) + [(id, el)]
      ensures elements[|elements| - 1] == (id, el)
      ensures forall t :: old(HasEnabledTapIn(elements, t)) ==> HasEnabledTapIn(elements, t)
      ensures forall t :: old(HasTapIn(elements, t)) ==> HasTapIn(elements, t)
      ensures old(HeadingTextIn(elements)) != "" ==> HeadingTextIn(elements) == old(HeadingTextIn(elements))
      ensures el.typ != "Drawer" && !old(HasTypeIn(elements, "Drawer")) ==> !HasTypeIn(elements, "Drawer")
      ensures old(HasTypeIn(elements, "Drawer")) ==> HasTypeIn(elements, "Drawer")
      ensures el.typ == "Drawer" ==> HasTypeIn(elements, "Drawer")
    {
      id := Fresh(prefix);
      Add(id, el);
    }

    method AddButton(caption: string, enabled: bool, tapId: int, variant: string) returns (id: string)
      requires nextId >= 0
      modifies this
      ensures nextId >= 0
      ensures HasTapIn(elements, tapId)
      ensures enabled ==> HasEnabledTapIn(elements, tapId)
      ensures forall t :: old(HasEnabledTapIn(elements, t)) ==> HasEnabledTapIn(elements, t)
      ensures forall t :: old(HasTapIn(elements, t)) ==> HasTapIn(elements, t)
      ensures old(HeadingTextIn(elements)) != "" ==> HeadingTextIn(elements) == old(HeadingTextIn(elements))
      ensures !old(HasTypeIn(elements, "Drawer")) ==> !HasTypeIn(elements, "Drawer")
    {
      var el := ButtonEl(caption, enabled, tapId, variant);
      ButtonElTap(caption, enabled, tapId, variant);
      id := AddFresh("btn", el);
      HasTapAppend(old(elements), (id, el), tapId);
      HasEnabledTapAppend(old(elements), (id, el), tapId);
    }

    method AddText(text: string, variant: string) returns (id: string)
      requires nextId >= 0
      modifies this
      ensures nextId >= 0
      ensures forall t :: old(HasEnabledTapIn(elements, t)) ==> HasEnabledTapIn(elements, t)
      ensures forall t :: old(HasTapIn(elements, t)) ==> HasTapIn(elements, t)
      ensures old(HeadingTextIn(elements)) != "" ==> HeadingTextIn(elements) == old(HeadingTextIn(elements))
      ensures !old(HasTypeIn(elements, "Drawer")) ==> !HasTypeIn(elements, "Drawer")
    {
      id := AddFresh("txt", TextEl(text, variant));
    }

    method AddTexts(lines: seq<string>, variant: string) returns (ids: seq<string>)
      requires nextId >= 0
      modifies this
      ensures nextId >= 0
      ensures forall t :: old(HasEnabledTapIn(elements, t)) ==> HasEnabledTapIn(elements, t)
      ensures forall t :: old(HasTapIn(elements, t)) ==> HasTapIn(elements, t)
      ensures old(HeadingTextIn(elements)) != "" ==> HeadingTextIn(elements) == old(HeadingTextIn(elements))
      ensures !old(HasTypeIn(elements, "Drawer")) ==> !HasTypeIn(elements, "Drawer")
      decreases |lines|
    {
      ids := [];
      var i := 0;
      while i < |lines|
        invariant 0 <= i <= |lines|
        invariant forall t :: old(HasEnabledTapIn(elements, t)) ==> HasEnabledTapIn(elements, t)
        invariant forall t :: old(HasTapIn(elements, t)) ==> HasTapIn(elements, t)
        invariant old(HeadingTextIn(elements)) != "" ==> HeadingTextIn(elements) == old(HeadingTextIn(elements))
        invariant !old(HasTypeIn(elements, "Drawer")) ==> !HasTypeIn(elements, "Drawer")
        invariant nextId >= 0
      {
        var id := AddText(lines[i], variant);
        ids := ids + [id];
        i := i + 1;
      }
    }
  }

  class App {
    var bank: Bank
    var page: Page
    var selected: int
    var selectedDeal: int
    var amountText: string
    var nameText: string
    var limitText: string
    var targetText: string
    var holdText: string
    var message: string
    var bonusMin: int
    var termMonths: int
    var videoPlaying: bool
    var sheet: Sheet
    var applied: seq<int>

    ghost predicate ValidApp()
      reads this, bank
    {
      bank.ValidBank() &&
      0 <= bonusMin <= 50 &&
      6 <= termMonths <= 60 &&
      selectedDeal >= 0
    }

    function KindName(kind: EntryKind): string
    {
      match kind
      case Opened => "opened"
      case Closed => "closed"
      case Deposited => "deposit"
      case Withdrew => "withdraw"
      case Transferred => "transfer"
      case Held => "hold"
      case Captured => "capture"
      case Released => "release"
      case DayRolled => "next day"
    }

    function OutcomeMessage(outcome: Outcome): string
    {
      match outcome
      case Success => "Done."
      case UnknownAccount => "That account does not exist."
      case AccountClosed => "That account is closed."
      case BadAmount => "Amounts and limits must be positive whole numbers."
      case EmptyName => "Enter an account name."
      case InsufficientFunds => "Not enough available funds."
      case DailyLimitExceeded => "That would exceed the daily limit."
      case SameAccount => "Choose two different accounts."
      case UnknownHold => "That hold does not exist."
      case BalanceNotZero => "Withdraw or transfer the remaining balance first."
      case HoldsRemain => "Release or capture every hold first."
      case NothingToUndo => "Nothing to undo."
    }

    function DealName(id: int): string
    {
      if id == DealHighYield then "High-yield boost"
      else if id == DealTravel then "Travel card"
      else if id == DealTerm then "Term deposit"
      else if id == DealWelcome then "Welcome credit"
      else if id == DealLoyalty then "Loyalty top-up"
      else "Unknown deal"
    }

    function DealBonus(id: int): int
    {
      if id == DealHighYield then 25
      else if id == DealTravel then 40
      else if id == DealTerm then 10
      else if id == DealWelcome then 15
      else if id == DealLoyalty then 30
      else 0
    }

    function HeaderLines(): seq<string>
      reads this, bank, bank`model
      requires ValidApp()
    {
      var model := bank.model;
      TotalBalanceNonNeg(model.accounts);
      ["Day " + NatToString(model.day) + "  ·  Total " + NatToString(TotalBalance(model.accounts))]
      + (if |message| == 0 then [] else [message])
    }

    function AccountOpen(): bool
      reads this, bank, bank`model
      requires ValidApp()
    {
      var index := FindAccount(bank.model.accounts, selected);
      0 <= index < |bank.model.accounts| && bank.model.accounts[index].status.Open?
    }

    function HasOpenAccount(): bool
      reads this, bank, bank`model
      requires ValidApp()
    {
      HasOpen(bank.model.accounts)
    }

    function HasOpen(accounts: seq<Account>): bool
      decreases |accounts|
    {
      if |accounts| == 0 then false
      else accounts[0].status.Open? || HasOpen(accounts[1..])
    }

    function Applied(id: int): bool
      reads this
    {
      ContainsId(applied, id)
    }

    function ContainsId(ids: seq<int>, id: int): bool
      decreases |ids|
    {
      if |ids| == 0 then false
      else ids[0] == id || ContainsId(ids[1..], id)
    }

    function DealVisible(id: int): bool
      reads this, bank, bank`model
      requires ValidApp()
    {
      DealBonus(id) >= bonusMin &&
      (id != DealWelcome || |bank.model.accounts| == 0) &&
      (id != DealLoyalty || TotalBalance(bank.model.accounts) >= 50)
    }

    function Clamp(n: int, lo: int, hi: int): int
      requires lo <= hi
    {
      if n < lo then lo else if n > hi then hi else n
    }

    function ToneVariant(tone: string): string
    {
      if tone == "positive" then "default"
      else if tone == "danger" then "destructive"
      else if tone == "warning" then "outline"
      else "secondary"
    }

    constructor()
      ensures ValidApp()
      ensures page == Home
      ensures selected == 0
      ensures sheet == NoSheet
    {
      bank := new Bank();
      page := Home;
      selected := 0;
      selectedDeal := 0;
      amountText := "";
      nameText := "";
      limitText := "";
      targetText := "";
      holdText := "";
      message := "";
      bonusMin := 0;
      termMonths := 12;
      videoPlaying := false;
      sheet := NoSheet;
      applied := [];
    }

    method AddNav(b: SpecBuilder) returns (id: string)
      requires ValidApp()
      requires b.nextId >= 0
      modifies b
      ensures b.nextId >= 0
      ensures sheet.NoSheet? ==> HasEnabledTapIn(b.elements, ShowHomeId)
      ensures sheet.NoSheet? ==> HasEnabledTapIn(b.elements, ShowDealsId)
      ensures sheet.NoSheet? ==> HasEnabledTapIn(b.elements, ShowJournalId)
      ensures sheet.NoSheet? ==> HasEnabledTapIn(b.elements, ShowBoundsId)
      ensures sheet.NoSheet? ==> HasEnabledTapIn(b.elements, ShowHelpId)
      ensures forall t :: old(HasEnabledTapIn(b.elements, t)) ==> HasEnabledTapIn(b.elements, t)
      ensures old(HeadingTextIn(b.elements)) != "" ==> HeadingTextIn(b.elements) == old(HeadingTextIn(b.elements))
      ensures !old(HasTypeIn(b.elements, "Drawer")) ==> !HasTypeIn(b.elements, "Drawer")
    {
      var locked := sheet != NoSheet;
      var accounts := b.AddButton("Accounts", !locked, ShowHomeId, if page.Home? || page.NewAccount? || page.Detail? then "primary" else "secondary");
      var deals := b.AddButton("Deals", !locked, ShowDealsId, if page.Deals? || page.DealDetail? then "primary" else "secondary");
      var activity := b.AddButton("Activity", !locked, ShowJournalId, if page.Journal? then "primary" else "secondary");
      var bounds := b.AddButton("Bounds", !locked, ShowBoundsId, if page.Bounds? then "primary" else "secondary");
      var help := b.AddButton("Help", !locked, ShowHelpId, if page.Help? then "primary" else "secondary");
      id := b.AddFresh("nav", GridEl(2, [accounts, deals, activity, bounds, help]));
    }

    method CrumbText() returns (text: string)
      requires ValidApp()
    {
      if page.Home? {
        text := "Accounts";
      } else if page.NewAccount? {
        text := "Accounts  /  New account";
      } else if page.Detail? {
        text := "Accounts  /  Account";
      } else if page.Journal? {
        text := "Activity";
      } else if page.Deals? {
        text := "Deals";
      } else if page.DealDetail? {
        text := "Deals  /  " + DealName(selectedDeal);
      } else if page.Bounds? {
        text := "Bounds";
      } else {
        text := "Help";
      }
    }

    method AddAccountCards(b: SpecBuilder) returns (ids: seq<string>)
      requires ValidApp()
      requires b.nextId >= 0
      modifies b
      ensures b.nextId >= 0
      ensures forall t :: old(HasEnabledTapIn(b.elements, t)) ==> HasEnabledTapIn(b.elements, t)
      ensures old(HeadingTextIn(b.elements)) != "" ==> HeadingTextIn(b.elements) == old(HeadingTextIn(b.elements))
      ensures !old(HasTypeIn(b.elements, "Drawer")) ==> !HasTypeIn(b.elements, "Drawer")
    {
      var accounts := bank.model.accounts;
      ids := [];
      var i := 0;
      while i < |accounts|
        invariant 0 <= i <= |accounts|
        invariant forall t :: old(HasEnabledTapIn(b.elements, t)) ==> HasEnabledTapIn(b.elements, t)
        invariant old(HeadingTextIn(b.elements)) != "" ==> HeadingTextIn(b.elements) == old(HeadingTextIn(b.elements))
        invariant !old(HasTypeIn(b.elements, "Drawer")) ==> !HasTypeIn(b.elements, "Drawer")
        invariant b.nextId >= 0
      {
        var account := accounts[i];
        NatToStringNonEmpty(account.id);
        var tap := SelectAccountBase + account.id;
        var title := b.AddText(account.name + "  #" + NatToString(account.id), "lead");
        var children := [title];
        if account.status.Open? {
          HoldSumNonNeg(account.holds);
          var badge := b.AddFresh("badge", BadgeEl("Open", ToneVariant("positive")));
          var balance := b.AddText("Balance " + NatToString(account.balance), "body");
          var available := b.AddText("Available " + NatToString(Available(account)), "body");
          var progress := b.AddFresh("prog", ProgressEl("Daily limit used", account.withdrawnToday, account.dailyLimit));
          var openBtn := b.AddButton("Open account", sheet == NoSheet, tap, "primary");
          children := children + [badge, balance, available, progress, openBtn];
        } else {
          var badge := b.AddFresh("badge", BadgeEl("Closed", ToneVariant("neutral")));
          var closed := b.AddText("Closed", "body");
          var viewBtn := b.AddButton("View account", sheet == NoSheet, tap, "secondary");
          children := children + [badge, closed, viewBtn];
        }
        var card := b.AddFresh("card", CardEl(account.name + "  #" + NatToString(account.id), children));
        ids := ids + [card];
        i := i + 1;
      }
    }

    method AddDealCard(b: SpecBuilder, id: int) returns (cardId: string)
      requires ValidApp()
      requires b.nextId >= 0
      modifies b
      ensures b.nextId >= 0
      ensures forall t :: old(HasEnabledTapIn(b.elements, t)) ==> HasEnabledTapIn(b.elements, t)
      ensures old(HeadingTextIn(b.elements)) != "" ==> HeadingTextIn(b.elements) == old(HeadingTextIn(b.elements))
      ensures !old(HasTypeIn(b.elements, "Drawer")) ==> !HasTypeIn(b.elements, "Drawer")
    {
      var openTap := SelectDealBase + id;
      var applyTap := ApplyDealBase + id;
      var watchTap := WatchDealBase + id;
      var canApply := HasOpenAccount() && !Applied(id) && sheet == NoSheet;
      var title := b.AddText(DealName(id), "lead");
      var bonus := b.AddFresh("badge", BadgeEl("Bonus " + NatToString(DealBonus(id)), ToneVariant("warning")));
      var children := [title, bonus];
      if Applied(id) {
        var appliedBadge := b.AddFresh("badge", BadgeEl("Applied", ToneVariant("positive")));
        children := children + [appliedBadge];
      }
      if id == DealHighYield {
        TotalBalanceNonNeg(bank.model.accounts);
        var total := TotalBalance(bank.model.accounts);
        var shown := if total > 100 then 100 else total;
        var extra := b.AddFresh("badge", BadgeEl("New", ToneVariant("positive")));
        var line := b.AddText("Unlocks after the bank total reaches 100.", "body");
        var progress := b.AddFresh("prog", ProgressEl("Toward unlock", shown, 100));
        var openBtn := b.AddButton("Open deal", sheet == NoSheet, openTap, "secondary");
        var applyBtn := b.AddButton(if Applied(id) then "Applied" else "Apply", canApply, applyTap, "primary");
        children := children + [extra, line, progress, openBtn, applyBtn];
      } else if id == DealTravel {
        var extra := b.AddFresh("badge", BadgeEl("Limited", ToneVariant("danger")));
        var line := b.AddText("Watch the product clip, then apply.", "body");
        var watchBtn := b.AddButton("Watch", sheet == NoSheet, watchTap, "secondary");
        var openBtn := b.AddButton("Open deal", sheet == NoSheet, openTap, "secondary");
        var applyBtn := b.AddButton(if Applied(id) then "Applied" else "Apply", canApply, applyTap, "primary");
        children := children + [extra, line, watchBtn, openBtn, applyBtn];
      } else if id == DealTerm {
        var line := b.AddText("Current term " + NatToString(termMonths) + " months.", "body");
        var openBtn := b.AddButton("Open deal", sheet == NoSheet, openTap, "secondary");
        var applyBtn := b.AddButton(if Applied(id) then "Applied" else "Apply", canApply, applyTap, "primary");
        children := children + [line, openBtn, applyBtn];
      } else if id == DealWelcome {
        var extra := b.AddFresh("badge", BadgeEl("First account", ToneVariant("neutral")));
        var line := b.AddText("Listed only while the bank has no accounts.", "body");
        var openBtn := b.AddButton("Open deal", sheet == NoSheet, openTap, "secondary");
        var applyBtn := b.AddButton("Apply", false, applyTap, "primary");
        children := children + [extra, line, openBtn, applyBtn];
      } else {
        TotalBalanceNonNeg(bank.model.accounts);
        var total := TotalBalance(bank.model.accounts);
        var extra := b.AddFresh("badge", BadgeEl("Balance 50+", ToneVariant("positive")));
        var line := b.AddText("Listed only when the bank total is at least 50.", "body");
        var progress := b.AddFresh("prog", ProgressEl("Bank total", if total > 50 then 50 else total, 50));
        var openBtn := b.AddButton("Open deal", sheet == NoSheet, openTap, "secondary");
        var applyBtn := b.AddButton(if Applied(id) then "Applied" else "Apply", canApply, applyTap, "primary");
        children := children + [extra, line, progress, openBtn, applyBtn];
      }
      cardId := b.AddFresh("card", CardEl(DealName(id), children));
    }

    method AddDealCards(b: SpecBuilder) returns (ids: seq<string>)
      requires ValidApp()
      requires b.nextId >= 0
      modifies b
      ensures b.nextId >= 0
      ensures forall t :: old(HasEnabledTapIn(b.elements, t)) ==> HasEnabledTapIn(b.elements, t)
      ensures old(HeadingTextIn(b.elements)) != "" ==> HeadingTextIn(b.elements) == old(HeadingTextIn(b.elements))
      ensures !old(HasTypeIn(b.elements, "Drawer")) ==> !HasTypeIn(b.elements, "Drawer")
    {
      ids := [];
      var idsToShow := [DealHighYield, DealTravel, DealTerm, DealWelcome, DealLoyalty];
      var i := 0;
      while i < |idsToShow|
        invariant 0 <= i <= |idsToShow|
        invariant forall t :: old(HasEnabledTapIn(b.elements, t)) ==> HasEnabledTapIn(b.elements, t)
        invariant old(HeadingTextIn(b.elements)) != "" ==> HeadingTextIn(b.elements) == old(HeadingTextIn(b.elements))
        invariant !old(HasTypeIn(b.elements, "Drawer")) ==> !HasTypeIn(b.elements, "Drawer")
        invariant b.nextId >= 0
      {
        var id := idsToShow[i];
        if DealVisible(id) {
          var card := AddDealCard(b, id);
          ids := ids + [card];
        }
        i := i + 1;
      }
    }

    method DetailLines() returns (lines: seq<string>)
      requires ValidApp()
    {
      var index := FindAccount(bank.model.accounts, selected);
      if !(0 <= index < |bank.model.accounts|) {
        lines := ["That account does not exist."];
        return;
      }
      var account := bank.model.accounts[index];
      HoldSumNonNeg(account.holds);
      lines := [
        account.name + "  #" + NatToString(account.id),
        if account.status.Open? then "Open" else "Closed",
        "Balance " + NatToString(account.balance),
        "Available " + NatToString(Available(account)),
        "Held " + NatToString(HoldSum(account.holds)),
        "Daily limit " + NatToString(account.dailyLimit) + "  ·  Withdrawn today " + NatToString(account.withdrawnToday)
      ];
    }

    method HoldLines() returns (lines: seq<string>)
      requires ValidApp()
    {
      var index := FindAccount(bank.model.accounts, selected);
      lines := [];
      if !(0 <= index < |bank.model.accounts|) {
        return;
      }
      var holds := bank.model.accounts[index].holds;
      var i := 0;
      while i < |holds|
        invariant 0 <= i <= |holds|
      {
        var hold := holds[i];
        lines := lines + ["Hold #" + NatToString(hold.id) + ": " + NatToString(hold.amount)];
        i := i + 1;
      }
    }

    method JournalLines() returns (lines: seq<string>)
      requires ValidApp()
    {
      var entries := bank.model.journal;
      if |entries| == 0 {
        lines := ["No journal entries."];
        return;
      }
      lines := [];
      var i := 0;
      while i < |entries|
        invariant 0 <= i <= |entries|
      {
        var entry := entries[i];
        lines := lines + [
          "Day " + NatToString(entry.day) + "  " + KindName(entry.kind) +
          "  acct " + NatToString(entry.accountId) +
          "  other " + NatToString(entry.otherId) +
          "  " + NatToString(entry.amount)
        ];
        i := i + 1;
      }
    }

    method AddVideo(b: SpecBuilder, poster: string, overlay: string) returns (id: string)
      requires ValidApp()
      requires b.nextId >= 0
      modifies b
      ensures b.nextId >= 0
      ensures forall t :: old(HasEnabledTapIn(b.elements, t)) ==> HasEnabledTapIn(b.elements, t)
      ensures old(HeadingTextIn(b.elements)) != "" ==> HeadingTextIn(b.elements) == old(HeadingTextIn(b.elements))
      ensures !old(HasTypeIn(b.elements, "Drawer")) ==> !HasTypeIn(b.elements, "Drawer")
    {
      var action := b.AddButton(
        if videoPlaying then "Pause" else "Play",
        true,
        if videoPlaying then PauseVideoId else PlayVideoId,
        "secondary"
      );
      id := b.AddFresh("video", VideoEl(poster, overlay, videoPlaying, [action]));
    }

    method GetScreen() returns (spec: Spec)
      requires ValidApp()
      ensures spec.root == "page"
      ensures FindElement(spec.elements, "page") >= 0
      ensures HeadingText(spec) == "Proofed Bank"
      ensures sheet.NoSheet? ==> HasEnabledTap(spec, ShowHomeId)
      ensures sheet.NoSheet? ==> HasEnabledTap(spec, ShowDealsId)
      ensures sheet.NoSheet? ==> HasEnabledTap(spec, ShowJournalId)
      ensures sheet.NoSheet? ==> HasEnabledTap(spec, ShowBoundsId)
      ensures sheet.NoSheet? ==> HasEnabledTap(spec, ShowHelpId)
      ensures sheet.NoSheet? <==> !HasType(spec, "Drawer")
      ensures page.Home? && sheet.NoSheet? ==> HasEnabledTap(spec, ShowNewAccountId)
      ensures page.Home? && sheet.NoSheet? ==> HasEnabledTap(spec, NextDayId)
      ensures page.NewAccount? && sheet.NoSheet? ==> HasEnabledTap(spec, SubmitOpenAccountId)
      ensures page.Detail? && AccountOpen() && sheet.NoSheet? ==> HasEnabledTap(spec, DepositId)
      ensures page.Detail? && AccountOpen() && sheet.NoSheet? ==> HasEnabledTap(spec, WithdrawId)
      ensures HasTap(spec, UndoId) || !page.Home?
    {
      var b := new SpecBuilder();
      var title := b.AddFresh("title", HeadingEl("Proofed Bank", "h1"));
      HeadingTextFirst(title, "Proofed Bank", "h1", []);
      assert HeadingTextIn(b.elements) == "Proofed Bank";
      var nav := AddNav(b);
      var crumbs := CrumbText();
      var crumbId := b.AddText(crumbs, "caption");
      var headerIds := b.AddTexts(HeaderLines(), "body");
      var bodyIds: seq<string> := [];

      if page.Home? {
        var cards := AddAccountCards(b);
        var lines: seq<string> := [];
        if |cards| == 0 {
          lines := ["No accounts yet."];
        }
        var lineIds := b.AddTexts(lines, "body");
        var newBtn := b.AddButton("New account", sheet == NoSheet, ShowNewAccountId, "primary");
        var undoBtn := b.AddButton("Undo", sheet == NoSheet && bank.CanUndo(), UndoId, "secondary");
        var nextBtn := b.AddButton("Next day", sheet == NoSheet, NextDayId, "primary");
        var section := b.AddFresh("card", CardEl("Accounts", lineIds + cards + [newBtn, undoBtn, nextBtn]));
        bodyIds := [section];
        if sheet.NoSheet? {
          assert HasEnabledTapIn(b.elements, ShowNewAccountId);
          assert HasEnabledTapIn(b.elements, NextDayId);
        }
        assert HasTapIn(b.elements, UndoId);
      } else if page.NewAccount? {
        var nameField := b.AddFresh("in", InputEl("Account name", "name", nameText, NameFieldId));
        var limitField := b.AddFresh("in", InputEl("Daily limit", "limit", limitText, LimitFieldId));
        var openBtn := b.AddButton("Open account", sheet == NoSheet, SubmitOpenAccountId, "primary");
        var backBtn := b.AddButton("Back", sheet == NoSheet, ShowHomeId, "secondary");
        var section := b.AddFresh("card", CardEl("New account", [nameField, limitField, openBtn, backBtn]));
        bodyIds := [section];
        if sheet.NoSheet? {
          assert HasEnabledTapIn(b.elements, SubmitOpenAccountId);
        }
      } else if page.Detail? {
        var detailLines := DetailLines();
        var holdLines := HoldLines();
        var open := AccountOpen() && sheet == NoSheet;
        var lineIds := b.AddTexts(detailLines, "body");
        var amount := b.AddFresh("in", InputEl("Amount", "amount", amountText, AmountFieldId));
        var target := b.AddFresh("in", InputEl("Target account id", "target", targetText, TargetFieldId));
        var hold := b.AddFresh("in", InputEl("Hold id", "hold", holdText, HoldFieldId));
        var deposit := b.AddButton("Deposit", open, DepositId, "primary");
        var withdraw := b.AddButton("Withdraw", open, WithdrawId, "primary");
        var place := b.AddButton("Place hold", open, PlaceHoldId, "secondary");
        var transfer := b.AddButton("Transfer", open, TransferId, "secondary");
        var capture := b.AddButton("Capture", open, CaptureHoldId, "secondary");
        var release := b.AddButton("Release", open, ReleaseHoldId, "secondary");
        var close := b.AddButton("Close account", open, CloseAccountId, "secondary");
        var undo := b.AddButton("Undo", sheet == NoSheet && bank.CanUndo(), UndoId, "secondary");
        var back := b.AddButton("Back", sheet == NoSheet, ShowHomeId, "secondary");
        var section := b.AddFresh("card", CardEl("Account", lineIds + [amount, target, hold, deposit, withdraw, place, transfer, capture, release, close, undo, back]));
        bodyIds := [section];
        if AccountOpen() && sheet.NoSheet? {
          assert HasEnabledTapIn(b.elements, DepositId);
          assert HasEnabledTapIn(b.elements, WithdrawId);
        }
        if |holdLines| > 0 {
          var holdIds := b.AddTexts(holdLines, "body");
          var holds := b.AddFresh("card", CardEl("Holds", holdIds));
          bodyIds := bodyIds + [holds];
        }
      } else if page.Journal? {
        var journalLines := JournalLines();
        var lineIds := b.AddTexts(journalLines, "body");
        var back := b.AddButton("Back", sheet == NoSheet, ShowHomeId, "secondary");
        var section := b.AddFresh("card", CardEl("Journal", lineIds + [back]));
        bodyIds := [section];
      } else if page.Deals? {
        var filterLine := b.AddText("Hide deals whose bonus is below this value.", "body");
        var slider := b.AddFresh("sld", SliderEl("Minimum bonus", bonusMin, 0, 50, BonusSliderId));
        var filter := b.AddFresh("card", CardEl("Bonus filter", [filterLine, slider]));
        var dealCards := AddDealCards(b);
        var listingLines: seq<string> :=
          if |dealCards| == 0 then ["No deals match this bonus filter."] else
          ["Each listing can show badges, progress, and different actions."];
        var listingLineIds := b.AddTexts(listingLines, "body");
        var listings := b.AddFresh("card", CardEl("Deal listings", listingLineIds + dealCards));
        bodyIds := [filter, listings];
        if !HasOpenAccount() {
          var eligLine := b.AddText("Open an account before you can apply for a deal.", "body");
          var eligibility := b.AddFresh("card", CardEl("Eligibility", [eligLine]));
          bodyIds := bodyIds + [eligibility];
        }
      } else if page.DealDetail? {
        var dealLines := [
          DealName(selectedDeal),
          "Bonus " + NatToString(DealBonus(selectedDeal)),
          if Applied(selectedDeal) then "You already applied." else "Not applied yet."
        ];
        var canApply := HasOpenAccount() && !Applied(selectedDeal) && sheet == NoSheet;
        var lineIds := b.AddTexts(dealLines, "body");
        var apply := b.AddButton(if Applied(selectedDeal) then "Applied" else "Apply", canApply, ApplyDealBase + selectedDeal, "primary");
        var back := b.AddButton("Back", sheet == NoSheet, ShowDealsId, "secondary");
        var section := b.AddFresh("card", CardEl("Deal", lineIds + [apply, back]));
        bodyIds := [section];
        if selectedDeal == DealTravel || selectedDeal == DealHighYield {
          var clipLine := b.AddText("The core names the poster, overlay text, and play state. It does not name video pixels.", "muted");
          var video := AddVideo(
            b,
            DealName(selectedDeal) + " poster",
            if videoPlaying then "Playing  ·  " + DealName(selectedDeal) else "Paused  ·  tap Play"
          );
          var clip := b.AddFresh("card", CardEl("Product clip", [clipLine, video]));
          bodyIds := bodyIds + [clip];
        }
        if selectedDeal == DealTerm {
          var termLine := b.AddText("The slider value lives in the Dafny core.", "body");
          var termSlider := b.AddFresh("sld", SliderEl("Term in months", termMonths, 6, 60, TermSliderId));
          var term := b.AddFresh("card", CardEl("Term", [termLine, termSlider]));
          bodyIds := bodyIds + [term];
        }
        if Applied(selectedDeal) {
          var appliedLine := b.AddText("This deal stays marked applied until you leave the demo.", "body");
          var appliedSection := b.AddFresh("card", CardEl("Application", [appliedLine]));
          bodyIds := bodyIds + [appliedSection];
        }
      } else if page.Bounds? {
        var canLine := b.AddText("Title, nav, crumbs, sections, cards, badges, progress, fields, sliders, buttons, overlays, and a video region.", "body");
        var decideLine := b.AddText("The core decides which of those appear.", "body");
        var sample := b.AddFresh("sld", SliderEl("Sample term", termMonths, 6, 60, TermSliderId));
        var overlayBtn := b.AddButton("Show overlay", sheet == NoSheet, OpenBoundsSheetId, "primary");
        var video := AddVideo(
          b,
          "Bounds poster",
          if videoPlaying then "Playing  ·  frames are not in the description" else "Paused  ·  poster and overlay text only"
        );
        var can := b.AddFresh("card", CardEl("What the description can say", [canLine, decideLine, sample, overlayBtn, video]));
        var stop1 := b.AddText("Continuous drag is sampled into a slider value. The gesture path is not described.", "body");
        var stop2 := b.AddText("Animation frames, custom drawing, and video frames are not named.", "body");
        var stop3 := b.AddText("Accessibility beyond the captions in this description is left to the renderer and the OS.", "body");
        var stop := b.AddFresh("card", CardEl("Where the description stops", [stop1, stop2, stop3]));
        bodyIds := [can, stop];
      } else {
        var alert := b.AddFresh("alert", AlertEl(
          "New layout, same client",
          "This Help page is json-render JSON from Dafny. The Compose client did not change.",
          "info"
        ));
        var intro := b.AddText("A two-column grid of topic cards is a new arrangement of catalog components.", "body");
        var sep := b.AddFresh("sep", SeparatorEl());
        var accountsTitle := b.AddText("Open accounts, deposit, withdraw, hold, and transfer.", "body");
        var accountsCard := b.AddFresh("card", CardEl("Accounts", [accountsTitle]));
        var dealsTitle := b.AddText("Mixed listings, a bonus slider, video, and an apply sheet.", "body");
        var dealsCard := b.AddFresh("card", CardEl("Deals", [dealsTitle]));
        var proofsTitle := b.AddText("Dafny emits the JSON. The client only draws it and sends events back.", "body");
        var proofsCard := b.AddFresh("card", CardEl("Proofs", [proofsTitle]));
        var grid := b.AddFresh("grid", GridEl(2, [accountsCard, dealsCard, proofsCard]));
        var back := b.AddButton("Back", sheet == NoSheet, ShowHomeId, "secondary");
        bodyIds := [alert, intro, sep, grid, back];
      }

      var children := [title, nav, crumbId] + headerIds + bodyIds;
      if sheet.ApplySheet? {
        var line1 := b.AddText("Apply for " + DealName(selectedDeal) + "?", "body");
        var line2 := b.AddText("This sheet sits on top of the deal. The core owns whether it is open.", "body");
        var confirm := b.AddButton("Confirm", true, ConfirmApplyId, "primary");
        var cancel := b.AddButton("Cancel", true, CancelSheetId, "secondary");
        var drawer := b.AddFresh("drawer", DrawerEl("Confirm application", "Confirm this deal application.", [line1, line2, confirm, cancel]));
        children := children + [drawer];
        HasTypeAppend(b.elements[..|b.elements|-1], b.elements[|b.elements|-1], "Drawer");
      } else if sheet.BoundsSheet? {
        var line1 := b.AddText("This sheet is part of the screen description.", "body");
        var line2 := b.AddText("A swipe to dismiss it would be a renderer gesture, not a described control.", "body");
        var close := b.AddButton("Close", true, CancelSheetId, "secondary");
        var drawer := b.AddFresh("drawer", DrawerEl("Overlay sample", "Sample overlay from the core.", [line1, line2, close]));
        children := children + [drawer];
        HasTypeAppend(b.elements[..|b.elements|-1], b.elements[|b.elements|-1], "Drawer");
      }

      var pageId := "page";
      b.Add(pageId, StackEl(children));
      spec := Spec(pageId, b.elements);
      FindElementAppend(b.elements[..|b.elements|-1], "page", b.elements[|b.elements|-1]);
      assert spec.elements[|spec.elements|-1].0 == "page";
      assert HeadingText(spec) == "Proofed Bank";
      if sheet.NoSheet? {
        assert !HasType(spec, "Drawer");
      } else {
        assert HasType(spec, "Drawer");
      }
    }

    method GetScreenJson() returns (json: string)
      requires ValidApp()
      ensures |json| >= 2
      ensures json[0] == '{'
      ensures json[|json| - 1] == '}'
    {
      var spec := GetScreen();
      json := SerializeSpec(spec);
      SerializeSpecBraces(spec);
    }

    method FindButton(buttons: seq<ScreenButton>, tapId: int) returns (index: int)
      ensures index < 0 ==> forall i :: 0 <= i < |buttons| ==> buttons[i].tapId != tapId || !buttons[i].enabled
      ensures index >= 0 ==> 0 <= index < |buttons| && buttons[index].tapId == tapId && buttons[index].enabled
      ensures index >= 0 ==> forall j :: 0 <= j < index ==> buttons[j].tapId != tapId || !buttons[j].enabled
    {
      index := -1;
      var i := 0;
      while i < |buttons|
        invariant 0 <= i <= |buttons|
        invariant index < 0 ==> forall j :: 0 <= j < i ==> buttons[j].tapId != tapId || !buttons[j].enabled
        invariant index >= 0 ==> 0 <= index < i && buttons[index].tapId == tapId && buttons[index].enabled
        invariant index >= 0 ==> forall j :: 0 <= j < index ==> buttons[j].tapId != tapId || !buttons[j].enabled
      {
        if buttons[i].tapId == tapId && buttons[i].enabled && index < 0 {
          index := i;
        }
        i := i + 1;
      }
    }

    method Edit(fieldId: int, text: string)
      requires ValidApp()
      modifies this
      ensures ValidApp()
      ensures bank == old(bank)
      ensures page == old(page)
      ensures selected == old(selected)
      ensures !KnownField(fieldId) ==>
        amountText == old(amountText) &&
        nameText == old(nameText) &&
        limitText == old(limitText) &&
        targetText == old(targetText) &&
        holdText == old(holdText)
      ensures fieldId == NameFieldId ==> nameText == text
      ensures fieldId == LimitFieldId ==> limitText == text
      ensures fieldId == AmountFieldId ==> amountText == text
      ensures fieldId == TargetFieldId ==> targetText == text
      ensures fieldId == HoldFieldId ==> holdText == text
    {
      if fieldId == NameFieldId {
        nameText := text;
      } else if fieldId == LimitFieldId {
        limitText := text;
      } else if fieldId == AmountFieldId {
        amountText := text;
      } else if fieldId == TargetFieldId {
        targetText := text;
      } else if fieldId == HoldFieldId {
        holdText := text;
      }
    }

    method SetSlider(sliderId: int, value: int)
      requires ValidApp()
      modifies this
      ensures ValidApp()
      ensures bank == old(bank)
      ensures page == old(page)
      ensures !KnownSlider(sliderId) ==>
        bonusMin == old(bonusMin) && termMonths == old(termMonths)
      ensures sliderId == BonusSliderId ==> bonusMin == Clamp(value, 0, 50)
      ensures sliderId == TermSliderId ==> termMonths == Clamp(value, 6, 60)
    {
      if sliderId == BonusSliderId {
        bonusMin := Clamp(value, 0, 50);
      } else if sliderId == TermSliderId {
        termMonths := Clamp(value, 6, 60);
      }
    }

    method Tap(tapId: int)
      requires ValidApp()
      modifies this, bank, bank`model, bank`history
      ensures ValidApp()
      ensures tapId == ShowNewAccountId && old(page).Home? && old(sheet).NoSheet? ==> page == NewAccount
      ensures tapId == ShowJournalId && old(sheet).NoSheet? ==> page == Journal
      ensures tapId == ShowHomeId && old(sheet).NoSheet? ==> page == Home
      ensures tapId == ShowDealsId && old(sheet).NoSheet? ==> page == Deals
      ensures tapId == ShowBoundsId && old(sheet).NoSheet? ==> page == Bounds
      ensures tapId == ShowHelpId && old(sheet).NoSheet? ==> page == Help
      ensures tapId == NextDayId && old(page).Home? && old(sheet).NoSheet? ==>
        bank.model.day == old(bank.model).day + 1
      ensures (tapId == DepositId && old(page).Detail? && old(AccountOpen()) && old(sheet).NoSheet? &&
        |old(amountText)| > 0 && AllDigits(old(amountText)) && ParseNat(old(amountText)) > 0) ==>
        TotalBalance(bank.model.accounts) == TotalBalance(old(bank.model).accounts) + ParseNat(old(amountText))
      ensures (tapId == WithdrawId && old(page).Detail? && old(AccountOpen()) && old(sheet).NoSheet? &&
        |old(amountText)| > 0 && AllDigits(old(amountText)) && ParseNat(old(amountText)) > 0 &&
        ParseNat(old(amountText)) <= Available(old(bank.model).accounts[FindAccount(old(bank.model).accounts, old(selected))]) &&
        old(bank.model).accounts[FindAccount(old(bank.model).accounts, old(selected))].withdrawnToday + ParseNat(old(amountText)) <=
          old(bank.model).accounts[FindAccount(old(bank.model).accounts, old(selected))].dailyLimit) ==>
        TotalBalance(bank.model.accounts) == TotalBalance(old(bank.model).accounts) - ParseNat(old(amountText))
      ensures tapId == UndoId && !old(bank.CanUndo()) ==>
        bank.model == old(bank.model) && page == old(page)
      ensures (!KnownCommand(tapId) && tapId < SelectAccountBase + 1 &&
        tapId < SelectDealBase + 1 && tapId < ApplyDealBase + 1 && tapId < WatchDealBase + 1) ==>
        page == old(page) &&
        selected == old(selected) &&
        bank.model == old(bank.model) &&
        message == old(message)
    {
      var spec := GetScreen();
      var buttons := SpecButtons(spec);
      var index := FindButton(buttons, tapId);
      if tapId == ShowHomeId && sheet.NoSheet? {
        HasEnabledTapImpliesButtons(spec.elements, ShowHomeId);
        assert index >= 0 && buttons[index].enabled;
      }
      if tapId == ShowDealsId && sheet.NoSheet? {
        HasEnabledTapImpliesButtons(spec.elements, ShowDealsId);
        assert index >= 0 && buttons[index].enabled;
      }
      if tapId == ShowJournalId && sheet.NoSheet? {
        HasEnabledTapImpliesButtons(spec.elements, ShowJournalId);
        assert index >= 0 && buttons[index].enabled;
      }
      if tapId == ShowNewAccountId && page.Home? && sheet.NoSheet? {
        HasEnabledTapImpliesButtons(spec.elements, ShowNewAccountId);
        assert index >= 0 && buttons[index].enabled;
      }
      if tapId == ShowBoundsId && sheet.NoSheet? {
        HasEnabledTapImpliesButtons(spec.elements, ShowBoundsId);
        assert index >= 0 && buttons[index].enabled;
      }
      if tapId == ShowHelpId && sheet.NoSheet? {
        HasEnabledTapImpliesButtons(spec.elements, ShowHelpId);
        assert index >= 0 && buttons[index].enabled;
      }
      if tapId == NextDayId && page.Home? && sheet.NoSheet? {
        HasEnabledTapImpliesButtons(spec.elements, NextDayId);
        assert index >= 0 && buttons[index].enabled;
      }
      if tapId == SubmitOpenAccountId && page.NewAccount? && sheet.NoSheet? {
        HasEnabledTapImpliesButtons(spec.elements, SubmitOpenAccountId);
        assert index >= 0 && buttons[index].enabled;
      }
      if tapId == DepositId && page.Detail? && AccountOpen() && sheet.NoSheet? {
        HasEnabledTapImpliesButtons(spec.elements, DepositId);
        assert index >= 0 && buttons[index].enabled;
      }
      if tapId == WithdrawId && page.Detail? && AccountOpen() && sheet.NoSheet? {
        HasEnabledTapImpliesButtons(spec.elements, WithdrawId);
        assert index >= 0 && buttons[index].enabled;
      }
      if index < 0 {
        return;
      }
      if tapId == ShowNewAccountId {
        page := NewAccount;
      } else if tapId == ShowJournalId {
        page := Journal;
        videoPlaying := false;
      } else if tapId == ShowHomeId {
        page := Home;
        videoPlaying := false;
      } else if tapId == ShowDealsId {
        page := Deals;
        videoPlaying := false;
      } else if tapId == ShowBoundsId {
        page := Bounds;
      } else if tapId == ShowHelpId {
        page := Help;
        videoPlaying := false;
      } else if tapId == UndoId {
        var outcome := bank.Undo();
        message := OutcomeMessage(outcome);
      } else if tapId == NextDayId {
        var outcome := bank.NextDay();
        message := OutcomeMessage(outcome);
      } else if tapId == SubmitOpenAccountId {
        var limitOk, limit := ParsePositive(limitText);
        if |nameText| == 0 {
          message := OutcomeMessage(EmptyName);
        } else if !limitOk {
          message := OutcomeMessage(BadAmount);
        } else {
          var outcome, id := bank.OpenAccount(nameText, limit);
          message := OutcomeMessage(outcome);
          if outcome.Success? {
            selected := id;
            page := Detail;
            nameText := "";
            limitText := "";
          }
        }
      } else if tapId == DepositId {
        ApplyAmountDeposit();
      } else if tapId == WithdrawId {
        ApplyAmountWithdraw();
      } else if tapId == PlaceHoldId {
        ApplyAmountHold();
      } else if tapId == TransferId {
        var amountOk, amount := ParsePositive(amountText);
        var targetOk, target := ParsePositive(targetText);
        if !amountOk || !targetOk {
          message := OutcomeMessage(BadAmount);
        } else {
          var outcome := bank.Transfer(selected, target, amount);
          message := OutcomeMessage(outcome);
        }
      } else if tapId == CaptureHoldId {
        var ok, holdId := ParsePositive(holdText);
        if !ok {
          message := "Enter a hold id.";
        } else {
          var outcome := bank.CaptureHold(selected, holdId);
          message := OutcomeMessage(outcome);
        }
      } else if tapId == ReleaseHoldId {
        var ok, holdId := ParsePositive(holdText);
        if !ok {
          message := "Enter a hold id.";
        } else {
          var outcome := bank.ReleaseHold(selected, holdId);
          message := OutcomeMessage(outcome);
        }
      } else if tapId == CloseAccountId {
        var outcome := bank.CloseAccount(selected);
        message := OutcomeMessage(outcome);
        if outcome.Success? {
          page := Home;
        }
      } else if tapId == PlayVideoId {
        videoPlaying := true;
      } else if tapId == PauseVideoId {
        videoPlaying := false;
      } else if tapId == OpenBoundsSheetId {
        sheet := BoundsSheet;
      } else if tapId == CancelSheetId {
        sheet := NoSheet;
      } else if tapId == ConfirmApplyId {
        if selectedDeal > 0 && !Applied(selectedDeal) && HasOpenAccount() {
          applied := applied + [selectedDeal];
          message := "Applied for " + DealName(selectedDeal) + ".";
        }
        sheet := NoSheet;
      } else if tapId >= WatchDealBase + 1 {
        var watchId := tapId - WatchDealBase;
        if DealVisible(watchId) {
          selectedDeal := watchId;
          page := DealDetail;
          videoPlaying := true;
        }
      } else if tapId >= ApplyDealBase + 1 {
        var applyId := tapId - ApplyDealBase;
        if DealVisible(applyId) && HasOpenAccount() && !Applied(applyId) {
          selectedDeal := applyId;
          sheet := ApplySheet;
        }
      } else if tapId >= SelectDealBase + 1 {
        var dealId := tapId - SelectDealBase;
        if DealVisible(dealId) {
          selectedDeal := dealId;
          page := DealDetail;
          videoPlaying := false;
        }
      } else if tapId > SelectAccountBase {
        var id := tapId - SelectAccountBase;
        FindAccountSpec(bank.model.accounts, id);
        if FindAccount(bank.model.accounts, id) >= 0 {
          selected := id;
          page := Detail;
        }
      }
    }

    method ApplyAmountDeposit()
      requires ValidApp()
      modifies this, bank, bank`model, bank`history
      ensures ValidApp()
      ensures old(AccountOpen()) && |old(amountText)| > 0 && AllDigits(old(amountText)) && ParseNat(old(amountText)) > 0 ==>
        TotalBalance(bank.model.accounts) == TotalBalance(old(bank.model).accounts) + ParseNat(old(amountText))
    {
      var accountOpen := AccountOpen();
      var previous := bank.model.accounts;
      var text := amountText;
      var ok, amount := ParsePositive(amountText);
      if !ok {
        message := OutcomeMessage(BadAmount);
      } else {
        if accountOpen {
          FindAccountSpec(bank.model.accounts, selected);
          var index := FindAccount(bank.model.accounts, selected);
          assert 0 <= index < |bank.model.accounts|;
          assert bank.model.accounts[index].status.Open?;
        }
        var outcome := bank.Deposit(selected, amount);
        message := OutcomeMessage(outcome);
        if accountOpen {
          assert outcome.Success?;
          assert TotalBalance(bank.model.accounts) == TotalBalance(previous) + ParseNat(text);
        }
      }
    }

    method ApplyAmountWithdraw()
      requires ValidApp()
      modifies this, bank, bank`model, bank`history
      ensures ValidApp()
      ensures (old(AccountOpen()) && |old(amountText)| > 0 && AllDigits(old(amountText)) && ParseNat(old(amountText)) > 0 &&
        ParseNat(old(amountText)) <= Available(old(bank.model).accounts[FindAccount(old(bank.model).accounts, old(selected))]) &&
        old(bank.model).accounts[FindAccount(old(bank.model).accounts, old(selected))].withdrawnToday + ParseNat(old(amountText)) <=
          old(bank.model).accounts[FindAccount(old(bank.model).accounts, old(selected))].dailyLimit) ==>
        TotalBalance(bank.model.accounts) == TotalBalance(old(bank.model).accounts) - ParseNat(old(amountText))
    {
      var accountOpen := AccountOpen();
      var previous := bank.model;
      var accountId := selected;
      var text := amountText;
      var ok, amount := ParsePositive(amountText);
      if !ok {
        message := OutcomeMessage(BadAmount);
      } else {
        if accountOpen {
          FindAccountSpec(previous.accounts, accountId);
          var index := FindAccount(previous.accounts, accountId);
          assert 0 <= index < |previous.accounts|;
          assert previous.accounts[index].status.Open?;
        }
        var outcome := bank.Withdraw(selected, amount);
        message := OutcomeMessage(outcome);
        if accountOpen &&
           amount <= Available(previous.accounts[FindAccount(previous.accounts, accountId)]) &&
           previous.accounts[FindAccount(previous.accounts, accountId)].withdrawnToday + amount <=
             previous.accounts[FindAccount(previous.accounts, accountId)].dailyLimit {
          assert outcome.Success?;
          assert TotalBalance(bank.model.accounts) == TotalBalance(previous.accounts) - ParseNat(text);
        }
      }
    }

    method ApplyAmountHold()
      requires ValidApp()
      modifies this, bank, bank`model, bank`history
      ensures ValidApp()
    {
      var ok, amount := ParsePositive(amountText);
      if !ok {
        message := OutcomeMessage(BadAmount);
      } else {
        var outcome, holdId := bank.PlaceHold(selected, amount);
        message := OutcomeMessage(outcome);
      }
    }
  }
}
