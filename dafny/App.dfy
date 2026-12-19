// Verified application layer: screen state, form text, parsing, and commands.
// Compose renders View and forwards Event. It does not decide bank rules.

include "Parse.dfy"
include "Bank.dfy"

module {:extern "proofed.ledger.dafny"} BankApp {
  import opened Parse
  import opened Bank

  datatype Screen = Home | NewAccount | Detail | Journal

  datatype Event =
    | AmountChanged(text: string)
    | NameChanged(text: string)
    | LimitChanged(text: string)
    | TargetChanged(text: string)
    | HoldChanged(text: string)
    | ShowHome
    | ShowNewAccount
    | ShowJournal
    | SelectAccount(id: int)
    | SubmitOpenAccount
    | Deposit
    | Withdraw
    | Transfer
    | PlaceHold
    | CaptureHold
    | ReleaseHold
    | CloseAccount
    | Undo
    | NextDay

  datatype AccountCard = AccountCard(
    id: int,
    name: string,
    statusOpen: bool,
    balance: int,
    available: int,
    held: int,
    dailyLimit: int,
    withdrawnToday: int
  )

  datatype HoldCard = HoldCard(id: int, amount: int)

  datatype JournalCard = JournalCard(
    kind: string,
    accountId: int,
    otherId: int,
    amount: int,
    day: int
  )

  datatype View = View(
    screen: Screen,
    day: int,
    total: int,
    accounts: seq<AccountCard>,
    selected: int,
    selectedAccount: AccountCard,
    hasSelection: bool,
    holds: seq<HoldCard>,
    journal: seq<JournalCard>,
    amountText: string,
    nameText: string,
    limitText: string,
    targetText: string,
    holdText: string,
    message: string,
    canUndo: bool
  )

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

    function ToCard(a: Account): AccountCard
    {
      AccountCard(
        a.id,
        a.name,
        a.status.Open?,
        a.balance,
        Available(a),
        HoldSum(a.holds),
        a.dailyLimit,
        a.withdrawnToday
      )
    }

    function EmptyCard(): AccountCard
    {
      AccountCard(0, "", false, 0, 0, 0, 0, 0)
    }

    method Cards(accounts: seq<Account>) returns (cards: seq<AccountCard>)
      ensures |cards| == |accounts|
    {
      cards := [];
      var i := 0;
      while i < |accounts|
        invariant 0 <= i <= |accounts|
        invariant |cards| == i
      {
        cards := cards + [ToCard(accounts[i])];
        i := i + 1;
      }
    }

    method HoldCards(holds: seq<Hold>) returns (cards: seq<HoldCard>)
      ensures |cards| == |holds|
    {
      cards := [];
      var i := 0;
      while i < |holds|
        invariant 0 <= i <= |holds|
        invariant |cards| == i
      {
        cards := cards + [HoldCard(holds[i].id, holds[i].amount)];
        i := i + 1;
      }
    }

    method JournalCards(entries: seq<Entry>) returns (cards: seq<JournalCard>)
      ensures |cards| == |entries|
    {
      cards := [];
      var i := 0;
      while i < |entries|
        invariant 0 <= i <= |entries|
        invariant |cards| == i
      {
        cards := cards + [JournalCard(KindName(entries[i].kind), entries[i].accountId, entries[i].otherId, entries[i].amount, entries[i].day)];
        i := i + 1;
      }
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

    method GetView() returns (view: View)
      requires ValidApp()
    {
      var model := bank.model;
      var index := FindAccount(model.accounts, selected);
      var has := 0 <= index < |model.accounts|;
      var card := if has then ToCard(model.accounts[index]) else EmptyCard();
      var holds: seq<HoldCard> := [];
      if has {
        holds := HoldCards(model.accounts[index].holds);
      }
      var accounts := Cards(model.accounts);
      var journal := JournalCards(model.journal);
      view := View(
        screen,
        model.day,
        TotalBalance(model.accounts),
        accounts,
        selected,
        card,
        has,
        holds,
        journal,
        amountText,
        nameText,
        limitText,
        targetText,
        holdText,
        message,
        bank.CanUndo()
      );
    }

    method Handle(event: Event)
      requires ValidApp()
      modifies this, bank, bank`model, bank`history
      ensures ValidApp()
    {
      match event {
        case AmountChanged(text) => amountText := text;
        case NameChanged(text) => nameText := text;
        case LimitChanged(text) => limitText := text;
        case TargetChanged(text) => targetText := text;
        case HoldChanged(text) => holdText := text;
        case ShowHome =>
          screen := Home;
        case ShowNewAccount =>
          screen := NewAccount;
        case ShowJournal =>
          screen := Journal;
        case SelectAccount(id) =>
          selected := id;
          screen := Detail;
        case SubmitOpenAccount =>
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
        case Deposit =>
          var ok, amount := ParsePositive(amountText);
          if !ok {
            message := OutcomeMessage(BadAmount);
          } else {
            var outcome := bank.Deposit(selected, amount);
            message := OutcomeMessage(outcome);
          }
        case Withdraw =>
          var ok, amount := ParsePositive(amountText);
          if !ok {
            message := OutcomeMessage(BadAmount);
          } else {
            var outcome := bank.Withdraw(selected, amount);
            message := OutcomeMessage(outcome);
          }
        case Transfer =>
          var amountOk, amount := ParsePositive(amountText);
          var targetOk, target := ParsePositive(targetText);
          if !amountOk || !targetOk {
            message := OutcomeMessage(BadAmount);
          } else {
            var outcome := bank.Transfer(selected, target, amount);
            message := OutcomeMessage(outcome);
          }
        case PlaceHold =>
          var ok, amount := ParsePositive(amountText);
          if !ok {
            message := OutcomeMessage(BadAmount);
          } else {
            var outcome, holdId := bank.PlaceHold(selected, amount);
            message := OutcomeMessage(outcome);
          }
        case CaptureHold =>
          var ok, holdId := ParsePositive(holdText);
          if !ok {
            message := "Enter a hold id.";
          } else {
            var outcome := bank.CaptureHold(selected, holdId);
            message := OutcomeMessage(outcome);
          }
        case ReleaseHold =>
          var ok, holdId := ParsePositive(holdText);
          if !ok {
            message := "Enter a hold id.";
          } else {
            var outcome := bank.ReleaseHold(selected, holdId);
            message := OutcomeMessage(outcome);
          }
        case CloseAccount =>
          var outcome := bank.CloseAccount(selected);
          message := OutcomeMessage(outcome);
          if outcome.Success? {
            screen := Home;
          }
        case Undo =>
          var outcome := bank.Undo();
          message := OutcomeMessage(outcome);
        case NextDay =>
          var outcome := bank.NextDay();
          message := OutcomeMessage(outcome);
      }
    }
  }
}
