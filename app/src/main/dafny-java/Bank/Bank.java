// Class Bank
// Dafny class Bank compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public class Bank {
  public Bank() {
    this.model = Model.Default();
    this.history = dafny.DafnySequence.<Model> empty(Model._typeDescriptor());
  }
  public Model model;
  public dafny.DafnySequence<? extends Model> history;
  public void __ctor()
  {
    (this).model = __default.EmptyModel();
    (this).history = dafny.DafnySequence.<Model> empty(Model._typeDescriptor());
  }
  public Model GetModel() {
    return this.model;
  }
  public boolean CanUndo() {
    return (java.math.BigInteger.valueOf((this.history).length())).signum() == 1;
  }
  public void Remember()
  {
    (this).history = dafny.DafnySequence.<Model>concatenate(this.history, dafny.DafnySequence.<Model> of(Model._typeDescriptor(), this.model));
  }
  public Outcome Undo()
  {
    Outcome outcome = Outcome.Default();
    if(true) {
      if ((java.math.BigInteger.valueOf((this.history).length())).signum() == 0) {
        outcome = Outcome.create_NothingToUndo();
      } else {
        (this).model = ((Model)(java.lang.Object)((this.history).select(dafny.Helpers.toInt(((java.math.BigInteger.valueOf((this.history).length())).subtract(java.math.BigInteger.ONE))))));
        (this).history = (this.history).take((java.math.BigInteger.valueOf((this.history).length())).subtract(java.math.BigInteger.ONE));
        outcome = Outcome.create_Success();
      }
    }
    return outcome;
  }
  public dafny.Tuple2 OpenAccount(dafny.DafnySequence<? extends dafny.CodePoint> name, java.math.BigInteger dailyLimit)
  {
    Outcome outcome = Outcome.Default();
    java.math.BigInteger id = java.math.BigInteger.ZERO;
    if(true) {
      id = java.math.BigInteger.ZERO;
      if ((java.math.BigInteger.valueOf((name).length())).signum() == 0) {
        outcome = Outcome.create_EmptyName();
        return new dafny.Tuple2<>(outcome, id);
      }
      if ((dailyLimit).signum() != 1) {
        outcome = Outcome.create_BadAmount();
        return new dafny.Tuple2<>(outcome, id);
      }
      (this).Remember();
      Account _0_account;
      _0_account = Account.create((this.model).dtor_nextAccountId(), name, Status.create_Open(), java.math.BigInteger.ZERO, dafny.DafnySequence.<Hold> empty(Hold._typeDescriptor()), dailyLimit, java.math.BigInteger.ZERO);
      Model _1_dt__update__tmp_h0 = this.model;
      java.math.BigInteger _2_dt__update_hnextAccountId_h0 = ((this.model).dtor_nextAccountId()).add(java.math.BigInteger.ONE);
      dafny.DafnySequence<? extends Entry> _3_dt__update_hjournal_h0 = dafny.DafnySequence.<Entry>concatenate((this.model).dtor_journal(), dafny.DafnySequence.<Entry> of(Entry._typeDescriptor(), Entry.create(EntryKind.create_Opened(), (_0_account).dtor_id(), java.math.BigInteger.ZERO, dailyLimit, (this.model).dtor_day())));
      dafny.DafnySequence<? extends Account> _4_dt__update_haccounts_h0 = dafny.DafnySequence.<Account>concatenate((this.model).dtor_accounts(), dafny.DafnySequence.<Account> of(Account._typeDescriptor(), _0_account));
      (this).model = Model.create(_4_dt__update_haccounts_h0, _3_dt__update_hjournal_h0, _2_dt__update_hnextAccountId_h0, (_1_dt__update__tmp_h0).dtor_nextHoldId(), (_1_dt__update__tmp_h0).dtor_day());
      id = (_0_account).dtor_id();
      outcome = Outcome.create_Success();
    }
    return new dafny.Tuple2<>(outcome, id);
  }
  public Outcome CloseAccount(java.math.BigInteger id)
  {
    Outcome outcome = Outcome.Default();
    if(true) {
      java.math.BigInteger _0_index = java.math.BigInteger.ZERO;
      _0_index = __default.FindAccount((this.model).dtor_accounts(), id);
      if ((_0_index).signum() == -1) {
        outcome = Outcome.create_UnknownAccount();
        return outcome;
      }
      Account _1_account;
      _1_account = ((Account)(java.lang.Object)(((this.model).dtor_accounts()).select(dafny.Helpers.toInt((_0_index)))));
      if (((_1_account).dtor_status()).is_Closed()) {
        outcome = Outcome.create_AccountClosed();
        return outcome;
      }
      if ((java.math.BigInteger.valueOf(((_1_account).dtor_holds()).length())).signum() != 0) {
        outcome = Outcome.create_HoldsRemain();
        return outcome;
      }
      if (((_1_account).dtor_balance()).signum() != 0) {
        outcome = Outcome.create_BalanceNotZero();
        return outcome;
      }
      (this).Remember();
      Account _2_updated;
      Account _3_dt__update__tmp_h0 = _1_account;
      Status _4_dt__update_hstatus_h0 = Status.create_Closed();
      _2_updated = Account.create((_3_dt__update__tmp_h0).dtor_id(), (_3_dt__update__tmp_h0).dtor_name(), _4_dt__update_hstatus_h0, (_3_dt__update__tmp_h0).dtor_balance(), (_3_dt__update__tmp_h0).dtor_holds(), (_3_dt__update__tmp_h0).dtor_dailyLimit(), (_3_dt__update__tmp_h0).dtor_withdrawnToday());
      Model _5_dt__update__tmp_h1 = this.model;
      dafny.DafnySequence<? extends Entry> _6_dt__update_hjournal_h0 = dafny.DafnySequence.<Entry>concatenate((this.model).dtor_journal(), dafny.DafnySequence.<Entry> of(Entry._typeDescriptor(), Entry.create(EntryKind.create_Closed(), id, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, (this.model).dtor_day())));
      dafny.DafnySequence<? extends Account> _7_dt__update_haccounts_h0 = __default.ReplaceAccount((this.model).dtor_accounts(), _0_index, _2_updated);
      (this).model = Model.create(_7_dt__update_haccounts_h0, _6_dt__update_hjournal_h0, (_5_dt__update__tmp_h1).dtor_nextAccountId(), (_5_dt__update__tmp_h1).dtor_nextHoldId(), (_5_dt__update__tmp_h1).dtor_day());
      outcome = Outcome.create_Success();
    }
    return outcome;
  }
  public Outcome Deposit(java.math.BigInteger id, java.math.BigInteger amount)
  {
    Outcome outcome = Outcome.Default();
    if(true) {
      if ((amount).signum() != 1) {
        outcome = Outcome.create_BadAmount();
        return outcome;
      }
      java.math.BigInteger _0_index = java.math.BigInteger.ZERO;
      _0_index = __default.FindAccount((this.model).dtor_accounts(), id);
      if ((_0_index).signum() == -1) {
        outcome = Outcome.create_UnknownAccount();
        return outcome;
      }
      Account _1_account;
      _1_account = ((Account)(java.lang.Object)(((this.model).dtor_accounts()).select(dafny.Helpers.toInt((_0_index)))));
      if (((_1_account).dtor_status()).is_Closed()) {
        outcome = Outcome.create_AccountClosed();
        return outcome;
      }
      (this).Remember();
      Account _2_updated;
      Account _3_dt__update__tmp_h0 = _1_account;
      java.math.BigInteger _4_dt__update_hbalance_h0 = ((_1_account).dtor_balance()).add(amount);
      _2_updated = Account.create((_3_dt__update__tmp_h0).dtor_id(), (_3_dt__update__tmp_h0).dtor_name(), (_3_dt__update__tmp_h0).dtor_status(), _4_dt__update_hbalance_h0, (_3_dt__update__tmp_h0).dtor_holds(), (_3_dt__update__tmp_h0).dtor_dailyLimit(), (_3_dt__update__tmp_h0).dtor_withdrawnToday());
      Model _5_dt__update__tmp_h1 = this.model;
      dafny.DafnySequence<? extends Entry> _6_dt__update_hjournal_h0 = dafny.DafnySequence.<Entry>concatenate((this.model).dtor_journal(), dafny.DafnySequence.<Entry> of(Entry._typeDescriptor(), Entry.create(EntryKind.create_Deposited(), id, java.math.BigInteger.ZERO, amount, (this.model).dtor_day())));
      dafny.DafnySequence<? extends Account> _7_dt__update_haccounts_h0 = __default.ReplaceAccount((this.model).dtor_accounts(), _0_index, _2_updated);
      (this).model = Model.create(_7_dt__update_haccounts_h0, _6_dt__update_hjournal_h0, (_5_dt__update__tmp_h1).dtor_nextAccountId(), (_5_dt__update__tmp_h1).dtor_nextHoldId(), (_5_dt__update__tmp_h1).dtor_day());
      outcome = Outcome.create_Success();
    }
    return outcome;
  }
  public Outcome Withdraw(java.math.BigInteger id, java.math.BigInteger amount)
  {
    Outcome outcome = Outcome.Default();
    if(true) {
      if ((amount).signum() != 1) {
        outcome = Outcome.create_BadAmount();
        return outcome;
      }
      java.math.BigInteger _0_index = java.math.BigInteger.ZERO;
      _0_index = __default.FindAccount((this.model).dtor_accounts(), id);
      if ((_0_index).signum() == -1) {
        outcome = Outcome.create_UnknownAccount();
        return outcome;
      }
      Account _1_account;
      _1_account = ((Account)(java.lang.Object)(((this.model).dtor_accounts()).select(dafny.Helpers.toInt((_0_index)))));
      if (((_1_account).dtor_status()).is_Closed()) {
        outcome = Outcome.create_AccountClosed();
        return outcome;
      }
      if ((amount).compareTo(__default.Available(_1_account)) > 0) {
        outcome = Outcome.create_InsufficientFunds();
        return outcome;
      }
      if ((((_1_account).dtor_withdrawnToday()).add(amount)).compareTo((_1_account).dtor_dailyLimit()) > 0) {
        outcome = Outcome.create_DailyLimitExceeded();
        return outcome;
      }
      (this).Remember();
      Account _2_updated;
      Account _3_dt__update__tmp_h0 = _1_account;
      java.math.BigInteger _4_dt__update_hwithdrawnToday_h0 = ((_1_account).dtor_withdrawnToday()).add(amount);
      java.math.BigInteger _5_dt__update_hbalance_h0 = ((_1_account).dtor_balance()).subtract(amount);
      _2_updated = Account.create((_3_dt__update__tmp_h0).dtor_id(), (_3_dt__update__tmp_h0).dtor_name(), (_3_dt__update__tmp_h0).dtor_status(), _5_dt__update_hbalance_h0, (_3_dt__update__tmp_h0).dtor_holds(), (_3_dt__update__tmp_h0).dtor_dailyLimit(), _4_dt__update_hwithdrawnToday_h0);
      Model _6_dt__update__tmp_h1 = this.model;
      dafny.DafnySequence<? extends Entry> _7_dt__update_hjournal_h0 = dafny.DafnySequence.<Entry>concatenate((this.model).dtor_journal(), dafny.DafnySequence.<Entry> of(Entry._typeDescriptor(), Entry.create(EntryKind.create_Withdrew(), id, java.math.BigInteger.ZERO, amount, (this.model).dtor_day())));
      dafny.DafnySequence<? extends Account> _8_dt__update_haccounts_h0 = __default.ReplaceAccount((this.model).dtor_accounts(), _0_index, _2_updated);
      (this).model = Model.create(_8_dt__update_haccounts_h0, _7_dt__update_hjournal_h0, (_6_dt__update__tmp_h1).dtor_nextAccountId(), (_6_dt__update__tmp_h1).dtor_nextHoldId(), (_6_dt__update__tmp_h1).dtor_day());
      outcome = Outcome.create_Success();
    }
    return outcome;
  }
  public Outcome Transfer(java.math.BigInteger fromId, java.math.BigInteger toId, java.math.BigInteger amount)
  {
    Outcome outcome = Outcome.Default();
    if(true) {
      if ((amount).signum() != 1) {
        outcome = Outcome.create_BadAmount();
        return outcome;
      }
      if (java.util.Objects.equals(fromId, toId)) {
        outcome = Outcome.create_SameAccount();
        return outcome;
      }
      java.math.BigInteger _0_fromIndex = java.math.BigInteger.ZERO;
      _0_fromIndex = __default.FindAccount((this.model).dtor_accounts(), fromId);
      java.math.BigInteger _1_toIndex = java.math.BigInteger.ZERO;
      _1_toIndex = __default.FindAccount((this.model).dtor_accounts(), toId);
      if (((_0_fromIndex).signum() == -1) || ((_1_toIndex).signum() == -1)) {
        outcome = Outcome.create_UnknownAccount();
        return outcome;
      }
      Account _2_source;
      _2_source = ((Account)(java.lang.Object)(((this.model).dtor_accounts()).select(dafny.Helpers.toInt((_0_fromIndex)))));
      Account _3_dest;
      _3_dest = ((Account)(java.lang.Object)(((this.model).dtor_accounts()).select(dafny.Helpers.toInt((_1_toIndex)))));
      if ((((_2_source).dtor_status()).is_Closed()) || (((_3_dest).dtor_status()).is_Closed())) {
        outcome = Outcome.create_AccountClosed();
        return outcome;
      }
      if ((amount).compareTo(__default.Available(_2_source)) > 0) {
        outcome = Outcome.create_InsufficientFunds();
        return outcome;
      }
      if ((((_2_source).dtor_withdrawnToday()).add(amount)).compareTo((_2_source).dtor_dailyLimit()) > 0) {
        outcome = Outcome.create_DailyLimitExceeded();
        return outcome;
      }
      (this).Remember();
      Account _4_source2;
      Account _5_dt__update__tmp_h0 = _2_source;
      java.math.BigInteger _6_dt__update_hwithdrawnToday_h0 = ((_2_source).dtor_withdrawnToday()).add(amount);
      java.math.BigInteger _7_dt__update_hbalance_h0 = ((_2_source).dtor_balance()).subtract(amount);
      _4_source2 = Account.create((_5_dt__update__tmp_h0).dtor_id(), (_5_dt__update__tmp_h0).dtor_name(), (_5_dt__update__tmp_h0).dtor_status(), _7_dt__update_hbalance_h0, (_5_dt__update__tmp_h0).dtor_holds(), (_5_dt__update__tmp_h0).dtor_dailyLimit(), _6_dt__update_hwithdrawnToday_h0);
      dafny.DafnySequence<? extends Account> _8_mid;
      _8_mid = __default.ReplaceAccount((this.model).dtor_accounts(), _0_fromIndex, _4_source2);
      Account _9_dest2;
      Account _10_dt__update__tmp_h1 = _3_dest;
      java.math.BigInteger _11_dt__update_hbalance_h1 = ((_3_dest).dtor_balance()).add(amount);
      _9_dest2 = Account.create((_10_dt__update__tmp_h1).dtor_id(), (_10_dt__update__tmp_h1).dtor_name(), (_10_dt__update__tmp_h1).dtor_status(), _11_dt__update_hbalance_h1, (_10_dt__update__tmp_h1).dtor_holds(), (_10_dt__update__tmp_h1).dtor_dailyLimit(), (_10_dt__update__tmp_h1).dtor_withdrawnToday());
      Model _12_dt__update__tmp_h2 = this.model;
      dafny.DafnySequence<? extends Entry> _13_dt__update_hjournal_h0 = dafny.DafnySequence.<Entry>concatenate((this.model).dtor_journal(), dafny.DafnySequence.<Entry> of(Entry._typeDescriptor(), Entry.create(EntryKind.create_Transferred(), fromId, toId, amount, (this.model).dtor_day())));
      dafny.DafnySequence<? extends Account> _14_dt__update_haccounts_h0 = __default.ReplaceAccount(_8_mid, _1_toIndex, _9_dest2);
      (this).model = Model.create(_14_dt__update_haccounts_h0, _13_dt__update_hjournal_h0, (_12_dt__update__tmp_h2).dtor_nextAccountId(), (_12_dt__update__tmp_h2).dtor_nextHoldId(), (_12_dt__update__tmp_h2).dtor_day());
      outcome = Outcome.create_Success();
    }
    return outcome;
  }
  public dafny.Tuple2 PlaceHold(java.math.BigInteger id, java.math.BigInteger amount)
  {
    Outcome outcome = Outcome.Default();
    java.math.BigInteger holdId = java.math.BigInteger.ZERO;
    if(true) {
      holdId = java.math.BigInteger.ZERO;
      if ((amount).signum() != 1) {
        outcome = Outcome.create_BadAmount();
        return new dafny.Tuple2<>(outcome, holdId);
      }
      java.math.BigInteger _0_index = java.math.BigInteger.ZERO;
      _0_index = __default.FindAccount((this.model).dtor_accounts(), id);
      if ((_0_index).signum() == -1) {
        outcome = Outcome.create_UnknownAccount();
        return new dafny.Tuple2<>(outcome, holdId);
      }
      Account _1_account;
      _1_account = ((Account)(java.lang.Object)(((this.model).dtor_accounts()).select(dafny.Helpers.toInt((_0_index)))));
      if (((_1_account).dtor_status()).is_Closed()) {
        outcome = Outcome.create_AccountClosed();
        return new dafny.Tuple2<>(outcome, holdId);
      }
      if ((amount).compareTo(__default.Available(_1_account)) > 0) {
        outcome = Outcome.create_InsufficientFunds();
        return new dafny.Tuple2<>(outcome, holdId);
      }
      (this).Remember();
      Hold _2_hold;
      _2_hold = Hold.create((this.model).dtor_nextHoldId(), amount);
      Account _3_updated;
      Account _4_dt__update__tmp_h0 = _1_account;
      dafny.DafnySequence<? extends Hold> _5_dt__update_hholds_h0 = dafny.DafnySequence.<Hold>concatenate((_1_account).dtor_holds(), dafny.DafnySequence.<Hold> of(Hold._typeDescriptor(), _2_hold));
      _3_updated = Account.create((_4_dt__update__tmp_h0).dtor_id(), (_4_dt__update__tmp_h0).dtor_name(), (_4_dt__update__tmp_h0).dtor_status(), (_4_dt__update__tmp_h0).dtor_balance(), _5_dt__update_hholds_h0, (_4_dt__update__tmp_h0).dtor_dailyLimit(), (_4_dt__update__tmp_h0).dtor_withdrawnToday());
      holdId = (_2_hold).dtor_id();
      Model _6_dt__update__tmp_h1 = this.model;
      java.math.BigInteger _7_dt__update_hnextHoldId_h0 = ((this.model).dtor_nextHoldId()).add(java.math.BigInteger.ONE);
      dafny.DafnySequence<? extends Entry> _8_dt__update_hjournal_h0 = dafny.DafnySequence.<Entry>concatenate((this.model).dtor_journal(), dafny.DafnySequence.<Entry> of(Entry._typeDescriptor(), Entry.create(EntryKind.create_Held(), id, (_2_hold).dtor_id(), amount, (this.model).dtor_day())));
      dafny.DafnySequence<? extends Account> _9_dt__update_haccounts_h0 = __default.ReplaceAccount((this.model).dtor_accounts(), _0_index, _3_updated);
      (this).model = Model.create(_9_dt__update_haccounts_h0, _8_dt__update_hjournal_h0, (_6_dt__update__tmp_h1).dtor_nextAccountId(), _7_dt__update_hnextHoldId_h0, (_6_dt__update__tmp_h1).dtor_day());
      outcome = Outcome.create_Success();
    }
    return new dafny.Tuple2<>(outcome, holdId);
  }
  public Outcome CaptureHold(java.math.BigInteger id, java.math.BigInteger holdId)
  {
    Outcome outcome = Outcome.Default();
    if(true) {
      java.math.BigInteger _0_index = java.math.BigInteger.ZERO;
      _0_index = __default.FindAccount((this.model).dtor_accounts(), id);
      if ((_0_index).signum() == -1) {
        outcome = Outcome.create_UnknownAccount();
        return outcome;
      }
      Account _1_account;
      _1_account = ((Account)(java.lang.Object)(((this.model).dtor_accounts()).select(dafny.Helpers.toInt((_0_index)))));
      if (((_1_account).dtor_status()).is_Closed()) {
        outcome = Outcome.create_AccountClosed();
        return outcome;
      }
      java.math.BigInteger _2_holdIndex = java.math.BigInteger.ZERO;
      _2_holdIndex = __default.FindHold((_1_account).dtor_holds(), holdId);
      if ((_2_holdIndex).signum() == -1) {
        outcome = Outcome.create_UnknownHold();
        return outcome;
      }
      java.math.BigInteger _3_amount = java.math.BigInteger.ZERO;
      _3_amount = (((Hold)(java.lang.Object)(((_1_account).dtor_holds()).select(dafny.Helpers.toInt((_2_holdIndex)))))).dtor_amount();
      if ((((_1_account).dtor_withdrawnToday()).add(_3_amount)).compareTo((_1_account).dtor_dailyLimit()) > 0) {
        outcome = Outcome.create_DailyLimitExceeded();
        return outcome;
      }
      (this).Remember();
      Account _4_updated;
      Account _5_dt__update__tmp_h0 = _1_account;
      java.math.BigInteger _6_dt__update_hwithdrawnToday_h0 = ((_1_account).dtor_withdrawnToday()).add(_3_amount);
      java.math.BigInteger _7_dt__update_hbalance_h0 = ((_1_account).dtor_balance()).subtract(_3_amount);
      dafny.DafnySequence<? extends Hold> _8_dt__update_hholds_h0 = __default.RemoveHold((_1_account).dtor_holds(), holdId);
      _4_updated = Account.create((_5_dt__update__tmp_h0).dtor_id(), (_5_dt__update__tmp_h0).dtor_name(), (_5_dt__update__tmp_h0).dtor_status(), _7_dt__update_hbalance_h0, _8_dt__update_hholds_h0, (_5_dt__update__tmp_h0).dtor_dailyLimit(), _6_dt__update_hwithdrawnToday_h0);
      Model _9_dt__update__tmp_h1 = this.model;
      dafny.DafnySequence<? extends Entry> _10_dt__update_hjournal_h0 = dafny.DafnySequence.<Entry>concatenate((this.model).dtor_journal(), dafny.DafnySequence.<Entry> of(Entry._typeDescriptor(), Entry.create(EntryKind.create_Captured(), id, holdId, _3_amount, (this.model).dtor_day())));
      dafny.DafnySequence<? extends Account> _11_dt__update_haccounts_h0 = __default.ReplaceAccount((this.model).dtor_accounts(), _0_index, _4_updated);
      (this).model = Model.create(_11_dt__update_haccounts_h0, _10_dt__update_hjournal_h0, (_9_dt__update__tmp_h1).dtor_nextAccountId(), (_9_dt__update__tmp_h1).dtor_nextHoldId(), (_9_dt__update__tmp_h1).dtor_day());
      outcome = Outcome.create_Success();
    }
    return outcome;
  }
  public Outcome ReleaseHold(java.math.BigInteger id, java.math.BigInteger holdId)
  {
    Outcome outcome = Outcome.Default();
    if(true) {
      java.math.BigInteger _0_index = java.math.BigInteger.ZERO;
      _0_index = __default.FindAccount((this.model).dtor_accounts(), id);
      if ((_0_index).signum() == -1) {
        outcome = Outcome.create_UnknownAccount();
        return outcome;
      }
      Account _1_account;
      _1_account = ((Account)(java.lang.Object)(((this.model).dtor_accounts()).select(dafny.Helpers.toInt((_0_index)))));
      if (((_1_account).dtor_status()).is_Closed()) {
        outcome = Outcome.create_AccountClosed();
        return outcome;
      }
      java.math.BigInteger _2_holdIndex = java.math.BigInteger.ZERO;
      _2_holdIndex = __default.FindHold((_1_account).dtor_holds(), holdId);
      if ((_2_holdIndex).signum() == -1) {
        outcome = Outcome.create_UnknownHold();
        return outcome;
      }
      (this).Remember();
      java.math.BigInteger _3_amount = java.math.BigInteger.ZERO;
      _3_amount = (((Hold)(java.lang.Object)(((_1_account).dtor_holds()).select(dafny.Helpers.toInt((_2_holdIndex)))))).dtor_amount();
      Account _4_updated;
      Account _5_dt__update__tmp_h0 = _1_account;
      dafny.DafnySequence<? extends Hold> _6_dt__update_hholds_h0 = __default.RemoveHold((_1_account).dtor_holds(), holdId);
      _4_updated = Account.create((_5_dt__update__tmp_h0).dtor_id(), (_5_dt__update__tmp_h0).dtor_name(), (_5_dt__update__tmp_h0).dtor_status(), (_5_dt__update__tmp_h0).dtor_balance(), _6_dt__update_hholds_h0, (_5_dt__update__tmp_h0).dtor_dailyLimit(), (_5_dt__update__tmp_h0).dtor_withdrawnToday());
      Model _7_dt__update__tmp_h1 = this.model;
      dafny.DafnySequence<? extends Entry> _8_dt__update_hjournal_h0 = dafny.DafnySequence.<Entry>concatenate((this.model).dtor_journal(), dafny.DafnySequence.<Entry> of(Entry._typeDescriptor(), Entry.create(EntryKind.create_Released(), id, holdId, _3_amount, (this.model).dtor_day())));
      dafny.DafnySequence<? extends Account> _9_dt__update_haccounts_h0 = __default.ReplaceAccount((this.model).dtor_accounts(), _0_index, _4_updated);
      (this).model = Model.create(_9_dt__update_haccounts_h0, _8_dt__update_hjournal_h0, (_7_dt__update__tmp_h1).dtor_nextAccountId(), (_7_dt__update__tmp_h1).dtor_nextHoldId(), (_7_dt__update__tmp_h1).dtor_day());
      outcome = Outcome.create_Success();
    }
    return outcome;
  }
  public Outcome NextDay()
  {
    Outcome outcome = Outcome.Default();
    if(true) {
      (this).Remember();
      dafny.DafnySequence<? extends Account> _0_reset;
      _0_reset = __default.ResetWithdrawn((this.model).dtor_accounts());
      Model _1_dt__update__tmp_h0 = this.model;
      java.math.BigInteger _2_dt__update_hday_h0 = ((this.model).dtor_day()).add(java.math.BigInteger.ONE);
      dafny.DafnySequence<? extends Entry> _3_dt__update_hjournal_h0 = dafny.DafnySequence.<Entry>concatenate((this.model).dtor_journal(), dafny.DafnySequence.<Entry> of(Entry._typeDescriptor(), Entry.create(EntryKind.create_DayRolled(), java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, ((this.model).dtor_day()).add(java.math.BigInteger.ONE))));
      dafny.DafnySequence<? extends Account> _4_dt__update_haccounts_h0 = _0_reset;
      (this).model = Model.create(_4_dt__update_haccounts_h0, _3_dt__update_hjournal_h0, (_1_dt__update__tmp_h0).dtor_nextAccountId(), (_1_dt__update__tmp_h0).dtor_nextHoldId(), _2_dt__update_hday_h0);
      outcome = Outcome.create_Success();
    }
    return outcome;
  }
  @Override
  public java.lang.String toString() {
    return "Bank.Bank";
  }
}
