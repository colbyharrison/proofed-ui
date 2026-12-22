// Multi-account bank core.
//
// Machine-checked laws:
//   - every open account has a non-negative balance
//   - holds never exceed the account balance
//   - available funds are balance minus holds
//   - withdraw, transfer, and hold capture fail and leave state unchanged
//     when funds, status, or the daily limit forbid them
//   - a successful transfer conserves the bank total
//   - closed accounts have zero balance and no holds
//   - undo restores the previous bank model
//   - amounts and daily limits must be positive

module Bank {
  datatype Status = Open | Closed

  datatype Hold = Hold(id: int, amount: int)

  datatype Account = Account(
    id: int,
    name: string,
    status: Status,
    balance: int,
    holds: seq<Hold>,
    dailyLimit: int,
    withdrawnToday: int
  )

  datatype EntryKind =
    | Opened
    | Closed
    | Deposited
    | Withdrew
    | Transferred
    | Held
    | Captured
    | Released
    | DayRolled

  datatype Entry = Entry(
    kind: EntryKind,
    accountId: int,
    otherId: int,
    amount: int,
    day: int
  )

  datatype Model = Model(
    accounts: seq<Account>,
    journal: seq<Entry>,
    nextAccountId: int,
    nextHoldId: int,
    day: int
  )

  datatype Outcome =
    | Success
    | UnknownAccount
    | AccountClosed
    | BadAmount
    | EmptyName
    | InsufficientFunds
    | DailyLimitExceeded
    | SameAccount
    | UnknownHold
    | BalanceNotZero
    | HoldsRemain
    | NothingToUndo

  function HoldSum(holds: seq<Hold>): int
    decreases |holds|
  {
    if |holds| == 0 then 0 else holds[0].amount + HoldSum(holds[1..])
  }

  lemma HoldSumNonNeg(holds: seq<Hold>)
    requires forall i :: 0 <= i < |holds| ==> holds[i].amount > 0
    ensures HoldSum(holds) >= 0
    decreases |holds|
  {
    if |holds| != 0 {
      HoldSumNonNeg(holds[1..]);
    }
  }

  lemma HoldSumAppend(holds: seq<Hold>, h: Hold)
    ensures HoldSum(holds + [h]) == HoldSum(holds) + h.amount
    decreases |holds|
  {
    if |holds| == 0 {
      assert holds + [h] == [h];
      assert ([h])[1..] == [];
    } else {
      assert (holds + [h])[0] == holds[0];
      assert (holds + [h])[1..] == holds[1..] + [h];
      HoldSumAppend(holds[1..], h);
    }
  }

  function RemoveHold(holds: seq<Hold>, holdId: int): seq<Hold>
    decreases |holds|
  {
    if |holds| == 0 then []
    else if holds[0].id == holdId then holds[1..]
    else [holds[0]] + RemoveHold(holds[1..], holdId)
  }

  function FindHold(holds: seq<Hold>, holdId: int): int
    decreases |holds|
  {
    if |holds| == 0 then -1
    else if holds[0].id == holdId then 0
    else
      var rest := FindHold(holds[1..], holdId);
      if rest < 0 then -1 else rest + 1
  }

  lemma FindHoldSpec(holds: seq<Hold>, holdId: int)
    ensures FindHold(holds, holdId) < 0 ==>
      (forall i :: 0 <= i < |holds| ==> holds[i].id != holdId)
    ensures FindHold(holds, holdId) >= 0 ==>
      FindHold(holds, holdId) < |holds| &&
      holds[FindHold(holds, holdId)].id == holdId
    decreases |holds|
  {
    if |holds| != 0 && holds[0].id != holdId {
      FindHoldSpec(holds[1..], holdId);
    }
  }

