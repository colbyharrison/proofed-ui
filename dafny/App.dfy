// Verified application layer.
// GetScreen returns the full screen description. Tap, Edit, and SetSlider are
// the only inputs. Compose walks the description and draws it.

include "Parse.dfy"
include "Format.dfy"
include "Bank.dfy"
include "Screen.dfy"

module {:extern "proofed.ledger.dafny"} BankApp {
  import opened Parse
  import opened Format
  import opened Bank
  import opened Screen

  datatype Page =
    | Home
    | NewAccount
    | Detail
    | Journal
    | Deals
    | DealDetail
    | Bounds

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
    1 <= tapId <= 20
  }

  predicate KnownField(fieldId: int)
  {
    1 <= fieldId <= 5
  }

  predicate KnownSlider(sliderId: int)
  {
    sliderId == BonusSliderId || sliderId == TermSliderId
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

    method NavItems() returns (nav: seq<NavItem>)
      requires ValidApp()
      ensures |nav| == 4
      ensures nav[0].tapId == ShowHomeId
      ensures nav[1].tapId == ShowDealsId
      ensures nav[2].tapId == ShowJournalId
      ensures nav[3].tapId == ShowBoundsId
      ensures sheet.NoSheet? ==>
        nav[0].enabled && nav[1].enabled && nav[2].enabled && nav[3].enabled
    {
      var locked := sheet != NoSheet;
      nav := [
        NavItem("Accounts", page.Home? || page.NewAccount? || page.Detail?, !locked, ShowHomeId),
        NavItem("Deals", page.Deals? || page.DealDetail?, !locked, ShowDealsId),
        NavItem("Activity", page.Journal?, !locked, ShowJournalId),
        NavItem("Bounds", page.Bounds?, !locked, ShowBoundsId)
      ];
    }

    method Crumbs() returns (crumbs: seq<string>)
      requires ValidApp()
    {
      if page.Home? {
        crumbs := ["Accounts"];
      } else if page.NewAccount? {
        crumbs := ["Accounts", "New account"];
      } else if page.Detail? {
        crumbs := ["Accounts", "Account"];
      } else if page.Journal? {
        crumbs := ["Activity"];
      } else if page.Deals? {
        crumbs := ["Deals"];
      } else if page.DealDetail? {
        crumbs := ["Deals", DealName(selectedDeal)];
      } else {
        crumbs := ["Bounds"];
      }
    }

    method AccountCards() returns (cards: seq<Card>)
      requires ValidApp()
    {
      var accounts := bank.model.accounts;
      cards := [];
      var i := 0;
      while i < |accounts|
        invariant 0 <= i <= |accounts|
      {
        var account := accounts[i];
        NatToStringNonEmpty(account.id);
        var tap := SelectAccountBase + account.id;
        if account.status.Open? {
          HoldSumNonNeg(account.holds);
          var used := account.withdrawnToday;
          var cap := account.dailyLimit;
          cards := cards + [Card(
            account.name + "  #" + NatToString(account.id),
            [ScreenBadge("Open", Positive)],
            [
              "Balance " + NatToString(account.balance),
              "Available " + NatToString(Available(account))
            ],
            [ScreenProgress("Daily limit used", used, cap)],
            [ScreenButton("Open account", sheet == NoSheet, tap)]
          )];
        } else {
          cards := cards + [Card(
            account.name + "  #" + NatToString(account.id),
            [ScreenBadge("Closed", Neutral)],
            ["Closed"],
            [],
            [ScreenButton("View account", sheet == NoSheet, tap)]
          )];
        }
        i := i + 1;
      }
    }

    method DealCards() returns (cards: seq<Card>)
      requires ValidApp()
    {
      cards := [];
      var ids := [DealHighYield, DealTravel, DealTerm, DealWelcome, DealLoyalty];
      var i := 0;
      while i < |ids|
        invariant 0 <= i <= |ids|
      {
        var id := ids[i];
        if DealVisible(id) {
          var card := DealCard(id);
          cards := cards + [card];
        }
        i := i + 1;
      }
    }

    method DealCard(id: int) returns (card: Card)
      requires ValidApp()
    {
      var openTap := SelectDealBase + id;
      var applyTap := ApplyDealBase + id;
      var watchTap := WatchDealBase + id;
      var canApply := HasOpenAccount() && !Applied(id) && sheet == NoSheet;
      var badges := [ScreenBadge("Bonus " + NatToString(DealBonus(id)), Warning)];
      if Applied(id) {
        badges := badges + [ScreenBadge("Applied", Positive)];
      }
      if id == DealHighYield {
        TotalBalanceNonNeg(bank.model.accounts);
        var total := TotalBalance(bank.model.accounts);
        var shown := if total > 100 then 100 else total;
        card := Card(
          DealName(id),
          badges + [ScreenBadge("New", Positive)],
          ["Unlocks after the bank total reaches 100."],
          [ScreenProgress("Toward unlock", shown, 100)],
          [
            ScreenButton("Open deal", sheet == NoSheet, openTap),
            ScreenButton(if Applied(id) then "Applied" else "Apply", canApply, applyTap)
          ]
        );
      } else if id == DealTravel {
        card := Card(
          DealName(id),
          badges + [ScreenBadge("Limited", Danger)],
          ["Watch the product clip, then apply."],
          [],
          [
            ScreenButton("Watch", sheet == NoSheet, watchTap),
            ScreenButton("Open deal", sheet == NoSheet, openTap),
            ScreenButton(if Applied(id) then "Applied" else "Apply", canApply, applyTap)
          ]
        );
      } else if id == DealTerm {
        card := Card(
          DealName(id),
          badges,
          ["Current term " + NatToString(termMonths) + " months."],
          [],
          [
            ScreenButton("Open deal", sheet == NoSheet, openTap),
            ScreenButton(if Applied(id) then "Applied" else "Apply", canApply, applyTap)
          ]
        );
      } else if id == DealWelcome {
        card := Card(
          DealName(id),
          badges + [ScreenBadge("First account", Neutral)],
          ["Listed only while the bank has no accounts."],
          [],
          [
            ScreenButton("Open deal", sheet == NoSheet, openTap),
            ScreenButton("Apply", false, applyTap)
          ]
        );
      } else {
        card := Card(
          DealName(id),
          badges + [ScreenBadge("Balance 50+", Positive)],
          ["Listed only when the bank total is at least 50."],
          [ScreenProgress("Bank total", if TotalBalance(bank.model.accounts) > 50 then 50 else TotalBalance(bank.model.accounts), 50)],
          [
            ScreenButton("Open deal", sheet == NoSheet, openTap),
            ScreenButton(if Applied(id) then "Applied" else "Apply", canApply, applyTap)
          ]
        );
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

    method EmptySection(title: string, lines: seq<string>) returns (section: Section)
    {
      section := Section(title, lines, [], [], [], [], []);
    }

    method GetScreen() returns (desc: ScreenDesc)
      requires ValidApp()
      ensures desc.title == "Proofed Bank"
      ensures |desc.nav| == 4
      ensures desc.nav[0].tapId == ShowHomeId
      ensures desc.nav[1].tapId == ShowDealsId
      ensures desc.nav[2].tapId == ShowJournalId
      ensures desc.nav[3].tapId == ShowBoundsId
      ensures sheet.NoSheet? ==>
        desc.nav[0].enabled && desc.nav[1].enabled &&
        desc.nav[2].enabled && desc.nav[3].enabled
      ensures |desc.overlay| <= 1
      ensures sheet.NoSheet? <==> |desc.overlay| == 0
      ensures page.Home? && sheet.NoSheet? ==>
        |desc.sections| >= 1 &&
        |desc.sections[0].buttons| >= 1 &&
        desc.sections[0].buttons[0].tapId == ShowNewAccountId &&
        desc.sections[0].buttons[0].enabled
    {
      var nav := NavItems();
      var crumbs := Crumbs();
      var header := HeaderLines();
      var sections: seq<Section> := [];
      if page.Home? {
        var cards := AccountCards();
        var accountLines: seq<string> := if |cards| == 0 then ["No accounts yet."] else [];
        sections := [
          Section(
            "Accounts",
            accountLines,
            cards,
            [],
            [],
            [
              ScreenButton("New account", sheet == NoSheet, ShowNewAccountId),
              ScreenButton("Undo", sheet == NoSheet && bank.CanUndo(), UndoId),
              ScreenButton("Next day", sheet == NoSheet, NextDayId)
            ],
            []
          )
        ];
      } else if page.NewAccount? {
        sections := [
          Section(
            "New account",
            [],
            [],
            [
              ScreenField(NameFieldId, "Account name", nameText),
              ScreenField(LimitFieldId, "Daily limit", limitText)
            ],
            [],
            [
              ScreenButton("Open account", sheet == NoSheet, SubmitOpenAccountId),
              ScreenButton("Back", sheet == NoSheet, ShowHomeId)
            ],
            []
          )
        ];
      } else if page.Detail? {
        var detailLines := DetailLines();
        var holdLines := HoldLines();
        var open := AccountOpen() && sheet == NoSheet;
        sections := [
          Section("Account", detailLines, [], [
            ScreenField(AmountFieldId, "Amount", amountText),
            ScreenField(TargetFieldId, "Target account id", targetText),
            ScreenField(HoldFieldId, "Hold id", holdText)
          ], [], [
            ScreenButton("Deposit", open, DepositId),
            ScreenButton("Withdraw", open, WithdrawId),
            ScreenButton("Place hold", open, PlaceHoldId),
            ScreenButton("Transfer", open, TransferId),
            ScreenButton("Capture", open, CaptureHoldId),
            ScreenButton("Release", open, ReleaseHoldId),
            ScreenButton("Close account", open, CloseAccountId),
            ScreenButton("Undo", sheet == NoSheet && bank.CanUndo(), UndoId),
            ScreenButton("Back", sheet == NoSheet, ShowHomeId)
          ], [])
        ];
        if |holdLines| > 0 {
          var holdsSection := EmptySection("Holds", holdLines);
          sections := sections + [holdsSection];
        }
      } else if page.Journal? {
        var journalLines := JournalLines();
        sections := [
          Section("Journal", journalLines, [], [], [], [
            ScreenButton("Back", sheet == NoSheet, ShowHomeId)
          ], [])
        ];
      } else if page.Deals? {
        var dealCards := DealCards();
        var listingLines: seq<string> :=
          if |dealCards| == 0 then ["No deals match this bonus filter."] else
          ["Each listing can show badges, progress, and different actions."];
        sections := [
          Section(
            "Bonus filter",
            ["Hide deals whose bonus is below this value."],
            [],
            [],
            [ScreenSlider(BonusSliderId, "Minimum bonus", bonusMin, 0, 50)],
            [],
            []
          ),
          Section("Deal listings", listingLines, dealCards, [], [], [], [])
        ];
        if !HasOpenAccount() {
          var eligibility := EmptySection(
            "Eligibility",
            ["Open an account before you can apply for a deal."]
          );
          sections := sections + [eligibility];
        }
      } else if page.DealDetail? {
        var dealLines := [
          DealName(selectedDeal),
          "Bonus " + NatToString(DealBonus(selectedDeal)),
          if Applied(selectedDeal) then "You already applied." else "Not applied yet."
        ];
        var canApply := HasOpenAccount() && !Applied(selectedDeal) && sheet == NoSheet;
        sections := [
          Section("Deal", dealLines, [], [], [], [
            ScreenButton(if Applied(selectedDeal) then "Applied" else "Apply", canApply, ApplyDealBase + selectedDeal),
            ScreenButton("Back", sheet == NoSheet, ShowDealsId)
          ], [])
        ];
        if selectedDeal == DealTravel || selectedDeal == DealHighYield {
          sections := sections + [Section(
            "Product clip",
            ["The core names the poster, overlay text, and play state. It does not name video pixels."],
            [],
            [],
            [],
            [],
            [VideoRegion(
              DealName(selectedDeal) + " poster",
              if videoPlaying then "Playing  ·  " + DealName(selectedDeal) else "Paused  ·  tap Play",
              videoPlaying,
              PlayVideoId,
              PauseVideoId
            )]
          )];
        }
        if selectedDeal == DealTerm {
          sections := sections + [Section(
            "Term",
            ["The slider value lives in the Dafny core."],
            [],
            [],
            [ScreenSlider(TermSliderId, "Term in months", termMonths, 6, 60)],
            [],
            []
          )];
        }
        if Applied(selectedDeal) {
          var appliedSection := EmptySection("Application", ["This deal stays marked applied until you leave the demo."]);
          sections := sections + [appliedSection];
        }
      } else {
        sections := [
          Section(
            "What the description can say",
            [
              "Title, nav, crumbs, sections, cards, badges, progress, fields, sliders, buttons, overlays, and a video region.",
              "The core decides which of those appear."
            ],
            [],
            [],
            [ScreenSlider(TermSliderId, "Sample term", termMonths, 6, 60)],
            [ScreenButton("Show overlay", sheet == NoSheet, OpenBoundsSheetId)],
            [VideoRegion(
              "Bounds poster",
              if videoPlaying then "Playing  ·  frames are not in the description" else "Paused  ·  poster and overlay text only",
              videoPlaying,
              PlayVideoId,
              PauseVideoId
            )]
          ),
          Section(
            "Where the description stops",
            [
              "Continuous drag is sampled into a slider value. The gesture path is not described.",
              "Animation frames, custom drawing, and video frames are not named.",
              "Accessibility beyond the captions in this description is left to the renderer and the OS."
            ],
            [],
            [],
            [],
            [],
            []
          )
        ];
      }

      var overlay: seq<Overlay> := [];
      if sheet.ApplySheet? {
        overlay := [Overlay(
          "Confirm application",
          [
            "Apply for " + DealName(selectedDeal) + "?",
            "This sheet sits on top of the deal. The core owns whether it is open."
          ],
          [],
          [],
          [
            ScreenButton("Confirm", true, ConfirmApplyId),
            ScreenButton("Cancel", true, CancelSheetId)
          ]
        )];
      } else if sheet.BoundsSheet? {
        overlay := [Overlay(
          "Overlay sample",
          [
            "This sheet is part of the screen description.",
            "A swipe to dismiss it would be a renderer gesture, not a described control."
          ],
          [],
          [],
          [ScreenButton("Close", true, CancelSheetId)]
        )];
      }

      desc := ScreenDesc("Proofed Bank", nav, crumbs, header, sections, overlay);
    }

    method FindButton(buttons: seq<ScreenButton>, tapId: int) returns (index: int)
      ensures index < 0 ==> forall i :: 0 <= i < |buttons| ==> buttons[i].tapId != tapId
      ensures index >= 0 ==> 0 <= index < |buttons| && buttons[index].tapId == tapId
      ensures index >= 0 ==> forall j :: 0 <= j < index ==> buttons[j].tapId != tapId
      ensures |buttons| > 0 && buttons[0].tapId == tapId ==> index == 0
    {
      index := -1;
      var i := 0;
      while i < |buttons|
        invariant 0 <= i <= |buttons|
        invariant index < 0 ==> forall j :: 0 <= j < i ==> buttons[j].tapId != tapId
        invariant index >= 0 ==> 0 <= index < i && buttons[index].tapId == tapId
        invariant index >= 0 ==> forall j :: 0 <= j < index ==> buttons[j].tapId != tapId
        invariant |buttons| > 0 && buttons[0].tapId == tapId && i > 0 ==> index == 0
      {
        if buttons[i].tapId == tapId && index < 0 {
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
      ensures tapId == UndoId && !old(bank.CanUndo()) ==>
        bank.model == old(bank.model) && page == old(page)
      ensures (!KnownCommand(tapId) && tapId < SelectAccountBase + 1 &&
        tapId < SelectDealBase + 1 && tapId < ApplyDealBase + 1 && tapId < WatchDealBase + 1) ==>
        page == old(page) &&
        selected == old(selected) &&
        bank.model == old(bank.model) &&
        message == old(message)
    {
      var desc := GetScreen();
      var buttons := AllButtons(desc);
      var index := FindButton(buttons, tapId);
      AllButtonsNavPrefix(desc);
      if sheet.NoSheet? {
        assert buttons[0].tapId == ShowHomeId && buttons[0].enabled;
        assert buttons[1].tapId == ShowDealsId && buttons[1].enabled;
        assert buttons[2].tapId == ShowJournalId && buttons[2].enabled;
      }
      if tapId == ShowNewAccountId && page.Home? && sheet.NoSheet? {
        NavButtonsLength(desc.nav);
        SectionsButtonsPrefix(desc.sections);
        SectionButtonsPrefix(desc.sections[0]);
        assert buttons[4].tapId == ShowNewAccountId && buttons[4].enabled;
      }
      if tapId == ShowHomeId && sheet.NoSheet? {
        assert buttons[0].tapId == tapId && buttons[0].enabled;
        assert index == 0;
        assert buttons[index].enabled;
      }
      if tapId == ShowDealsId && sheet.NoSheet? {
        assert buttons[1].tapId == tapId && buttons[1].enabled;
        assert buttons[0].tapId != tapId;
        assert index == 1;
        assert buttons[index].enabled;
      }
      if tapId == ShowJournalId && sheet.NoSheet? {
        assert buttons[2].tapId == tapId && buttons[2].enabled;
        assert buttons[0].tapId != tapId && buttons[1].tapId != tapId;
        assert index == 2;
        assert buttons[index].enabled;
      }
      if tapId == ShowNewAccountId && page.Home? && sheet.NoSheet? {
        assert buttons[4].tapId == tapId && buttons[4].enabled;
        assert buttons[0].tapId != tapId && buttons[1].tapId != tapId;
        assert buttons[2].tapId != tapId && buttons[3].tapId != tapId;
        assert index == 4;
        assert buttons[index].enabled;
      }
      if index < 0 || !buttons[index].enabled {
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
    {
      var ok, amount := ParsePositive(amountText);
      if !ok {
        message := OutcomeMessage(BadAmount);
      } else {
        var outcome := bank.Deposit(selected, amount);
        message := OutcomeMessage(outcome);
      }
    }

    method ApplyAmountWithdraw()
      requires ValidApp()
      modifies this, bank, bank`model, bank`history
      ensures ValidApp()
    {
      var ok, amount := ParsePositive(amountText);
      if !ok {
        message := OutcomeMessage(BadAmount);
      } else {
        var outcome := bank.Withdraw(selected, amount);
        message := OutcomeMessage(outcome);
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
