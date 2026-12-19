// Class __default
// Dafny class __default compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public class __default {
  public __default() {
  }
  public static java.math.BigInteger HoldSum(dafny.DafnySequence<? extends Hold> holds) {
    java.math.BigInteger _0___accumulator = java.math.BigInteger.ZERO;
    TAIL_CALL_START: while (true) {
      if ((java.math.BigInteger.valueOf((holds).length())).signum() == 0) {
        return (java.math.BigInteger.ZERO).add(_0___accumulator);
      } else {
        _0___accumulator = (_0___accumulator).add((((Hold)(java.lang.Object)((holds).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_amount());
        dafny.DafnySequence<? extends Hold> _in0 = (holds).drop(java.math.BigInteger.ONE);
        holds = _in0;
        continue TAIL_CALL_START;
      }
    }
  }
  public static dafny.DafnySequence<? extends Hold> RemoveHold(dafny.DafnySequence<? extends Hold> holds, java.math.BigInteger holdId)
  {
    dafny.DafnySequence<? extends Hold> _0___accumulator = dafny.DafnySequence.<Hold> empty(Hold._typeDescriptor());
    TAIL_CALL_START: while (true) {
      if ((java.math.BigInteger.valueOf((holds).length())).signum() == 0) {
        return dafny.DafnySequence.<Hold>concatenate(_0___accumulator, dafny.DafnySequence.<Hold> empty(Hold._typeDescriptor()));
      } else if (java.util.Objects.equals((((Hold)(java.lang.Object)((holds).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_id(), holdId)) {
        return dafny.DafnySequence.<Hold>concatenate(_0___accumulator, (holds).drop(java.math.BigInteger.ONE));
      } else {
        _0___accumulator = dafny.DafnySequence.<Hold>concatenate(_0___accumulator, dafny.DafnySequence.<Hold> of(Hold._typeDescriptor(), ((Hold)(java.lang.Object)((holds).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))));
        dafny.DafnySequence<? extends Hold> _in0 = (holds).drop(java.math.BigInteger.ONE);
        java.math.BigInteger _in1 = holdId;
        holds = _in0;
        holdId = _in1;
        continue TAIL_CALL_START;
      }
    }
  }
  public static java.math.BigInteger FindHold(dafny.DafnySequence<? extends Hold> holds, java.math.BigInteger holdId)
  {
    if ((java.math.BigInteger.valueOf((holds).length())).signum() == 0) {
      return java.math.BigInteger.valueOf(-1L);
    } else if (java.util.Objects.equals((((Hold)(java.lang.Object)((holds).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_id(), holdId)) {
      return java.math.BigInteger.ZERO;
    } else {
      java.math.BigInteger _0_rest = __default.FindHold((holds).drop(java.math.BigInteger.ONE), holdId);
      if ((_0_rest).signum() == -1) {
        return java.math.BigInteger.valueOf(-1L);
      } else {
        return (_0_rest).add(java.math.BigInteger.ONE);
      }
    }
  }
  public static java.math.BigInteger Available(Account a) {
    return ((a).dtor_balance()).subtract(__default.HoldSum((a).dtor_holds()));
  }
  public static java.math.BigInteger TotalBalance(dafny.DafnySequence<? extends Account> accounts) {
    java.math.BigInteger _0___accumulator = java.math.BigInteger.ZERO;
    TAIL_CALL_START: while (true) {
      if ((java.math.BigInteger.valueOf((accounts).length())).signum() == 0) {
        return (java.math.BigInteger.ZERO).add(_0___accumulator);
      } else {
        _0___accumulator = (_0___accumulator).add((((Account)(java.lang.Object)((accounts).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_balance());
        dafny.DafnySequence<? extends Account> _in0 = (accounts).drop(java.math.BigInteger.ONE);
        accounts = _in0;
        continue TAIL_CALL_START;
      }
    }
  }
  public static java.math.BigInteger FindAccount(dafny.DafnySequence<? extends Account> accounts, java.math.BigInteger id)
  {
    if ((java.math.BigInteger.valueOf((accounts).length())).signum() == 0) {
      return java.math.BigInteger.valueOf(-1L);
    } else if (java.util.Objects.equals((((Account)(java.lang.Object)((accounts).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_id(), id)) {
      return java.math.BigInteger.ZERO;
    } else {
      java.math.BigInteger _0_rest = __default.FindAccount((accounts).drop(java.math.BigInteger.ONE), id);
      if ((_0_rest).signum() == -1) {
        return java.math.BigInteger.valueOf(-1L);
      } else {
        return (_0_rest).add(java.math.BigInteger.ONE);
      }
    }
  }
  public static boolean ValidHoldIds(dafny.DafnySequence<? extends Hold> holds, java.math.BigInteger nextHoldId)
  {
    return (((dafny.Function2<dafny.DafnySequence<? extends Hold>, java.math.BigInteger, Boolean>)(_0_holds, _1_nextHoldId) -> {return dafny.Helpers.Quantifier(dafny.Helpers.IntegerRange(java.math.BigInteger.ZERO, java.math.BigInteger.valueOf((_0_holds).length())), true, ((_forall_var_0_boxed0) -> {
      java.math.BigInteger _forall_var_0 = ((java.math.BigInteger)(java.lang.Object)(_forall_var_0_boxed0));
      java.math.BigInteger _2_i = (java.math.BigInteger)_forall_var_0;
      return !(((_2_i).signum() != -1) && ((_2_i).compareTo(java.math.BigInteger.valueOf((_0_holds).length())) < 0)) || ((((((Hold)(java.lang.Object)((_0_holds).select(dafny.Helpers.toInt((_2_i)))))).dtor_amount()).signum() == 1) && ((((((Hold)(java.lang.Object)((_0_holds).select(dafny.Helpers.toInt((_2_i)))))).dtor_id()).signum() == 1) && (((((Hold)(java.lang.Object)((_0_holds).select(dafny.Helpers.toInt((_2_i)))))).dtor_id()).compareTo(_1_nextHoldId) < 0)));
    }));}).apply(holds, nextHoldId)) && (((java.util.function.Function<dafny.DafnySequence<? extends Hold>, Boolean>)(_3_holds) -> {return dafny.Helpers.Quantifier(dafny.Helpers.IntegerRange(java.math.BigInteger.ZERO, java.math.BigInteger.valueOf((_3_holds).length())), true, ((_forall_var_1_boxed0) -> {
      java.math.BigInteger _forall_var_1 = ((java.math.BigInteger)(java.lang.Object)(_forall_var_1_boxed0));
      java.math.BigInteger _4_i = (java.math.BigInteger)_forall_var_1;
      return dafny.Helpers.Quantifier(dafny.Helpers.IntegerRange((_4_i).add(java.math.BigInteger.ONE), java.math.BigInteger.valueOf((_3_holds).length())), true, ((_forall_var_2_boxed0) -> {
        java.math.BigInteger _forall_var_2 = ((java.math.BigInteger)(java.lang.Object)(_forall_var_2_boxed0));
        java.math.BigInteger _5_j = (java.math.BigInteger)_forall_var_2;
        return !((((_4_i).signum() != -1) && ((_4_i).compareTo(_5_j) < 0)) && ((_5_j).compareTo(java.math.BigInteger.valueOf((_3_holds).length())) < 0)) || (!java.util.Objects.equals((((Hold)(java.lang.Object)((_3_holds).select(dafny.Helpers.toInt((_4_i)))))).dtor_id(), (((Hold)(java.lang.Object)((_3_holds).select(dafny.Helpers.toInt((_5_j)))))).dtor_id()));
      }));
    }));}).apply(holds));
  }
  public static boolean ValidAccount(Account a, java.math.BigInteger nextHoldId)
  {
    return (((((((((java.math.BigInteger.valueOf(((a).dtor_name()).length())).signum() == 1) && (((a).dtor_id()).signum() == 1)) && (((a).dtor_dailyLimit()).signum() == 1)) && (((a).dtor_balance()).signum() != -1)) && (((a).dtor_withdrawnToday()).signum() != -1)) && (((a).dtor_withdrawnToday()).compareTo((a).dtor_dailyLimit()) <= 0)) && (__default.ValidHoldIds((a).dtor_holds(), nextHoldId))) && ((__default.HoldSum((a).dtor_holds())).compareTo((a).dtor_balance()) <= 0)) && (!(((a).dtor_status()).is_Closed()) || ((((a).dtor_balance()).signum() == 0) && (((a).dtor_holds()).equals(dafny.DafnySequence.<Hold> empty(Hold._typeDescriptor())))));
  }
  public static boolean UniqueAccountIds(dafny.DafnySequence<? extends Account> accounts) {
    return ((java.util.function.Function<dafny.DafnySequence<? extends Account>, Boolean>)(_0_accounts) -> {return dafny.Helpers.Quantifier(dafny.Helpers.IntegerRange(java.math.BigInteger.ZERO, java.math.BigInteger.valueOf((_0_accounts).length())), true, ((_forall_var_0_boxed0) -> {
      java.math.BigInteger _forall_var_0 = ((java.math.BigInteger)(java.lang.Object)(_forall_var_0_boxed0));
      java.math.BigInteger _1_i = (java.math.BigInteger)_forall_var_0;
      return dafny.Helpers.Quantifier(dafny.Helpers.IntegerRange((_1_i).add(java.math.BigInteger.ONE), java.math.BigInteger.valueOf((_0_accounts).length())), true, ((_forall_var_1_boxed0) -> {
        java.math.BigInteger _forall_var_1 = ((java.math.BigInteger)(java.lang.Object)(_forall_var_1_boxed0));
        java.math.BigInteger _2_j = (java.math.BigInteger)_forall_var_1;
        return !((((_1_i).signum() != -1) && ((_1_i).compareTo(_2_j) < 0)) && ((_2_j).compareTo(java.math.BigInteger.valueOf((_0_accounts).length())) < 0)) || (!java.util.Objects.equals((((Account)(java.lang.Object)((_0_accounts).select(dafny.Helpers.toInt((_1_i)))))).dtor_id(), (((Account)(java.lang.Object)((_0_accounts).select(dafny.Helpers.toInt((_2_j)))))).dtor_id()));
      }));
    }));}).apply(accounts);
  }
  public static boolean ValidEntry(Entry e) {
    return (((((e).dtor_accountId()).signum() != -1) && (((e).dtor_otherId()).signum() != -1)) && (((e).dtor_amount()).signum() != -1)) && (((e).dtor_day()).signum() != -1);
  }
  public static boolean ValidJournal(dafny.DafnySequence<? extends Entry> entries) {
    return ((java.util.function.Function<dafny.DafnySequence<? extends Entry>, Boolean>)(_0_entries) -> {return dafny.Helpers.Quantifier(dafny.Helpers.IntegerRange(java.math.BigInteger.ZERO, java.math.BigInteger.valueOf((_0_entries).length())), true, ((_forall_var_0_boxed0) -> {
      java.math.BigInteger _forall_var_0 = ((java.math.BigInteger)(java.lang.Object)(_forall_var_0_boxed0));
      java.math.BigInteger _1_i = (java.math.BigInteger)_forall_var_0;
      return !(((_1_i).signum() != -1) && ((_1_i).compareTo(java.math.BigInteger.valueOf((_0_entries).length())) < 0)) || (__default.ValidEntry(((Entry)(java.lang.Object)((_0_entries).select(dafny.Helpers.toInt((_1_i)))))));
    }));}).apply(entries);
  }
  public static boolean Valid(Model m) {
    return (((((((m).dtor_day()).signum() != -1) && (((m).dtor_nextAccountId()).signum() == 1)) && (((m).dtor_nextHoldId()).signum() == 1)) && (__default.UniqueAccountIds((m).dtor_accounts()))) && (((java.util.function.Function<Model, Boolean>)(_0_m) -> {return dafny.Helpers.Quantifier(dafny.Helpers.IntegerRange(java.math.BigInteger.ZERO, java.math.BigInteger.valueOf(((_0_m).dtor_accounts()).length())), true, ((_forall_var_0_boxed0) -> {
      java.math.BigInteger _forall_var_0 = ((java.math.BigInteger)(java.lang.Object)(_forall_var_0_boxed0));
      java.math.BigInteger _1_i = (java.math.BigInteger)_forall_var_0;
      return !(((_1_i).signum() != -1) && ((_1_i).compareTo(java.math.BigInteger.valueOf(((_0_m).dtor_accounts()).length())) < 0)) || ((((((Account)(java.lang.Object)(((_0_m).dtor_accounts()).select(dafny.Helpers.toInt((_1_i)))))).dtor_id()).compareTo((_0_m).dtor_nextAccountId()) < 0) && (__default.ValidAccount(((Account)(java.lang.Object)(((_0_m).dtor_accounts()).select(dafny.Helpers.toInt((_1_i))))), (_0_m).dtor_nextHoldId())));
    }));}).apply(m))) && (__default.ValidJournal((m).dtor_journal()));
  }
  public static Model EmptyModel() {
    return Model.create(dafny.DafnySequence.<Account> empty(Account._typeDescriptor()), dafny.DafnySequence.<Entry> empty(Entry._typeDescriptor()), java.math.BigInteger.ONE, java.math.BigInteger.ONE, java.math.BigInteger.ZERO);
  }
  public static dafny.DafnySequence<? extends Account> ReplaceAccount(dafny.DafnySequence<? extends Account> accounts, java.math.BigInteger index, Account updated)
  {
    return dafny.DafnySequence.<Account>update(accounts, dafny.Helpers.toInt((index)), updated);
  }
  public static dafny.DafnySequence<? extends Account> ResetWithdrawn(dafny.DafnySequence<? extends Account> accounts) {
    dafny.DafnySequence<? extends Account> _0___accumulator = dafny.DafnySequence.<Account> empty(Account._typeDescriptor());
    TAIL_CALL_START: while (true) {
      if ((java.math.BigInteger.valueOf((accounts).length())).signum() == 0) {
        return dafny.DafnySequence.<Account>concatenate(_0___accumulator, dafny.DafnySequence.<Account> empty(Account._typeDescriptor()));
      } else {
        _0___accumulator = dafny.DafnySequence.<Account>concatenate(_0___accumulator, dafny.DafnySequence.<Account> of(Account._typeDescriptor(), ((Account)(java.lang.Object)(dafny.Helpers.<Account, Account>Let(((Account)(java.lang.Object)((accounts).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO))))), boxed0 -> {
          Account _pat_let0_0 = ((Account)(java.lang.Object)(boxed0));
          return ((Account)(java.lang.Object)(dafny.Helpers.<Account, Account>Let(_pat_let0_0, boxed1 -> {
            Account _1_dt__update__tmp_h0 = ((Account)(java.lang.Object)(boxed1));
            return ((Account)(java.lang.Object)(dafny.Helpers.<java.math.BigInteger, Account>Let(java.math.BigInteger.ZERO, boxed2 -> {
              java.math.BigInteger _pat_let1_0 = ((java.math.BigInteger)(java.lang.Object)(boxed2));
              return ((Account)(java.lang.Object)(dafny.Helpers.<java.math.BigInteger, Account>Let(_pat_let1_0, boxed3 -> {
                java.math.BigInteger _2_dt__update_hwithdrawnToday_h0 = ((java.math.BigInteger)(java.lang.Object)(boxed3));
                return Account.create((_1_dt__update__tmp_h0).dtor_id(), (_1_dt__update__tmp_h0).dtor_name(), (_1_dt__update__tmp_h0).dtor_status(), (_1_dt__update__tmp_h0).dtor_balance(), (_1_dt__update__tmp_h0).dtor_holds(), (_1_dt__update__tmp_h0).dtor_dailyLimit(), _2_dt__update_hwithdrawnToday_h0);
              }
              )));
            }
            )));
          }
          )));
        }
        )))));
        dafny.DafnySequence<? extends Account> _in0 = (accounts).drop(java.math.BigInteger.ONE);
        accounts = _in0;
        continue TAIL_CALL_START;
      }
    }
  }
  @Override
  public java.lang.String toString() {
    return "Bank._default";
  }
}