  lemma RemoveHoldSpec(holds: seq<Hold>, holdId: int, nextHoldId: int)
    requires 0 <= FindHold(holds, holdId) < |holds|
    requires ValidHoldIds(holds, nextHoldId)
    ensures HoldSum(RemoveHold(holds, holdId)) ==
      HoldSum(holds) - holds[FindHold(holds, holdId)].amount
    ensures ValidHoldIds(RemoveHold(holds, holdId), nextHoldId)
    decreases |holds|
  {
    FindHoldSpec(holds, holdId);
    if holds[0].id == holdId {
      assert FindHold(holds, holdId) == 0;
      assert RemoveHold(holds, holdId) == holds[1..];
    } else {
      FindHoldSpec(holds[1..], holdId);
      RemoveHoldSpec(holds[1..], holdId, nextHoldId);
      HoldSumAppend(RemoveHold(holds[1..], holdId), holds[0]);
      assert RemoveHold(holds, holdId) == [holds[0]] + RemoveHold(holds[1..], holdId);
      assert HoldSum(RemoveHold(holds, holdId)) ==
        holds[0].amount + HoldSum(RemoveHold(holds[1..], holdId));
      RemovedHoldIdsStayUnique(holds, holdId);
    }
  }

  lemma IdAbsentFromRemove(holds: seq<Hold>, holdId: int, absentId: int)
    requires forall i :: 0 <= i < |holds| ==> holds[i].id != absentId
    ensures forall i :: 0 <= i < |RemoveHold(holds, holdId)| ==>
      RemoveHold(holds, holdId)[i].id != absentId
    decreases |holds|
  {
    if |holds| != 0 && holds[0].id != holdId {
      IdAbsentFromRemove(holds[1..], holdId, absentId);
    }
  }

  lemma RemovedHoldIdsStayUnique(holds: seq<Hold>, holdId: int)
    requires |holds| > 0
    requires holds[0].id != holdId
    requires forall i, j :: 0 <= i < j < |holds| ==> holds[i].id != holds[j].id
    ensures forall i, j :: 0 <= i < j < |RemoveHold(holds, holdId)| ==>
      RemoveHold(holds, holdId)[i].id != RemoveHold(holds, holdId)[j].id
  {
    assert forall i :: 0 <= i < |holds[1..]| ==> holds[1..][i].id != holds[0].id;
    IdAbsentFromRemove(holds[1..], holdId, holds[0].id);
  }

  function Available(a: Account): int
  {
    a.balance - HoldSum(a.holds)
  }

  function TotalBalance(accounts: seq<Account>): int
    decreases |accounts|
  {
    if |accounts| == 0 then 0
    else accounts[0].balance + TotalBalance(accounts[1..])
  }

  function FindAccount(accounts: seq<Account>, id: int): int
    decreases |accounts|
  {
    if |accounts| == 0 then -1
    else if accounts[0].id == id then 0
    else
      var rest := FindAccount(accounts[1..], id);
      if rest < 0 then -1 else rest + 1
  }

  lemma TotalBalanceAppend(accounts: seq<Account>, account: Account)
    ensures TotalBalance(accounts + [account]) == TotalBalance(accounts) + account.balance
    decreases |accounts|
  {
    if |accounts| == 0 {
      assert accounts + [account] == [account];
      assert ([account])[1..] == [];
    } else {
      assert (accounts + [account])[0] == accounts[0];
      assert (accounts + [account])[1..] == accounts[1..] + [account];
      TotalBalanceAppend(accounts[1..], account);
    }
  }

  lemma UniqueAfterAppend(accounts: seq<Account>, account: Account)
    requires UniqueAccountIds(accounts)
    requires forall i :: 0 <= i < |accounts| ==> accounts[i].id != account.id
    ensures UniqueAccountIds(accounts + [account])
  {
  }

  lemma FindAccountSpec(accounts: seq<Account>, id: int)
    ensures FindAccount(accounts, id) < 0 ==>
      (forall i :: 0 <= i < |accounts| ==> accounts[i].id != id)
    ensures FindAccount(accounts, id) >= 0 ==>
      FindAccount(accounts, id) < |accounts| &&
      accounts[FindAccount(accounts, id)].id == id
    decreases |accounts|
  {
    if |accounts| != 0 && accounts[0].id != id {
      FindAccountSpec(accounts[1..], id);
    }
  }

  predicate ValidHoldIds(holds: seq<Hold>, nextHoldId: int)
  {
    (forall i :: 0 <= i < |holds| ==> holds[i].amount > 0 && 0 < holds[i].id < nextHoldId) &&
    (forall i, j :: 0 <= i < j < |holds| ==> holds[i].id != holds[j].id)
  }

