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
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> HeaderLines() {
    Bank.Model _0_model = this.bank.model;
    return dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("Day "), Format.__default.NatToString((_0_model).dtor_day())), dafny.DafnySequence.asUnicodeString("  ·  Total ")), Format.__default.NatToString(Bank.__default.TotalBalance((_0_model).dtor_accounts())))), (((java.math.BigInteger.valueOf((this.message).length())).signum() == 0) ? (dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR))) : (dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), this.message))));
  }
  public boolean AccountOpen() {
    java.math.BigInteger _0_index = Bank.__default.FindAccount((this.bank.model).dtor_accounts(), this.selected);
    return (((_0_index).signum() != -1) && ((_0_index).compareTo(java.math.BigInteger.valueOf(((this.bank.model).dtor_accounts()).length())) < 0)) && (((((Bank.Account)(java.lang.Object)(((this.bank.model).dtor_accounts()).select(dafny.Helpers.toInt((_0_index)))))).dtor_status()).is_Open());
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
  public dafny.DafnySequence<? extends ScreenButton> AccountButtons()
  {
    dafny.DafnySequence<? extends ScreenButton> buttons = dafny.DafnySequence.<ScreenButton> empty(ScreenButton._typeDescriptor());
    if(true) {
      dafny.DafnySequence<? extends Bank.Account> _0_accounts;
      _0_accounts = (this.bank.model).dtor_accounts();
      buttons = dafny.DafnySequence.<ScreenButton> empty(ScreenButton._typeDescriptor());
      java.math.BigInteger _1_i = java.math.BigInteger.ZERO;
      _1_i = java.math.BigInteger.ZERO;
      while ((_1_i).compareTo(java.math.BigInteger.valueOf((_0_accounts).length())) < 0) {
        Bank.Account _2_account;
        _2_account = ((Bank.Account)(java.lang.Object)((_0_accounts).select(dafny.Helpers.toInt((_1_i)))));
        dafny.DafnySequence<? extends dafny.CodePoint> _3_caption;
        _3_caption = dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate((_2_account).dtor_name(), dafny.DafnySequence.asUnicodeString("  #")), Format.__default.NatToString((_2_account).dtor_id()));
        buttons = dafny.DafnySequence.<ScreenButton>concatenate(buttons, dafny.DafnySequence.<ScreenButton> of(ScreenButton._typeDescriptor(), ScreenButton.create(_3_caption, true, (__default.SelectAccountBase()).add((_2_account).dtor_id()))));
        _1_i = (_1_i).add(java.math.BigInteger.ONE);
      }
    }
    return buttons;
  }
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> HomeLines()
  {
    dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> lines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR));
    if(true) {
      dafny.DafnySequence<? extends Bank.Account> _0_accounts;
      _0_accounts = (this.bank.model).dtor_accounts();
      lines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR));
      if ((java.math.BigInteger.valueOf((_0_accounts).length())).signum() == 0) {
        lines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("No accounts yet."));
      } else {
        java.math.BigInteger _1_i = java.math.BigInteger.ZERO;
        _1_i = java.math.BigInteger.ZERO;
        while ((_1_i).compareTo(java.math.BigInteger.valueOf((_0_accounts).length())) < 0) {
          Bank.Account _2_account;
          _2_account = ((Bank.Account)(java.lang.Object)((_0_accounts).select(dafny.Helpers.toInt((_1_i)))));
          if (((_2_account).dtor_status()).is_Open()) {
            lines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(lines, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate((_2_account).dtor_name(), dafny.DafnySequence.asUnicodeString("  #")), Format.__default.NatToString((_2_account).dtor_id())), dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("Balance "), Format.__default.NatToString((_2_account).dtor_balance())), dafny.DafnySequence.asUnicodeString("  ·  Available ")), Format.__default.NatToString(Bank.__default.Available(_2_account)))));
          } else {
            lines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(lines, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate((_2_account).dtor_name(), dafny.DafnySequence.asUnicodeString("  #")), Format.__default.NatToString((_2_account).dtor_id())), dafny.DafnySequence.asUnicodeString("Closed")));
          }
          _1_i = (_1_i).add(java.math.BigInteger.ONE);
        }
      }
    }
    return lines;
  }
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> DetailLines()
  {
    dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> lines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR));
    if(true) {
      java.math.BigInteger _0_index = java.math.BigInteger.ZERO;
      _0_index = Bank.__default.FindAccount((this.bank.model).dtor_accounts(), this.selected);
      if (!(((_0_index).signum() != -1) && ((_0_index).compareTo(java.math.BigInteger.valueOf(((this.bank.model).dtor_accounts()).length())) < 0))) {
        lines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("That account does not exist."));
        return lines;
      }
      Bank.Account _1_account;
      _1_account = ((Bank.Account)(java.lang.Object)(((this.bank.model).dtor_accounts()).select(dafny.Helpers.toInt((_0_index)))));
      lines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate((_1_account).dtor_name(), dafny.DafnySequence.asUnicodeString("  #")), Format.__default.NatToString((_1_account).dtor_id())), ((((_1_account).dtor_status()).is_Open()) ? (dafny.DafnySequence.asUnicodeString("Open")) : (dafny.DafnySequence.asUnicodeString("Closed"))), dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("Balance "), Format.__default.NatToString((_1_account).dtor_balance())), dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("Available "), Format.__default.NatToString(Bank.__default.Available(_1_account))), dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("Held "), Format.__default.NatToString(Bank.__default.HoldSum((_1_account).dtor_holds()))), dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("Daily limit "), Format.__default.NatToString((_1_account).dtor_dailyLimit())), dafny.DafnySequence.asUnicodeString("  ·  Withdrawn today ")), Format.__default.NatToString((_1_account).dtor_withdrawnToday())));
      java.math.BigInteger _2_i = java.math.BigInteger.ZERO;
      _2_i = java.math.BigInteger.ZERO;
      while ((_2_i).compareTo(java.math.BigInteger.valueOf(((_1_account).dtor_holds()).length())) < 0) {
        Bank.Hold _3_hold;
        _3_hold = ((Bank.Hold)(java.lang.Object)(((_1_account).dtor_holds()).select(dafny.Helpers.toInt((_2_i)))));
        lines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(lines, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("Hold #"), Format.__default.NatToString((_3_hold).dtor_id())), dafny.DafnySequence.asUnicodeString(": ")), Format.__default.NatToString((_3_hold).dtor_amount()))));
        _2_i = (_2_i).add(java.math.BigInteger.ONE);
      }
    }
    return lines;
  }
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> JournalLines()
  {
    dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> lines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR));
    if(true) {
      dafny.DafnySequence<? extends Bank.Entry> _0_entries;
      _0_entries = (this.bank.model).dtor_journal();
      if ((java.math.BigInteger.valueOf((_0_entries).length())).signum() == 0) {
        lines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("No journal entries."));
        return lines;
      }
      lines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR));
      java.math.BigInteger _1_i = java.math.BigInteger.ZERO;
      _1_i = java.math.BigInteger.ZERO;
      while ((_1_i).compareTo(java.math.BigInteger.valueOf((_0_entries).length())) < 0) {
        Bank.Entry _2_entry;
        _2_entry = ((Bank.Entry)(java.lang.Object)((_0_entries).select(dafny.Helpers.toInt((_1_i)))));
        lines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(lines, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("Day "), Format.__default.NatToString((_2_entry).dtor_day())), dafny.DafnySequence.asUnicodeString("  ")), (this).KindName((_2_entry).dtor_kind())), dafny.DafnySequence.asUnicodeString("  acct ")), Format.__default.NatToString((_2_entry).dtor_accountId())), dafny.DafnySequence.asUnicodeString("  other ")), Format.__default.NatToString((_2_entry).dtor_otherId())), dafny.DafnySequence.asUnicodeString("  ")), Format.__default.NatToString((_2_entry).dtor_amount()))));
        _1_i = (_1_i).add(java.math.BigInteger.ONE);
      }
    }
    return lines;
  }
  public java.math.BigInteger FindButton(dafny.DafnySequence<? extends ScreenButton> buttons, java.math.BigInteger tapId)
  {
    java.math.BigInteger index = java.math.BigInteger.ZERO;
    if(true) {
      index = java.math.BigInteger.valueOf(-1L);
      java.math.BigInteger _0_i = java.math.BigInteger.ZERO;
      _0_i = java.math.BigInteger.ZERO;
      while ((_0_i).compareTo(java.math.BigInteger.valueOf((buttons).length())) < 0) {
        if ((java.util.Objects.equals((((ScreenButton)(java.lang.Object)((buttons).select(dafny.Helpers.toInt((_0_i)))))).dtor_tapId(), tapId)) && ((index).signum() == -1)) {
          index = _0_i;
        }
        _0_i = (_0_i).add(java.math.BigInteger.ONE);
      }
    }
    return index;
  }
  public ScreenDesc GetScreen()
  {
    ScreenDesc desc = ScreenDesc.Default();
    if(true) {
      dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _0_header;
      _0_header = (this).HeaderLines();
      if ((this.screen).is_Home()) {
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _1_homeLines;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _out0;
        _out0 = (this).HomeLines();
        _1_homeLines = _out0;
        dafny.DafnySequence<? extends ScreenButton> _2_accountButtons;
        dafny.DafnySequence<? extends ScreenButton> _out1;
        _out1 = (this).AccountButtons();
        _2_accountButtons = _out1;
        desc = ScreenDesc.create(dafny.DafnySequence.asUnicodeString("Proofed Bank"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(_0_header, _1_homeLines), dafny.DafnySequence.<ScreenField> empty(ScreenField._typeDescriptor()), dafny.DafnySequence.<ScreenButton>concatenate(dafny.DafnySequence.<ScreenButton> of(ScreenButton._typeDescriptor(), ScreenButton.create(dafny.DafnySequence.asUnicodeString("New account"), true, __default.ShowNewAccountId()), ScreenButton.create(dafny.DafnySequence.asUnicodeString("Journal"), true, __default.ShowJournalId()), ScreenButton.create(dafny.DafnySequence.asUnicodeString("Undo"), (this.bank).CanUndo(), __default.UndoId()), ScreenButton.create(dafny.DafnySequence.asUnicodeString("Next day"), true, __default.NextDayId())), _2_accountButtons));
      } else if ((this.screen).is_NewAccount()) {
        desc = ScreenDesc.create(dafny.DafnySequence.asUnicodeString("Proofed Bank"), _0_header, dafny.DafnySequence.<ScreenField> of(ScreenField._typeDescriptor(), ScreenField.create(__default.NameFieldId(), dafny.DafnySequence.asUnicodeString("Account name"), this.nameText), ScreenField.create(__default.LimitFieldId(), dafny.DafnySequence.asUnicodeString("Daily limit"), this.limitText)), dafny.DafnySequence.<ScreenButton> of(ScreenButton._typeDescriptor(), ScreenButton.create(dafny.DafnySequence.asUnicodeString("Open account"), true, __default.SubmitOpenAccountId()), ScreenButton.create(dafny.DafnySequence.asUnicodeString("Back"), true, __default.ShowHomeId())));
      } else if ((this.screen).is_Detail()) {
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _3_detailLines;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _out2;
        _out2 = (this).DetailLines();
        _3_detailLines = _out2;
        boolean _4_open;
        _4_open = (this).AccountOpen();
        desc = ScreenDesc.create(dafny.DafnySequence.asUnicodeString("Proofed Bank"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(_0_header, _3_detailLines), dafny.DafnySequence.<ScreenField> of(ScreenField._typeDescriptor(), ScreenField.create(__default.AmountFieldId(), dafny.DafnySequence.asUnicodeString("Amount"), this.amountText), ScreenField.create(__default.TargetFieldId(), dafny.DafnySequence.asUnicodeString("Target account id"), this.targetText), ScreenField.create(__default.HoldFieldId(), dafny.DafnySequence.asUnicodeString("Hold id"), this.holdText)), dafny.DafnySequence.<ScreenButton> of(ScreenButton._typeDescriptor(), ScreenButton.create(dafny.DafnySequence.asUnicodeString("Deposit"), _4_open, __default.DepositId()), ScreenButton.create(dafny.DafnySequence.asUnicodeString("Withdraw"), _4_open, __default.WithdrawId()), ScreenButton.create(dafny.DafnySequence.asUnicodeString("Place hold"), _4_open, __default.PlaceHoldId()), ScreenButton.create(dafny.DafnySequence.asUnicodeString("Transfer"), _4_open, __default.TransferId()), ScreenButton.create(dafny.DafnySequence.asUnicodeString("Capture"), _4_open, __default.CaptureHoldId()), ScreenButton.create(dafny.DafnySequence.asUnicodeString("Release"), _4_open, __default.ReleaseHoldId()), ScreenButton.create(dafny.DafnySequence.asUnicodeString("Close account"), _4_open, __default.CloseAccountId()), ScreenButton.create(dafny.DafnySequence.asUnicodeString("Undo"), (this.bank).CanUndo(), __default.UndoId()), ScreenButton.create(dafny.DafnySequence.asUnicodeString("Back"), true, __default.ShowHomeId())));
      } else {
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _5_journalLines;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _out3;
        _out3 = (this).JournalLines();
        _5_journalLines = _out3;
        desc = ScreenDesc.create(dafny.DafnySequence.asUnicodeString("Proofed Bank"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(_0_header, _5_journalLines), dafny.DafnySequence.<ScreenField> empty(ScreenField._typeDescriptor()), dafny.DafnySequence.<ScreenButton> of(ScreenButton._typeDescriptor(), ScreenButton.create(dafny.DafnySequence.asUnicodeString("Back"), true, __default.ShowHomeId())));
      }
    }
    return desc;
  }
  public void Edit(java.math.BigInteger fieldId, dafny.DafnySequence<? extends dafny.CodePoint> text)
  {
    if (java.util.Objects.equals(fieldId, __default.NameFieldId())) {
      (this).nameText = text;
    } else if (java.util.Objects.equals(fieldId, __default.LimitFieldId())) {
      (this).limitText = text;
    } else if (java.util.Objects.equals(fieldId, __default.AmountFieldId())) {
      (this).amountText = text;
    } else if (java.util.Objects.equals(fieldId, __default.TargetFieldId())) {
      (this).targetText = text;
    } else if (java.util.Objects.equals(fieldId, __default.HoldFieldId())) {
      (this).holdText = text;
    }
  }
  public void Tap(java.math.BigInteger tapId)
  {
    ScreenDesc _0_desc;
    ScreenDesc _out0;
    _out0 = (this).GetScreen();
    _0_desc = _out0;
    java.math.BigInteger _1_index = java.math.BigInteger.ZERO;
    java.math.BigInteger _out1 = java.math.BigInteger.ZERO;
    _out1 = (this).FindButton((_0_desc).dtor_buttons(), tapId);
    _1_index = _out1;
    if (((_1_index).signum() == -1) || (!((((ScreenButton)(java.lang.Object)(((_0_desc).dtor_buttons()).select(dafny.Helpers.toInt((_1_index)))))).dtor_enabled()))) {
      return;
    }
    if (java.util.Objects.equals(tapId, __default.ShowNewAccountId())) {
      (this).screen = Screen.create_NewAccount();
    } else if (java.util.Objects.equals(tapId, __default.ShowJournalId())) {
      (this).screen = Screen.create_Journal();
    } else if (java.util.Objects.equals(tapId, __default.ShowHomeId())) {
      (this).screen = Screen.create_Home();
    } else if (java.util.Objects.equals(tapId, __default.UndoId())) {
      Bank.Outcome _2_outcome;
      Bank.Outcome _out2;
      _out2 = (this.bank).Undo();
      _2_outcome = _out2;
      (this).message = (this).OutcomeMessage(_2_outcome);
    } else if (java.util.Objects.equals(tapId, __default.NextDayId())) {
      Bank.Outcome _3_outcome;
      Bank.Outcome _out3;
      _out3 = (this.bank).NextDay();
      _3_outcome = _out3;
      (this).message = (this).OutcomeMessage(_3_outcome);
    } else if (java.util.Objects.equals(tapId, __default.SubmitOpenAccountId())) {
      boolean _4_limitOk;
      java.math.BigInteger _5_limit = java.math.BigInteger.ZERO;
      boolean _out4;
      java.math.BigInteger _out5 = java.math.BigInteger.ZERO;
      dafny.Tuple2<Boolean, java.math.BigInteger> _outcollector0 = Parse.__default.ParsePositive(this.limitText);
      _out4 = (boolean) (Object) _outcollector0.dtor__0();
      _out5 = (java.math.BigInteger) (Object) _outcollector0.dtor__1();
      _4_limitOk = _out4;
      _5_limit = _out5;
      if ((java.math.BigInteger.valueOf((this.nameText).length())).signum() == 0) {
        (this).message = (this).OutcomeMessage(Bank.Outcome.create_EmptyName());
      } else if (!(_4_limitOk)) {
        (this).message = (this).OutcomeMessage(Bank.Outcome.create_BadAmount());
      } else {
        Bank.Outcome _6_outcome;
        java.math.BigInteger _7_id = java.math.BigInteger.ZERO;
        Bank.Outcome _out6;
        java.math.BigInteger _out7 = java.math.BigInteger.ZERO;
        dafny.Tuple2<Bank.Outcome, java.math.BigInteger> _outcollector1 = (this.bank).OpenAccount(this.nameText, _5_limit);
        _out6 = (Bank.Outcome) (Object) _outcollector1.dtor__0();
        _out7 = (java.math.BigInteger) (Object) _outcollector1.dtor__1();
        _6_outcome = _out6;
        _7_id = _out7;
        (this).message = (this).OutcomeMessage(_6_outcome);
        if ((_6_outcome).is_Success()) {
          (this).selected = _7_id;
          (this).screen = Screen.create_Detail();
          (this).nameText = dafny.DafnySequence.asUnicodeString("");
          (this).limitText = dafny.DafnySequence.asUnicodeString("");
        }
      }
    } else if (java.util.Objects.equals(tapId, __default.DepositId())) {
      (this).ApplyAmountDeposit();
    } else if (java.util.Objects.equals(tapId, __default.WithdrawId())) {
      (this).ApplyAmountWithdraw();
    } else if (java.util.Objects.equals(tapId, __default.PlaceHoldId())) {
      (this).ApplyAmountHold();
    } else if (java.util.Objects.equals(tapId, __default.TransferId())) {
      boolean _8_amountOk;
      java.math.BigInteger _9_amount = java.math.BigInteger.ZERO;
      boolean _out8;
      java.math.BigInteger _out9 = java.math.BigInteger.ZERO;
      dafny.Tuple2<Boolean, java.math.BigInteger> _outcollector2 = Parse.__default.ParsePositive(this.amountText);
      _out8 = (boolean) (Object) _outcollector2.dtor__0();
      _out9 = (java.math.BigInteger) (Object) _outcollector2.dtor__1();
      _8_amountOk = _out8;
      _9_amount = _out9;
      boolean _10_targetOk;
      java.math.BigInteger _11_target = java.math.BigInteger.ZERO;
      boolean _out10;
      java.math.BigInteger _out11 = java.math.BigInteger.ZERO;
      dafny.Tuple2<Boolean, java.math.BigInteger> _outcollector3 = Parse.__default.ParsePositive(this.targetText);
      _out10 = (boolean) (Object) _outcollector3.dtor__0();
      _out11 = (java.math.BigInteger) (Object) _outcollector3.dtor__1();
      _10_targetOk = _out10;
      _11_target = _out11;
      if ((!(_8_amountOk)) || (!(_10_targetOk))) {
        (this).message = (this).OutcomeMessage(Bank.Outcome.create_BadAmount());
      } else {
        Bank.Outcome _12_outcome;
        Bank.Outcome _out12;
        _out12 = (this.bank).Transfer(this.selected, _11_target, _9_amount);
        _12_outcome = _out12;
        (this).message = (this).OutcomeMessage(_12_outcome);
      }
    } else if (java.util.Objects.equals(tapId, __default.CaptureHoldId())) {
      boolean _13_ok;
      java.math.BigInteger _14_holdId = java.math.BigInteger.ZERO;
      boolean _out13;
      java.math.BigInteger _out14 = java.math.BigInteger.ZERO;
      dafny.Tuple2<Boolean, java.math.BigInteger> _outcollector4 = Parse.__default.ParsePositive(this.holdText);
      _out13 = (boolean) (Object) _outcollector4.dtor__0();
      _out14 = (java.math.BigInteger) (Object) _outcollector4.dtor__1();
      _13_ok = _out13;
      _14_holdId = _out14;
      if (!(_13_ok)) {
        (this).message = dafny.DafnySequence.asUnicodeString("Enter a hold id.");
      } else {
        Bank.Outcome _15_outcome;
        Bank.Outcome _out15;
        _out15 = (this.bank).CaptureHold(this.selected, _14_holdId);
        _15_outcome = _out15;
        (this).message = (this).OutcomeMessage(_15_outcome);
      }
    } else if (java.util.Objects.equals(tapId, __default.ReleaseHoldId())) {
      boolean _16_ok;
      java.math.BigInteger _17_holdId = java.math.BigInteger.ZERO;
      boolean _out16;
      java.math.BigInteger _out17 = java.math.BigInteger.ZERO;
      dafny.Tuple2<Boolean, java.math.BigInteger> _outcollector5 = Parse.__default.ParsePositive(this.holdText);
      _out16 = (boolean) (Object) _outcollector5.dtor__0();
      _out17 = (java.math.BigInteger) (Object) _outcollector5.dtor__1();
      _16_ok = _out16;
      _17_holdId = _out17;
      if (!(_16_ok)) {
        (this).message = dafny.DafnySequence.asUnicodeString("Enter a hold id.");
      } else {
        Bank.Outcome _18_outcome;
        Bank.Outcome _out18;
        _out18 = (this.bank).ReleaseHold(this.selected, _17_holdId);
        _18_outcome = _out18;
        (this).message = (this).OutcomeMessage(_18_outcome);
      }
    } else if (java.util.Objects.equals(tapId, __default.CloseAccountId())) {
      Bank.Outcome _19_outcome;
      Bank.Outcome _out19;
      _out19 = (this.bank).CloseAccount(this.selected);
      _19_outcome = _out19;
      (this).message = (this).OutcomeMessage(_19_outcome);
      if ((_19_outcome).is_Success()) {
        (this).screen = Screen.create_Home();
      }
    } else if ((tapId).compareTo(__default.SelectAccountBase()) > 0) {
      java.math.BigInteger _20_id = java.math.BigInteger.ZERO;
      _20_id = (tapId).subtract(__default.SelectAccountBase());
      if ((Bank.__default.FindAccount((this.bank.model).dtor_accounts(), _20_id)).signum() != -1) {
        (this).selected = _20_id;
        (this).screen = Screen.create_Detail();
      }
    }
  }
  public void ApplyAmountDeposit()
  {
    boolean _0_ok;
    java.math.BigInteger _1_amount = java.math.BigInteger.ZERO;
    boolean _out0;
    java.math.BigInteger _out1 = java.math.BigInteger.ZERO;
    dafny.Tuple2<Boolean, java.math.BigInteger> _outcollector0 = Parse.__default.ParsePositive(this.amountText);
    _out0 = (boolean) (Object) _outcollector0.dtor__0();
    _out1 = (java.math.BigInteger) (Object) _outcollector0.dtor__1();
    _0_ok = _out0;
    _1_amount = _out1;
    if (!(_0_ok)) {
      (this).message = (this).OutcomeMessage(Bank.Outcome.create_BadAmount());
    } else {
      Bank.Outcome _2_outcome;
      Bank.Outcome _out2;
      _out2 = (this.bank).Deposit(this.selected, _1_amount);
      _2_outcome = _out2;
      (this).message = (this).OutcomeMessage(_2_outcome);
    }
  }
  public void ApplyAmountWithdraw()
  {
    boolean _0_ok;
    java.math.BigInteger _1_amount = java.math.BigInteger.ZERO;
    boolean _out0;
    java.math.BigInteger _out1 = java.math.BigInteger.ZERO;
    dafny.Tuple2<Boolean, java.math.BigInteger> _outcollector0 = Parse.__default.ParsePositive(this.amountText);
    _out0 = (boolean) (Object) _outcollector0.dtor__0();
    _out1 = (java.math.BigInteger) (Object) _outcollector0.dtor__1();
    _0_ok = _out0;
    _1_amount = _out1;
    if (!(_0_ok)) {
      (this).message = (this).OutcomeMessage(Bank.Outcome.create_BadAmount());
    } else {
      Bank.Outcome _2_outcome;
      Bank.Outcome _out2;
      _out2 = (this.bank).Withdraw(this.selected, _1_amount);
      _2_outcome = _out2;
      (this).message = (this).OutcomeMessage(_2_outcome);
    }
  }
  public void ApplyAmountHold()
  {
    boolean _0_ok;
    java.math.BigInteger _1_amount = java.math.BigInteger.ZERO;
    boolean _out0;
    java.math.BigInteger _out1 = java.math.BigInteger.ZERO;
    dafny.Tuple2<Boolean, java.math.BigInteger> _outcollector0 = Parse.__default.ParsePositive(this.amountText);
    _out0 = (boolean) (Object) _outcollector0.dtor__0();
    _out1 = (java.math.BigInteger) (Object) _outcollector0.dtor__1();
    _0_ok = _out0;
    _1_amount = _out1;
    if (!(_0_ok)) {
      (this).message = (this).OutcomeMessage(Bank.Outcome.create_BadAmount());
    } else {
      Bank.Outcome _2_outcome;
      java.math.BigInteger _3_holdId = java.math.BigInteger.ZERO;
      Bank.Outcome _out2;
      java.math.BigInteger _out3 = java.math.BigInteger.ZERO;
      dafny.Tuple2<Bank.Outcome, java.math.BigInteger> _outcollector1 = (this.bank).PlaceHold(this.selected, _1_amount);
      _out2 = (Bank.Outcome) (Object) _outcollector1.dtor__0();
      _out3 = (java.math.BigInteger) (Object) _outcollector1.dtor__1();
      _2_outcome = _out2;
      _3_holdId = _out3;
      (this).message = (this).OutcomeMessage(_2_outcome);
    }
  }
  @Override
  public java.lang.String toString() {
    return "BankApp.App";
  }
}
