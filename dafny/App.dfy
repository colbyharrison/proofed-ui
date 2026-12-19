// Verified application layer.
// GetScreen returns the full screen description. Tap and Edit are the only
// inputs. Compose walks the description and draws it.

include "Parse.dfy"
include "Format.dfy"
include "Bank.dfy"

module {:extern "proofed.ledger.dafny"} BankApp {
  import opened Parse
  import opened Format
  import opened Bank

  datatype Screen = Home | NewAccount | Detail | Journal

  datatype ScreenButton = ScreenButton(caption: string, enabled: bool, tapId: int)

  datatype ScreenField = ScreenField(fieldId: int, caption: string, value: string)

  datatype ScreenDesc = ScreenDesc(
    title: string,
    lines: seq<string>,
    fields: seq<ScreenField>,
    buttons: seq<ScreenButton>
  )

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
  const SelectAccountBase: int := 1000

  const NameFieldId: int := 1
  const LimitFieldId: int := 2
  const AmountFieldId: int := 3
  const TargetFieldId: int := 4
  const HoldFieldId: int := 5

  predicate KnownCommand(tapId: int)
  {
    1 <= tapId <= 13
  }

  predicate KnownField(fieldId: int)
  {
    1 <= fieldId <= 5
  }

  class App {
    var bank: Bank
    var screen: Screen
    var selected: int
    var amountText: string
    var nameText: string
    var limitText: string
    var targetText: string
    var holdText: string
    var message: string

    ghost predicate ValidApp()
      reads this, bank
    {
      bank.ValidBank()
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

    constructor()
      ensures ValidApp()
      ensures screen == Home
      ensures selected == 0
    {
      bank := new Bank();
      screen := Home;
      selected := 0;
      amountText := "";
      nameText := "";
      limitText := "";
      targetText := "";
      holdText := "";
      message := "";
    }

    method AccountButtons() returns (buttons: seq<ScreenButton>)
      requires ValidApp()
      ensures |buttons| == |bank.model.accounts|
      ensures forall i :: 0 <= i < |bank.model.accounts| ==>
        buttons[i].tapId == SelectAccountBase + bank.model.accounts[i].id &&
        buttons[i].enabled &&
        |buttons[i].caption| > 0
      ensures forall i, j :: 0 <= i < j < |buttons| ==> buttons[i].tapId != buttons[j].tapId
    {
      var accounts := bank.model.accounts;
      buttons := [];
      var i := 0;
      while i < |accounts|
        invariant 0 <= i <= |accounts|
        invariant |buttons| == i
        invariant forall j :: 0 <= j < i ==>
          buttons[j].tapId == SelectAccountBase + accounts[j].id &&
          buttons[j].enabled &&
          |buttons[j].caption| > 0
        invariant forall j, k :: 0 <= j < k < i ==> buttons[j].tapId != buttons[k].tapId
      {
        var account := accounts[i];
        NatToStringNonEmpty(account.id);
        var caption := account.name + "  #" + NatToString(account.id);
        buttons := buttons + [ScreenButton(caption, true, SelectAccountBase + account.id)];
        i := i + 1;
      }
    }

    method HomeLines() returns (lines: seq<string>)
      requires ValidApp()
    {
      var accounts := bank.model.accounts;
      lines := [];
      if |accounts| == 0 {
        lines := ["No accounts yet."];
      } else {
        var i := 0;
        while i < |accounts|
          invariant 0 <= i <= |accounts|
        {
          var account := accounts[i];
          if account.status.Open? {
            HoldSumNonNeg(account.holds);
            lines := lines + [
              account.name + "  #" + NatToString(account.id),
              "Balance " + NatToString(account.balance) + "  ·  Available " + NatToString(Available(account))
            ];
          } else {
            lines := lines + [
              account.name + "  #" + NatToString(account.id),
              "Closed"
            ];
          }
          i := i + 1;
        }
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
      var i := 0;
      while i < |account.holds|
        invariant 0 <= i <= |account.holds|
      {
        var hold := account.holds[i];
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

    method FindButton(buttons: seq<ScreenButton>, tapId: int) returns (index: int)
      ensures index < 0 ==> forall i :: 0 <= i < |buttons| ==> buttons[i].tapId != tapId
      ensures index >= 0 ==> 0 <= index < |buttons| && buttons[index].tapId == tapId
    {
      index := -1;
      var i := 0;
      while i < |buttons|
        invariant 0 <= i <= |buttons|
        invariant index < 0 ==> forall j :: 0 <= j < i ==> buttons[j].tapId != tapId
        invariant index >= 0 ==> 0 <= index < i && buttons[index].tapId == tapId
      {
        if buttons[i].tapId == tapId && index < 0 {
          index := i;
        }
        i := i + 1;
      }
    }

    method GetScreen() returns (desc: ScreenDesc)
      requires ValidApp()
      ensures desc.title == "Proofed Bank"
      ensures |desc.buttons| > 0
      ensures forall i :: 0 <= i < |desc.buttons| ==> |desc.buttons[i].caption| > 0
      ensures screen.Home? ==>
        |desc.buttons| >= 4 &&
        desc.buttons[0].tapId == ShowNewAccountId && desc.buttons[0].enabled &&
        desc.buttons[1].tapId == ShowJournalId && desc.buttons[1].enabled &&
        desc.buttons[2].tapId == UndoId &&
        desc.buttons[2].enabled == bank.CanUndo()
      ensures !screen.Home? ==>
        exists i :: 0 <= i < |desc.buttons| &&
          desc.buttons[i].tapId == ShowHomeId &&
          desc.buttons[i].enabled
      ensures screen.Detail? ==>
        |desc.buttons| == 9 &&
        desc.buttons[7].tapId == UndoId &&
        desc.buttons[7].enabled == bank.CanUndo() &&
        desc.buttons[0].enabled == AccountOpen()
      ensures forall i, j :: 0 <= i < j < |desc.buttons| ==>
        desc.buttons[i].tapId != desc.buttons[j].tapId
    {
      var header := HeaderLines();
      if screen.Home? {
        var homeLines := HomeLines();
        var accountButtons := AccountButtons();
        desc := ScreenDesc(
          "Proofed Bank",
          header + homeLines,
          [],
          [
            ScreenButton("New account", true, ShowNewAccountId),
            ScreenButton("Journal", true, ShowJournalId),
            ScreenButton("Undo", bank.CanUndo(), UndoId),
            ScreenButton("Next day", true, NextDayId)
          ] + accountButtons
        );
      } else if screen.NewAccount? {
        desc := ScreenDesc(
          "Proofed Bank",
          header,
          [
            ScreenField(NameFieldId, "Account name", nameText),
            ScreenField(LimitFieldId, "Daily limit", limitText)
          ],
          [
            ScreenButton("Open account", true, SubmitOpenAccountId),
            ScreenButton("Back", true, ShowHomeId)
          ]
        );
        assert desc.buttons[1].tapId == ShowHomeId && desc.buttons[1].enabled;
      } else if screen.Detail? {
        var detailLines := DetailLines();
        var open := AccountOpen();
        desc := ScreenDesc(
          "Proofed Bank",
          header + detailLines,
          [
            ScreenField(AmountFieldId, "Amount", amountText),
            ScreenField(TargetFieldId, "Target account id", targetText),
            ScreenField(HoldFieldId, "Hold id", holdText)
          ],
          [
            ScreenButton("Deposit", open, DepositId),
            ScreenButton("Withdraw", open, WithdrawId),
            ScreenButton("Place hold", open, PlaceHoldId),
            ScreenButton("Transfer", open, TransferId),
            ScreenButton("Capture", open, CaptureHoldId),
            ScreenButton("Release", open, ReleaseHoldId),
            ScreenButton("Close account", open, CloseAccountId),
            ScreenButton("Undo", bank.CanUndo(), UndoId),
            ScreenButton("Back", true, ShowHomeId)
          ]
        );
        assert desc.buttons[8].tapId == ShowHomeId && desc.buttons[8].enabled;
      } else {
        var journalLines := JournalLines();
        desc := ScreenDesc(
          "Proofed Bank",
          header + journalLines,
          [],
          [ScreenButton("Back", true, ShowHomeId)]
        );
        assert desc.buttons[0].tapId == ShowHomeId && desc.buttons[0].enabled;
      }
    }

    method Edit(fieldId: int, text: string)
      requires ValidApp()
      modifies this
      ensures ValidApp()
      ensures bank == old(bank)
      ensures screen == old(screen)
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

    method Tap(tapId: int)
      requires ValidApp()
      modifies this, bank, bank`model, bank`history
      ensures ValidApp()
      ensures tapId == ShowNewAccountId && old(screen).Home? ==> screen == NewAccount
      ensures tapId == ShowJournalId && old(screen).Home? ==> screen == Journal
      ensures tapId == ShowHomeId ==> screen == Home
      ensures tapId == UndoId && !old(bank.CanUndo()) ==>
        bank.model == old(bank.model) && screen == old(screen)
      ensures !KnownCommand(tapId) && tapId < SelectAccountBase + 1 ==>
        screen == old(screen) &&
        selected == old(selected) &&
        bank.model == old(bank.model) &&
        message == old(message)
    {
      var desc := GetScreen();
      var index := FindButton(desc.buttons, tapId);
      if tapId == ShowNewAccountId && screen.Home? {
        assert desc.buttons[0].tapId == tapId && desc.buttons[0].enabled;
        assert index == 0;
      }
      if tapId == ShowJournalId && screen.Home? {
        assert desc.buttons[1].tapId == tapId && desc.buttons[1].enabled;
        assert index == 1;
      }
      if tapId == ShowHomeId && !screen.Home? {
        assert exists i :: (0 <= i < |desc.buttons| &&
          desc.buttons[i].tapId == ShowHomeId && desc.buttons[i].enabled);
        assert index >= 0;
        assert desc.buttons[index].enabled;
      }
      if index < 0 || !desc.buttons[index].enabled {
        return;
      }
      if tapId == ShowNewAccountId {
        screen := NewAccount;
      } else if tapId == ShowJournalId {
        screen := Journal;
      } else if tapId == ShowHomeId {
        screen := Home;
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
            screen := Detail;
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
          screen := Home;
        }
      } else if tapId > SelectAccountBase {
        var id := tapId - SelectAccountBase;
        FindAccountSpec(bank.model.accounts, id);
        if FindAccount(bank.model.accounts, id) >= 0 {
          selected := id;
          screen := Detail;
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