  predicate ValidAccount(a: Account, nextHoldId: int)
  {
    && |a.name| > 0
    && a.id > 0
    && a.dailyLimit > 0
    && a.balance >= 0
    && a.withdrawnToday >= 0
    && a.withdrawnToday <= a.dailyLimit
    && ValidHoldIds(a.holds, nextHoldId)
    && HoldSum(a.holds) <= a.balance
    && (a.status.Closed? ==> a.balance == 0 && a.holds == [])
  }

  predicate UniqueAccountIds(accounts: seq<Account>)
  {
    forall i, j :: 0 <= i < j < |accounts| ==> accounts[i].id != accounts[j].id
  }

  predicate ValidEntry(e: Entry)
  {
    e.accountId >= 0 && e.otherId >= 0 && e.amount >= 0 && e.day >= 0
  }

  predicate ValidJournal(entries: seq<Entry>)
  {
    forall i :: 0 <= i < |entries| ==> ValidEntry(entries[i])
  }

  predicate Valid(m: Model)
  {
    && m.day >= 0
    && m.nextAccountId > 0
    && m.nextHoldId > 0
    && UniqueAccountIds(m.accounts)
    && (forall i :: 0 <= i < |m.accounts| ==>
          m.accounts[i].id < m.nextAccountId &&
          ValidAccount(m.accounts[i], m.nextHoldId))
    && ValidJournal(m.journal)
  }

  lemma TotalBalanceNonNeg(accounts: seq<Account>)
    requires forall i :: 0 <= i < |accounts| ==> accounts[i].balance >= 0
    ensures TotalBalance(accounts) >= 0
    decreases |accounts|
  {
    if |accounts| != 0 {
      TotalBalanceNonNeg(accounts[1..]);
    }
  }

  lemma JournalAppend(entries: seq<Entry>, entry: Entry)
    requires ValidJournal(entries)
    requires ValidEntry(entry)
    ensures ValidJournal(entries + [entry])
  {
  }

  function EmptyModel(): Model
  {
    Model([], [], 1, 1, 0)
  }

  lemma EmptyValid()
    ensures Valid(EmptyModel())
  {
  }

  function ReplaceAccount(accounts: seq<Account>, index: int, updated: Account): seq<Account>
    requires 0 <= index < |accounts|
  {
    accounts[index := updated]
  }

  lemma ReplaceKeepsIds(accounts: seq<Account>, index: int, updated: Account)
    requires 0 <= index < |accounts|
    requires updated.id == accounts[index].id
    requires UniqueAccountIds(accounts)
    ensures UniqueAccountIds(ReplaceAccount(accounts, index, updated))
    ensures |ReplaceAccount(accounts, index, updated)| == |accounts|
    ensures forall i :: 0 <= i < |accounts| && i != index ==>
      ReplaceAccount(accounts, index, updated)[i] == accounts[i]
    ensures ReplaceAccount(accounts, index, updated)[index] == updated
  {
  }

  lemma TotalAfterReplace(accounts: seq<Account>, index: int, updated: Account)
    requires 0 <= index < |accounts|
    ensures TotalBalance(ReplaceAccount(accounts, index, updated)) ==
      TotalBalance(accounts) - accounts[index].balance + updated.balance
    decreases |accounts|
  {
    if index == 0 {
      assert ReplaceAccount(accounts, index, updated)[0] == updated;
      assert ReplaceAccount(accounts, index, updated)[1..] == accounts[1..];
    } else {
      assert ReplaceAccount(accounts, index, updated)[0] == accounts[0];
      assert ReplaceAccount(accounts, index, updated)[1..] ==
        ReplaceAccount(accounts[1..], index - 1, updated);
      TotalAfterReplace(accounts[1..], index - 1, updated);
    }
  }

  lemma FindAfterReplace(accounts: seq<Account>, index: int, updated: Account, id: int)
    requires 0 <= index < |accounts|
    requires updated.id == accounts[index].id
    ensures FindAccount(ReplaceAccount(accounts, index, updated), id) ==
      FindAccount(accounts, id)
    decreases |accounts|
  {
    if |accounts| == 0 {
    } else if index == 0 {
      if accounts[0].id == id {
      } else {
        assert ReplaceAccount(accounts, index, updated)[1..] == accounts[1..];
      }
    } else {
      if accounts[0].id == id {
      } else {
        FindAfterReplace(accounts[1..], index - 1, updated, id);
      }
    }
  }

  class Bank {
    var model: Model
    var history: seq<Model>

