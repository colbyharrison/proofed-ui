// Class App
// Dafny class App compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public class App {
  public App() {
    this.bank = null;
    this.screen = Screen.Default();
    this.selected = java.math.BigInteger.ZERO;
    this.amountText = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
    this.nameText = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
    this.limitText = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
    this.targetText = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
    this.holdText = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
    this.message = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
  }
  public Bank.Bank bank;
  public Screen screen;
  public java.math.BigInteger selected;
  public dafny.DafnySequence<? extends dafny.CodePoint> amountText;
  public dafny.DafnySequence<? extends dafny.CodePoint> nameText;
  public dafny.DafnySequence<? extends dafny.CodePoint> limitText;
  public dafny.DafnySequence<? extends dafny.CodePoint> targetText;
  public dafny.DafnySequence<? extends dafny.CodePoint> holdText;
  public dafny.DafnySequence<? extends dafny.CodePoint> message;
  public dafny.DafnySequence<? extends dafny.CodePoint> KindName(Bank.EntryKind kind) {
    Bank.EntryKind _source0 = kind;
    if (_source0.is_Opened()) {
      return dafny.DafnySequence.asUnicodeString("opened");
    } else if (_source0.is_Closed()) {
      return dafny.DafnySequence.asUnicodeString("closed");
    } else if (_source0.is_Deposited()) {
      return dafny.DafnySequence.asUnicodeString("deposit");
    } else if (_source0.is_Withdrew()) {
      return dafny.DafnySequence.asUnicodeString("withdraw");
    } else if (_source0.is_Transferred()) {
      return dafny.DafnySequence.asUnicodeString("transfer");
    } else if (_source0.is_Held()) {
      return dafny.DafnySequence.asUnicodeString("hold");
    } else if (_source0.is_Captured()) {
      return dafny.DafnySequence.asUnicodeString("capture");
    } else if (_source0.is_Released()) {
      return dafny.DafnySequence.asUnicodeString("release");
    } else {
      return dafny.DafnySequence.asUnicodeString("next day");
    }
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> OutcomeMessage(Bank.Outcome outcome) {
    Bank.Outcome _source0 = outcome;
    if (_source0.is_Success()) {
      return dafny.DafnySequence.asUnicodeString("Done.");
    } else if (_source0.is_UnknownAccount()) {
      return dafny.DafnySequence.asUnicodeString("That account does not exist.");
    } else if (_source0.is_AccountClosed()) {
      return dafny.DafnySequence.asUnicodeString("That account is closed.");
    } else if (_source0.is_BadAmount()) {
      return dafny.DafnySequence.asUnicodeString("Amounts and limits must be positive whole numbers.");
    } else if (_source0.is_EmptyName()) {
      return dafny.DafnySequence.asUnicodeString("Enter an account name.");
    } else if (_source0.is_InsufficientFunds()) {
      return dafny.DafnySequence.asUnicodeString("Not enough available funds.");
    } else if (_source0.is_DailyLimitExceeded()) {
      return dafny.DafnySequence.asUnicodeString("That would exceed the daily limit.");
    } else if (_source0.is_SameAccount()) {
      return dafny.DafnySequence.asUnicodeString("Choose two different accounts.");
    } else if (_source0.is_UnknownHold()) {
      return dafny.DafnySequence.asUnicodeString("That hold does not exist.");
    } else if (_source0.is_BalanceNotZero()) {
      return dafny.DafnySequence.asUnicodeString("Withdraw or transfer the remaining balance first.");
    } else if (_source0.is_HoldsRemain()) {
      return dafny.DafnySequence.asUnicodeString("Release or capture every hold first.");
    } else {
      return dafny.DafnySequence.asUnicodeString("Nothing to undo.");
    }
  }
  public AccountCard ToCard(Bank.Account a) {
    return AccountCard.create((a).dtor_id(), (a).dtor_name(), ((a).dtor_status()).is_Open(), (a).dtor_balance(), Bank.__default.Available(a), Bank.__default.HoldSum((a).dtor_holds()), (a).dtor_dailyLimit(), (a).dtor_withdrawnToday());
  }
  public AccountCard EmptyCard() {
    return AccountCard.create(java.math.BigInteger.ZERO, dafny.DafnySequence.asUnicodeString(""), false, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO);
  }
  public dafny.DafnySequence<? extends AccountCard> Cards(dafny.DafnySequence<? extends Bank.Account> accounts)
  {
    dafny.DafnySequence<? extends AccountCard> cards = dafny.DafnySequence.<AccountCard> empty(AccountCard._typeDescriptor());
    if(true) {
      cards = dafny.DafnySequence.<AccountCard> empty(AccountCard._typeDescriptor());
      java.math.BigInteger _0_i = java.math.BigInteger.ZERO;
      _0_i = java.math.BigInteger.ZERO;
      while ((_0_i).compareTo(java.math.BigInteger.valueOf((accounts).length())) < 0) {
        cards = dafny.DafnySequence.<AccountCard>concatenate(cards, dafny.DafnySequence.<AccountCard> of(AccountCard._typeDescriptor(), (this).ToCard(((Bank.Account)(java.lang.Object)((accounts).select(dafny.Helpers.toInt((_0_i))))))));
        _0_i = (_0_i).add(java.math.BigInteger.ONE);
      }
    }
    return cards;
  }
  public dafny.DafnySequence<? extends HoldCard> HoldCards(dafny.DafnySequence<? extends Bank.Hold> holds)
  {
    dafny.DafnySequence<? extends HoldCard> cards = dafny.DafnySequence.<HoldCard> empty(HoldCard._typeDescriptor());
    if(true) {
      cards = dafny.DafnySequence.<HoldCard> empty(HoldCard._typeDescriptor());
      java.math.BigInteger _0_i = java.math.BigInteger.ZERO;
      _0_i = java.math.BigInteger.ZERO;
      while ((_0_i).compareTo(java.math.BigInteger.valueOf((holds).length())) < 0) {
        cards = dafny.DafnySequence.<HoldCard>concatenate(cards, dafny.DafnySequence.<HoldCard> of(HoldCard._typeDescriptor(), HoldCard.create((((Bank.Hold)(java.lang.Object)((holds).select(dafny.Helpers.toInt((_0_i)))))).dtor_id(), (((Bank.Hold)(java.lang.Object)((holds).select(dafny.Helpers.toInt((_0_i)))))).dtor_amount())));
        _0_i = (_0_i).add(java.math.BigInteger.ONE);
      }
    }
    return cards;
  }
  public dafny.DafnySequence<? extends JournalCard> JournalCards(dafny.DafnySequence<? extends Bank.Entry> entries)
  {
    dafny.DafnySequence<? extends JournalCard> cards = dafny.DafnySequence.<JournalCard> empty(JournalCard._typeDescriptor());
    if(true) {
      cards = dafny.DafnySequence.<JournalCard> empty(JournalCard._typeDescriptor());
      java.math.BigInteger _0_i = java.math.BigInteger.ZERO;
      _0_i = java.math.BigInteger.ZERO;
      while ((_0_i).compareTo(java.math.BigInteger.valueOf((entries).length())) < 0) {
        cards = dafny.DafnySequence.<JournalCard>concatenate(cards, dafny.DafnySequence.<JournalCard> of(JournalCard._typeDescriptor(), JournalCard.create((this).KindName((((Bank.Entry)(java.lang.Object)((entries).select(dafny.Helpers.toInt((_0_i)))))).dtor_kind()), (((Bank.Entry)(java.lang.Object)((entries).select(dafny.Helpers.toInt((_0_i)))))).dtor_accountId(), (((Bank.Entry)(java.lang.Object)((entries).select(dafny.Helpers.toInt((_0_i)))))).dtor_otherId(), (((Bank.Entry)(java.lang.Object)((entries).select(dafny.Helpers.toInt((_0_i)))))).dtor_amount(), (((Bank.Entry)(java.lang.Object)((entries).select(dafny.Helpers.toInt((_0_i)))))).dtor_day())));
        _0_i = (_0_i).add(java.math.BigInteger.ONE);
      }
    }
    return cards;
  }
  public void __ctor()
  {
    Bank.Bank _nw0 = new Bank.Bank();
    _nw0.__ctor();
    (this).bank = _nw0;
    (this).screen = Screen.create_Home();
    (this).selected = java.math.BigInteger.ZERO;
    (this).amountText = dafny.DafnySequence.asUnicodeString("");
    (this).nameText = dafny.DafnySequence.asUnicodeString("");
    (this).limitText = dafny.DafnySequence.asUnicodeString("");
    (this).targetText = dafny.DafnySequence.asUnicodeString("");
    (this).holdText = dafny.DafnySequence.asUnicodeString("");
    (this).message = dafny.DafnySequence.asUnicodeString("");
  }
  public View GetView()
  {
    View view = View.Default();
    if(true) {
      Bank.Model _0_model;
      _0_model = this.bank.model;
      java.math.BigInteger _1_index = java.math.BigInteger.ZERO;
      _1_index = Bank.__default.FindAccount((_0_model).dtor_accounts(), this.selected);
      boolean _2_has;
      _2_has = ((_1_index).signum() != -1) && ((_1_index).compareTo(java.math.BigInteger.valueOf(((_0_model).dtor_accounts()).length())) < 0);
      AccountCard _3_card;
      if (_2_has) {
        _3_card = (this).ToCard(((Bank.Account)(java.lang.Object)(((_0_model).dtor_accounts()).select(dafny.Helpers.toInt((_1_index))))));
      } else {
        _3_card = (this).EmptyCard();
      }
      dafny.DafnySequence<? extends HoldCard> _4_holds;
      _4_holds = dafny.DafnySequence.<HoldCard> empty(HoldCard._typeDescriptor());
      if (_2_has) {
        dafny.DafnySequence<? extends HoldCard> _out0;
        _out0 = (this).HoldCards((((Bank.Account)(java.lang.Object)(((_0_model).dtor_accounts()).select(dafny.Helpers.toInt((_1_index)))))).dtor_holds());
        _4_holds = _out0;
      }
      dafny.DafnySequence<? extends AccountCard> _5_accounts;
      dafny.DafnySequence<? extends AccountCard> _out1;
      _out1 = (this).Cards((_0_model).dtor_accounts());
      _5_accounts = _out1;
      dafny.DafnySequence<? extends JournalCard> _6_journal;
      dafny.DafnySequence<? extends JournalCard> _out2;
      _out2 = (this).JournalCards((_0_model).dtor_journal());
      _6_journal = _out2;
      view = View.create(this.screen, (_0_model).dtor_day(), Bank.__default.TotalBalance((_0_model).dtor_accounts()), _5_accounts, this.selected, _3_card, _2_has, _4_holds, _6_journal, this.amountText, this.nameText, this.limitText, this.targetText, this.holdText, this.message, (this.bank).CanUndo());
    }
    return view;
  }
  public void Handle(Event event)
  {
    Event _source0 = event;
    if (_source0.is_AmountChanged()) {
      dafny.DafnySequence<? extends dafny.CodePoint> _0___mcc_h0 = ((proofed.ledger.dafny.Event_AmountChanged)_source0)._text;
      dafny.DafnySequence<? extends dafny.CodePoint> _1_text = _0___mcc_h0;
      (this).amountText = _1_text;
    } else if (_source0.is_NameChanged()) {
      dafny.DafnySequence<? extends dafny.CodePoint> _2___mcc_h1 = ((proofed.ledger.dafny.Event_NameChanged)_source0)._text;
      dafny.DafnySequence<? extends dafny.CodePoint> _3_text = _2___mcc_h1;
      (this).nameText = _3_text;
    } else if (_source0.is_LimitChanged()) {
      dafny.DafnySequence<? extends dafny.CodePoint> _4___mcc_h2 = ((proofed.ledger.dafny.Event_LimitChanged)_source0)._text;
      dafny.DafnySequence<? extends dafny.CodePoint> _5_text = _4___mcc_h2;
      (this).limitText = _5_text;
    } else if (_source0.is_TargetChanged()) {
      dafny.DafnySequence<? extends dafny.CodePoint> _6___mcc_h3 = ((proofed.ledger.dafny.Event_TargetChanged)_source0)._text;
      dafny.DafnySequence<? extends dafny.CodePoint> _7_text = _6___mcc_h3;
      (this).targetText = _7_text;
    } else if (_source0.is_HoldChanged()) {
      dafny.DafnySequence<? extends dafny.CodePoint> _8___mcc_h4 = ((proofed.ledger.dafny.Event_HoldChanged)_source0)._text;
      dafny.DafnySequence<? extends dafny.CodePoint> _9_text = _8___mcc_h4;
      (this).holdText = _9_text;
    } else if (_source0.is_ShowHome()) {
      (this).screen = Screen.create_Home();
    } else if (_source0.is_ShowNewAccount()) {
      (this).screen = Screen.create_NewAccount();
    } else if (_source0.is_ShowJournal()) {
      (this).screen = Screen.create_Journal();
    } else if (_source0.is_SelectAccount()) {
      java.math.BigInteger _10___mcc_h5 = ((proofed.ledger.dafny.Event_SelectAccount)_source0)._id;
      java.math.BigInteger _11_id = _10___mcc_h5;
      (this).selected = _11_id;
      (this).screen = Screen.create_Detail();
    } else if (_source0.is_SubmitOpenAccount()) {
      boolean _12_limitOk;
      java.math.BigInteger _13_limit = java.math.BigInteger.ZERO;
      boolean _out0;
      java.math.BigInteger _out1 = java.math.BigInteger.ZERO;
      dafny.Tuple2<Boolean, java.math.BigInteger> _outcollector0 = Parse.__default.ParsePositive(this.limitText);
      _out0 = (boolean) (Object) _outcollector0.dtor__0();
      _out1 = (java.math.BigInteger) (Object) _outcollector0.dtor__1();
      _12_limitOk = _out0;
      _13_limit = _out1;
      if ((java.math.BigInteger.valueOf((this.nameText).length())).signum() == 0) {
        (this).message = (this).OutcomeMessage(Bank.Outcome.create_EmptyName());
      } else if (!(_12_limitOk)) {
        (this).message = (this).OutcomeMessage(Bank.Outcome.create_BadAmount());
      } else {
        Bank.Outcome _14_outcome;
        java.math.BigInteger _15_id = java.math.BigInteger.ZERO;
        Bank.Outcome _out2;
        java.math.BigInteger _out3 = java.math.BigInteger.ZERO;
        dafny.Tuple2<Bank.Outcome, java.math.BigInteger> _outcollector1 = (this.bank).OpenAccount(this.nameText, _13_limit);
        _out2 = (Bank.Outcome) (Object) _outcollector1.dtor__0();
        _out3 = (java.math.BigInteger) (Object) _outcollector1.dtor__1();
        _14_outcome = _out2;
        _15_id = _out3;
        (this).message = (this).OutcomeMessage(_14_outcome);
        if ((_14_outcome).is_Success()) {
          (this).selected = _15_id;
          (this).screen = Screen.create_Detail();
          (this).nameText = dafny.DafnySequence.asUnicodeString("");
          (this).limitText = dafny.DafnySequence.asUnicodeString("");
        }
      }
    } else if (_source0.is_Deposit()) {
      boolean _16_ok;
      java.math.BigInteger _17_amount = java.math.BigInteger.ZERO;
      boolean _out4;
      java.math.BigInteger _out5 = java.math.BigInteger.ZERO;
      dafny.Tuple2<Boolean, java.math.BigInteger> _outcollector2 = Parse.__default.ParsePositive(this.amountText);
      _out4 = (boolean) (Object) _outcollector2.dtor__0();
      _out5 = (java.math.BigInteger) (Object) _outcollector2.dtor__1();
      _16_ok = _out4;
      _17_amount = _out5;
      if (!(_16_ok)) {
        (this).message = (this).OutcomeMessage(Bank.Outcome.create_BadAmount());
      } else {
        Bank.Outcome _18_outcome;
        Bank.Outcome _out6;
        _out6 = (this.bank).Deposit(this.selected, _17_amount);
        _18_outcome = _out6;
        (this).message = (this).OutcomeMessage(_18_outcome);
      }
    } else if (_source0.is_Withdraw()) {
      boolean _19_ok;
      java.math.BigInteger _20_amount = java.math.BigInteger.ZERO;
      boolean _out7;
      java.math.BigInteger _out8 = java.math.BigInteger.ZERO;
      dafny.Tuple2<Boolean, java.math.BigInteger> _outcollector3 = Parse.__default.ParsePositive(this.amountText);
      _out7 = (boolean) (Object) _outcollector3.dtor__0();
      _out8 = (java.math.BigInteger) (Object) _outcollector3.dtor__1();
      _19_ok = _out7;
      _20_amount = _out8;
      if (!(_19_ok)) {
        (this).message = (this).OutcomeMessage(Bank.Outcome.create_BadAmount());
      } else {
        Bank.Outcome _21_outcome;
        Bank.Outcome _out9;
        _out9 = (this.bank).Withdraw(this.selected, _20_amount);
        _21_outcome = _out9;
        (this).message = (this).OutcomeMessage(_21_outcome);
      }
    } else if (_source0.is_Transfer()) {
      boolean _22_amountOk;
      java.math.BigInteger _23_amount = java.math.BigInteger.ZERO;
      boolean _out10;
      java.math.BigInteger _out11 = java.math.BigInteger.ZERO;
      dafny.Tuple2<Boolean, java.math.BigInteger> _outcollector4 = Parse.__default.ParsePositive(this.amountText);
      _out10 = (boolean) (Object) _outcollector4.dtor__0();
      _out11 = (java.math.BigInteger) (Object) _outcollector4.dtor__1();
      _22_amountOk = _out10;
      _23_amount = _out11;
      boolean _24_targetOk;
      java.math.BigInteger _25_target = java.math.BigInteger.ZERO;
      boolean _out12;
      java.math.BigInteger _out13 = java.math.BigInteger.ZERO;
      dafny.Tuple2<Boolean, java.math.BigInteger> _outcollector5 = Parse.__default.ParsePositive(this.targetText);
      _out12 = (boolean) (Object) _outcollector5.dtor__0();
      _out13 = (java.math.BigInteger) (Object) _outcollector5.dtor__1();
      _24_targetOk = _out12;
      _25_target = _out13;
      if ((!(_22_amountOk)) || (!(_24_targetOk))) {
        (this).message = (this).OutcomeMessage(Bank.Outcome.create_BadAmount());
      } else {
        Bank.Outcome _26_outcome;
        Bank.Outcome _out14;
        _out14 = (this.bank).Transfer(this.selected, _25_target, _23_amount);
        _26_outcome = _out14;
        (this).message = (this).OutcomeMessage(_26_outcome);
      }
    } else if (_source0.is_PlaceHold()) {
      boolean _27_ok;
      java.math.BigInteger _28_amount = java.math.BigInteger.ZERO;
      boolean _out15;
      java.math.BigInteger _out16 = java.math.BigInteger.ZERO;
      dafny.Tuple2<Boolean, java.math.BigInteger> _outcollector6 = Parse.__default.ParsePositive(this.amountText);
      _out15 = (boolean) (Object) _outcollector6.dtor__0();
      _out16 = (java.math.BigInteger) (Object) _outcollector6.dtor__1();
      _27_ok = _out15;
      _28_amount = _out16;
      if (!(_27_ok)) {
        (this).message = (this).OutcomeMessage(Bank.Outcome.create_BadAmount());
      } else {
        Bank.Outcome _29_outcome;
        java.math.BigInteger _30_holdId = java.math.BigInteger.ZERO;
        Bank.Outcome _out17;
        java.math.BigInteger _out18 = java.math.BigInteger.ZERO;
        dafny.Tuple2<Bank.Outcome, java.math.BigInteger> _outcollector7 = (this.bank).PlaceHold(this.selected, _28_amount);
        _out17 = (Bank.Outcome) (Object) _outcollector7.dtor__0();
        _out18 = (java.math.BigInteger) (Object) _outcollector7.dtor__1();
        _29_outcome = _out17;
        _30_holdId = _out18;
        (this).message = (this).OutcomeMessage(_29_outcome);
      }
    } else if (_source0.is_CaptureHold()) {
      boolean _31_ok;
      java.math.BigInteger _32_holdId = java.math.BigInteger.ZERO;
      boolean _out19;
      java.math.BigInteger _out20 = java.math.BigInteger.ZERO;
      dafny.Tuple2<Boolean, java.math.BigInteger> _outcollector8 = Parse.__default.ParsePositive(this.holdText);
      _out19 = (boolean) (Object) _outcollector8.dtor__0();
      _out20 = (java.math.BigInteger) (Object) _outcollector8.dtor__1();
      _31_ok = _out19;
      _32_holdId = _out20;
      if (!(_31_ok)) {
        (this).message = dafny.DafnySequence.asUnicodeString("Enter a hold id.");
      } else {
        Bank.Outcome _33_outcome;
        Bank.Outcome _out21;
        _out21 = (this.bank).CaptureHold(this.selected, _32_holdId);
        _33_outcome = _out21;
        (this).message = (this).OutcomeMessage(_33_outcome);
      }
    } else if (_source0.is_ReleaseHold()) {
      boolean _34_ok;
      java.math.BigInteger _35_holdId = java.math.BigInteger.ZERO;
      boolean _out22;
      java.math.BigInteger _out23 = java.math.BigInteger.ZERO;
      dafny.Tuple2<Boolean, java.math.BigInteger> _outcollector9 = Parse.__default.ParsePositive(this.holdText);
      _out22 = (boolean) (Object) _outcollector9.dtor__0();
      _out23 = (java.math.BigInteger) (Object) _outcollector9.dtor__1();
      _34_ok = _out22;
      _35_holdId = _out23;
      if (!(_34_ok)) {
        (this).message = dafny.DafnySequence.asUnicodeString("Enter a hold id.");
      } else {
        Bank.Outcome _36_outcome;
        Bank.Outcome _out24;
        _out24 = (this.bank).ReleaseHold(this.selected, _35_holdId);
        _36_outcome = _out24;
        (this).message = (this).OutcomeMessage(_36_outcome);
      }
    } else if (_source0.is_CloseAccount()) {
      Bank.Outcome _37_outcome;
      Bank.Outcome _out25;
      _out25 = (this.bank).CloseAccount(this.selected);
      _37_outcome = _out25;
      (this).message = (this).OutcomeMessage(_37_outcome);
      if ((_37_outcome).is_Success()) {
        (this).screen = Screen.create_Home();
      }
    } else if (_source0.is_Undo()) {
      Bank.Outcome _38_outcome;
      Bank.Outcome _out26;
      _out26 = (this.bank).Undo();
      _38_outcome = _out26;
      (this).message = (this).OutcomeMessage(_38_outcome);
    } else {
      Bank.Outcome _39_outcome;
      Bank.Outcome _out27;
      _out27 = (this.bank).NextDay();
      _39_outcome = _out27;
      (this).message = (this).OutcomeMessage(_39_outcome);
    }
  }
  @Override
  public java.lang.String toString() {
    return "BankApp.App";
  }
}
