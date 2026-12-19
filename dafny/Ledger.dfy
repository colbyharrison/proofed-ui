// Account ledger core.
//
// Machine-checked laws (dafny verify):
//   1. The balance never goes negative.
//   2. Withdraw fails and leaves state unchanged when the amount exceeds the balance.
//   3. A successful deposit or withdraw changes the balance by exactly the amount.
//   4. Undo restores the previous state.
//   5. Amounts must be positive.

module {:extern "proofed.ledger.dafny"} LedgerCore {

  datatype Snapshot = Snapshot(balance: int, history: seq<int>)

  class Ledger {
    var balance: int
    var history: seq<int>

    ghost predicate Valid()
      reads this
    {
      && balance >= 0
      && (forall i :: 0 <= i < |history| ==> history[i] >= 0)
    }

    ghost function Snap(): Snapshot
      reads this
    {
      Snapshot(balance, history)
    }

    constructor()
      ensures Valid()
      ensures balance == 0
      ensures history == []
    {
      balance := 0;
      history := [];
    }

    function GetBalance(): int
      reads this
      requires Valid()
      ensures GetBalance() >= 0
      ensures GetBalance() == balance
    {
      balance
    }

    function CanUndo(): bool
      reads this
    {
      |history| > 0
    }

    method Deposit(amount: int)
      requires Valid()
      requires amount > 0
      modifies this
      ensures Valid()
      ensures balance == old(balance) + amount
      ensures history == old(history) + [old(balance)]
    {
      history := history + [balance];
      balance := balance + amount;
    }

    method Withdraw(amount: int) returns (ok: bool)
      requires Valid()
      requires amount > 0
      modifies this
      ensures Valid()
      ensures ok <==> amount <= old(balance)
      ensures ok ==> balance == old(balance) - amount
      ensures ok ==> history == old(history) + [old(balance)]
      ensures !ok ==> balance == old(balance)
      ensures !ok ==> history == old(history)
      ensures !ok ==> Snap() == old(Snap())
    {
      if amount > balance {
        ok := false;
      } else {
        history := history + [balance];
        balance := balance - amount;
        ok := true;
      }
    }

    method Undo() returns (undone: bool)
      requires Valid()
      modifies this
      ensures Valid()
      ensures undone <==> |old(history)| > 0
      ensures undone ==> balance == old(history)[|old(history)| - 1]
      ensures undone ==> history == old(history)[..|old(history)| - 1]
      ensures !undone ==> Snap() == old(Snap())
    {
      if |history| == 0 {
        undone := false;
      } else {
        balance := history[|history| - 1];
        history := history[..|history| - 1];
        undone := true;
      }
    }
  }
}