    ghost predicate ValidBank()
      reads this
    {
      Valid(model) &&
      (forall i :: 0 <= i < |history| ==> Valid(history[i]))
    }

    constructor()
      ensures ValidBank()
      ensures model == EmptyModel()
      ensures history == []
    {
      EmptyValid();
      model := EmptyModel();
      history := [];
    }

    function GetModel(): Model
      reads this
    {
      model
    }

    function CanUndo(): bool
      reads this
    {
      |history| > 0
    }

    method Remember()
      requires ValidBank()
      modifies this
      ensures ValidBank()
      ensures history == old(history) + [old(model)]
      ensures model == old(model)
    {
      history := history + [model];
    }

    method Undo() returns (outcome: Outcome)
      requires ValidBank()
      modifies this
      ensures ValidBank()
      ensures outcome.Success? <==> |old(history)| > 0
      ensures outcome.Success? ==> model == old(history)[|old(history)| - 1]
      ensures outcome.Success? ==> history == old(history)[..|old(history)| - 1]
      ensures !outcome.Success? ==> outcome.NothingToUndo?
      ensures !outcome.Success? ==> model == old(model) && history == old(history)
    {
      if |history| == 0 {
        outcome := NothingToUndo;
      } else {
        model := history[|history| - 1];
        history := history[..|history| - 1];
        outcome := Success;
      }
    }

    method OpenAccount(name: string, dailyLimit: int) returns (outcome: Outcome, id: int)
      requires ValidBank()
      modifies this
      ensures ValidBank()
      ensures outcome.Success? ==> id == old(model).nextAccountId
      ensures outcome.Success? ==> model.nextAccountId == old(model).nextAccountId + 1
      ensures outcome.Success? ==> |model.accounts| == |old(model).accounts| + 1
      ensures outcome.Success? ==> TotalBalance(model.accounts) == TotalBalance(old(model).accounts)
      ensures !outcome.Success? ==> model == old(model) && history == old(history)
      ensures !outcome.Success? ==> id == 0
    {
      id := 0;
      if |name| == 0 {
        outcome := EmptyName;
        return;
      }
      if dailyLimit <= 0 {
        outcome := BadAmount;
        return;
      }
      Remember();
      var account := Account(model.nextAccountId, name, Open, 0, [], dailyLimit, 0);
      TotalBalanceAppend(model.accounts, account);
      UniqueAfterAppend(model.accounts, account);
      JournalAppend(model.journal, Entry(Opened, account.id, 0, dailyLimit, model.day));
      model := model.(
        accounts := model.accounts + [account],
        journal := model.journal + [Entry(Opened, account.id, 0, dailyLimit, model.day)],
        nextAccountId := model.nextAccountId + 1
      );
      id := account.id;
      outcome := Success;
    }

    method CloseAccount(id: int) returns (outcome: Outcome)
      requires ValidBank()
      modifies this
      ensures ValidBank()
      ensures !outcome.Success? ==> model == old(model) && history == old(history)
    {
      FindAccountSpec(model.accounts, id);
      var index := FindAccount(model.accounts, id);
      if index < 0 {
        outcome := UnknownAccount;
        return;
      }
      var account := model.accounts[index];
      if account.status.Closed? {
        outcome := AccountClosed;
        return;
      }
      if |account.holds| != 0 {
        outcome := HoldsRemain;
        return;
      }
      if account.balance != 0 {
        outcome := BalanceNotZero;
        return;
      }
      Remember();
      var updated := account.(status := Status.Closed);
      ReplaceKeepsIds(model.accounts, index, updated);
      JournalAppend(model.journal, Entry(EntryKind.Closed, id, 0, 0, model.day));
      model := model.(
        accounts := ReplaceAccount(model.accounts, index, updated),
        journal := model.journal + [Entry(EntryKind.Closed, id, 0, 0, model.day)]
      );
      outcome := Success;
    }

    method Deposit(id: int, amount: int) returns (outcome: Outcome)
      requires ValidBank()
      modifies this
      ensures ValidBank()
      ensures outcome.Success? ==> TotalBalance(model.accounts) == TotalBalance(old(model).accounts) + amount
      ensures !outcome.Success? ==> model == old(model) && history == old(history)
      ensures (amount > 0 &&
        0 <= FindAccount(old(model).accounts, id) < |old(model).accounts| &&
        old(model).accounts[FindAccount(old(model).accounts, id)].status.Open?) ==>
        outcome.Success?
    {
      if amount <= 0 {
        outcome := BadAmount;
        return;
      }
      FindAccountSpec(model.accounts, id);
      var index := FindAccount(model.accounts, id);
      if index < 0 {
        outcome := UnknownAccount;
        return;
      }
      var account := model.accounts[index];
      if account.status.Closed? {
        outcome := AccountClosed;
        return;
      }
      Remember();
      var updated := account.(balance := account.balance + amount);
      ReplaceKeepsIds(model.accounts, index, updated);
      TotalAfterReplace(model.accounts, index, updated);
      HoldSumNonNeg(updated.holds);
      JournalAppend(model.journal, Entry(Deposited, id, 0, amount, model.day));
      model := model.(
        accounts := ReplaceAccount(model.accounts, index, updated),
        journal := model.journal + [Entry(Deposited, id, 0, amount, model.day)]
      );
      outcome := Success;
    }

    method Withdraw(id: int, amount: int) returns (outcome: Outcome)
      requires ValidBank()
      modifies this
      ensures ValidBank()
      ensures outcome.Success? ==> TotalBalance(model.accounts) == TotalBalance(old(model).accounts) - amount
      ensures !outcome.Success? ==> model == old(model) && history == old(history)
      ensures (amount > 0 &&
        0 <= FindAccount(old(model).accounts, id) < |old(model).accounts| &&
        old(model).accounts[FindAccount(old(model).accounts, id)].status.Open? &&
        amount <= Available(old(model).accounts[FindAccount(old(model).accounts, id)]) &&
        old(model).accounts[FindAccount(old(model).accounts, id)].withdrawnToday + amount <=
          old(model).accounts[FindAccount(old(model).accounts, id)].dailyLimit) ==>
        outcome.Success?
    {
      if amount <= 0 {
        outcome := BadAmount;
        return;
      }
      FindAccountSpec(model.accounts, id);
      var index := FindAccount(model.accounts, id);
      if index < 0 {
        outcome := UnknownAccount;
        return;
      }
      var account := model.accounts[index];
      if account.status.Closed? {
        outcome := AccountClosed;
        return;
      }
      HoldSumNonNeg(account.holds);
      if amount > Available(account) {
        outcome := InsufficientFunds;
        return;
      }
      if account.withdrawnToday + amount > account.dailyLimit {
        outcome := DailyLimitExceeded;
        return;
      }
      Remember();
      var updated := account.(
        balance := account.balance - amount,
        withdrawnToday := account.withdrawnToday + amount
      );
      ReplaceKeepsIds(model.accounts, index, updated);
      TotalAfterReplace(model.accounts, index, updated);
      JournalAppend(model.journal, Entry(Withdrew, id, 0, amount, model.day));
      model := model.(
        accounts := ReplaceAccount(model.accounts, index, updated),
        journal := model.journal + [Entry(Withdrew, id, 0, amount, model.day)]
      );
      outcome := Success;
    }

    method Transfer(fromId: int, toId: int, amount: int) returns (outcome: Outcome)
      requires ValidBank()
      modifies this
      ensures ValidBank()
      ensures outcome.Success? ==> TotalBalance(model.accounts) == TotalBalance(old(model).accounts)
      ensures !outcome.Success? ==> model == old(model) && history == old(history)
    {
      if amount <= 0 {
        outcome := BadAmount;
        return;
      }
      if fromId == toId {
        outcome := SameAccount;
        return;
      }
      FindAccountSpec(model.accounts, fromId);
      FindAccountSpec(model.accounts, toId);
      var fromIndex := FindAccount(model.accounts, fromId);
      var toIndex := FindAccount(model.accounts, toId);
      if fromIndex < 0 || toIndex < 0 {
        outcome := UnknownAccount;
        return;
      }
      var source := model.accounts[fromIndex];
      var dest := model.accounts[toIndex];
      if source.status.Closed? || dest.status.Closed? {
        outcome := AccountClosed;
        return;
      }
      HoldSumNonNeg(source.holds);
      if amount > Available(source) {
        outcome := InsufficientFunds;
        return;
      }
      if source.withdrawnToday + amount > source.dailyLimit {
        outcome := DailyLimitExceeded;
        return;
      }
      Remember();
      var source2 := source.(
        balance := source.balance - amount,
        withdrawnToday := source.withdrawnToday + amount
      );
      ReplaceKeepsIds(model.accounts, fromIndex, source2);
      TotalAfterReplace(model.accounts, fromIndex, source2);
      FindAfterReplace(model.accounts, fromIndex, source2, toId);
      var mid := ReplaceAccount(model.accounts, fromIndex, source2);
      var dest2 := dest.(balance := dest.balance + amount);
      assert mid[toIndex] == dest;
      ReplaceKeepsIds(mid, toIndex, dest2);
      TotalAfterReplace(mid, toIndex, dest2);
      HoldSumNonNeg(dest2.holds);
      JournalAppend(model.journal, Entry(Transferred, fromId, toId, amount, model.day));
      model := model.(
        accounts := ReplaceAccount(mid, toIndex, dest2),
        journal := model.journal + [Entry(Transferred, fromId, toId, amount, model.day)]
      );
      outcome := Success;
    }

    method PlaceHold(id: int, amount: int) returns (outcome: Outcome, holdId: int)
      requires ValidBank()
      modifies this
      ensures ValidBank()
      ensures outcome.Success? ==> TotalBalance(model.accounts) == TotalBalance(old(model).accounts)
      ensures outcome.Success? ==> holdId == old(model).nextHoldId
      ensures !outcome.Success? ==> model == old(model) && history == old(history)
      ensures !outcome.Success? ==> holdId == 0
    {
      holdId := 0;
      if amount <= 0 {
        outcome := BadAmount;
        return;
      }
      FindAccountSpec(model.accounts, id);
      var index := FindAccount(model.accounts, id);
      if index < 0 {
        outcome := UnknownAccount;
        return;
      }
      var account := model.accounts[index];
      if account.status.Closed? {
        outcome := AccountClosed;
        return;
      }
      HoldSumNonNeg(account.holds);
      if amount > Available(account) {
        outcome := InsufficientFunds;
        return;
      }
      Remember();
      var hold := Hold(model.nextHoldId, amount);
      HoldSumAppend(account.holds, hold);
      var updated := account.(holds := account.holds + [hold]);
      ReplaceKeepsIds(model.accounts, index, updated);
      TotalAfterReplace(model.accounts, index, updated);
      holdId := hold.id;
      JournalAppend(model.journal, Entry(Held, id, hold.id, amount, model.day));
      model := model.(
        accounts := ReplaceAccount(model.accounts, index, updated),
        journal := model.journal + [Entry(Held, id, hold.id, amount, model.day)],
        nextHoldId := model.nextHoldId + 1
      );
      outcome := Success;
    }

    method CaptureHold(id: int, holdId: int) returns (outcome: Outcome)
      requires ValidBank()
      modifies this
      ensures ValidBank()
      ensures !outcome.Success? ==> model == old(model) && history == old(history)
    {
      FindAccountSpec(model.accounts, id);
      var index := FindAccount(model.accounts, id);
      if index < 0 {
        outcome := UnknownAccount;
        return;
      }
      var account := model.accounts[index];
      if account.status.Closed? {
        outcome := AccountClosed;
        return;
      }
      FindHoldSpec(account.holds, holdId);
      var holdIndex := FindHold(account.holds, holdId);
      if holdIndex < 0 {
        outcome := UnknownHold;
        return;
      }
      var amount := account.holds[holdIndex].amount;
      if account.withdrawnToday + amount > account.dailyLimit {
        outcome := DailyLimitExceeded;
        return;
      }
      Remember();
      FindHoldSpec(account.holds, holdId);
      RemoveHoldSpec(account.holds, holdId, model.nextHoldId);
      HoldSumNonNeg(RemoveHold(account.holds, holdId));
      var updated := account.(
        holds := RemoveHold(account.holds, holdId),
        balance := account.balance - amount,
        withdrawnToday := account.withdrawnToday + amount
      );
      assert holdIndex == FindHold(account.holds, holdId);
      assert amount == account.holds[FindHold(account.holds, holdId)].amount;
      assert HoldSum(updated.holds) == HoldSum(account.holds) - amount;
      assert updated.balance == account.balance - amount;
      assert HoldSum(updated.holds) <= updated.balance;
      ReplaceKeepsIds(model.accounts, index, updated);
      TotalAfterReplace(model.accounts, index, updated);
      JournalAppend(model.journal, Entry(Captured, id, holdId, amount, model.day));
      model := model.(
        accounts := ReplaceAccount(model.accounts, index, updated),
        journal := model.journal + [Entry(Captured, id, holdId, amount, model.day)]
      );
      outcome := Success;
    }

    method ReleaseHold(id: int, holdId: int) returns (outcome: Outcome)
      requires ValidBank()
      modifies this
      ensures ValidBank()
      ensures outcome.Success? ==> TotalBalance(model.accounts) == TotalBalance(old(model).accounts)
      ensures !outcome.Success? ==> model == old(model) && history == old(history)
    {
      FindAccountSpec(model.accounts, id);
      var index := FindAccount(model.accounts, id);
      if index < 0 {
        outcome := UnknownAccount;
        return;
      }
      var account := model.accounts[index];
      if account.status.Closed? {
        outcome := AccountClosed;
        return;
      }
      FindHoldSpec(account.holds, holdId);
      var holdIndex := FindHold(account.holds, holdId);
      if holdIndex < 0 {
        outcome := UnknownHold;
        return;
      }
      Remember();
      FindHoldSpec(account.holds, holdId);
      RemoveHoldSpec(account.holds, holdId, model.nextHoldId);
      HoldSumNonNeg(RemoveHold(account.holds, holdId));
      var amount := account.holds[holdIndex].amount;
      var updated := account.(holds := RemoveHold(account.holds, holdId));
      assert HoldSum(updated.holds) == HoldSum(account.holds) - amount;
      assert HoldSum(updated.holds) <= updated.balance;
      ReplaceKeepsIds(model.accounts, index, updated);
      TotalAfterReplace(model.accounts, index, updated);
      JournalAppend(model.journal, Entry(Released, id, holdId, amount, model.day));
      model := model.(
        accounts := ReplaceAccount(model.accounts, index, updated),
        journal := model.journal + [Entry(Released, id, holdId, amount, model.day)]
      );
      outcome := Success;
    }

    method NextDay() returns (outcome: Outcome)
      requires ValidBank()
      modifies this
      ensures ValidBank()
      ensures outcome.Success?
      ensures model.day == old(model).day + 1
      ensures TotalBalance(model.accounts) == TotalBalance(old(model).accounts)
    {
      Remember();
      var reset := ResetWithdrawn(model.accounts);
      ResetWithdrawnPreserves(model.accounts);
      JournalAppend(model.journal, Entry(DayRolled, 0, 0, 0, model.day + 1));
      model := model.(
        accounts := reset,
        journal := model.journal + [Entry(DayRolled, 0, 0, 0, model.day + 1)],
        day := model.day + 1
      );
      outcome := Success;
    }
  }

  function ResetWithdrawn(accounts: seq<Account>): seq<Account>
    decreases |accounts|
  {
    if |accounts| == 0 then []
    else [accounts[0].(withdrawnToday := 0)] + ResetWithdrawn(accounts[1..])
  }

  lemma ResetWithdrawnPreserves(accounts: seq<Account>)
    requires forall i :: 0 <= i < |accounts| ==> ValidAccount(accounts[i], 1) || true
    ensures |ResetWithdrawn(accounts)| == |accounts|
    ensures TotalBalance(ResetWithdrawn(accounts)) == TotalBalance(accounts)
    ensures UniqueAccountIds(accounts) ==> UniqueAccountIds(ResetWithdrawn(accounts))
    ensures forall i :: 0 <= i < |accounts| ==>
      ResetWithdrawn(accounts)[i].id == accounts[i].id &&
      ResetWithdrawn(accounts)[i].balance == accounts[i].balance &&
      ResetWithdrawn(accounts)[i].holds == accounts[i].holds &&
      ResetWithdrawn(accounts)[i].status == accounts[i].status &&
      ResetWithdrawn(accounts)[i].name == accounts[i].name &&
      ResetWithdrawn(accounts)[i].dailyLimit == accounts[i].dailyLimit &&
      ResetWithdrawn(accounts)[i].withdrawnToday == 0
    decreases |accounts|
  {
    if |accounts| != 0 {
      ResetWithdrawnPreserves(accounts[1..]);
    }
  }
}
