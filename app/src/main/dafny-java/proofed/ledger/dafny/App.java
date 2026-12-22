// Class App
// Dafny class App compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public class App {
  public App() {
    this.bank = null;
    this.page = Page.Default();
    this.selected = java.math.BigInteger.ZERO;
    this.selectedDeal = java.math.BigInteger.ZERO;
    this.amountText = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
    this.nameText = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
    this.limitText = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
    this.targetText = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
    this.holdText = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
    this.message = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
    this.bonusMin = java.math.BigInteger.ZERO;
    this.termMonths = java.math.BigInteger.ZERO;
    this.videoPlaying = false;
    this.sheet = Sheet.Default();
    this.applied = dafny.DafnySequence.<java.math.BigInteger> empty(dafny.TypeDescriptor.BIG_INTEGER);
  }
  public Bank.Bank bank;
  public Page page;
  public java.math.BigInteger selected;
  public java.math.BigInteger selectedDeal;
  public dafny.DafnySequence<? extends dafny.CodePoint> amountText;
  public dafny.DafnySequence<? extends dafny.CodePoint> nameText;
  public dafny.DafnySequence<? extends dafny.CodePoint> limitText;
  public dafny.DafnySequence<? extends dafny.CodePoint> targetText;
  public dafny.DafnySequence<? extends dafny.CodePoint> holdText;
  public dafny.DafnySequence<? extends dafny.CodePoint> message;
  public java.math.BigInteger bonusMin;
  public java.math.BigInteger termMonths;
  public boolean videoPlaying;
  public Sheet sheet;
  public dafny.DafnySequence<? extends java.math.BigInteger> applied;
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
  public dafny.DafnySequence<? extends dafny.CodePoint> DealName(java.math.BigInteger id) {
    if (java.util.Objects.equals(id, __default.DealHighYield())) {
      return dafny.DafnySequence.asUnicodeString("High-yield boost");
    } else if (java.util.Objects.equals(id, __default.DealTravel())) {
      return dafny.DafnySequence.asUnicodeString("Travel card");
    } else if (java.util.Objects.equals(id, __default.DealTerm())) {
      return dafny.DafnySequence.asUnicodeString("Term deposit");
    } else if (java.util.Objects.equals(id, __default.DealWelcome())) {
      return dafny.DafnySequence.asUnicodeString("Welcome credit");
    } else if (java.util.Objects.equals(id, __default.DealLoyalty())) {
      return dafny.DafnySequence.asUnicodeString("Loyalty top-up");
    } else {
      return dafny.DafnySequence.asUnicodeString("Unknown deal");
    }
  }
  public java.math.BigInteger DealBonus(java.math.BigInteger id) {
    if (java.util.Objects.equals(id, __default.DealHighYield())) {
      return java.math.BigInteger.valueOf(25L);
    } else if (java.util.Objects.equals(id, __default.DealTravel())) {
      return java.math.BigInteger.valueOf(40L);
    } else if (java.util.Objects.equals(id, __default.DealTerm())) {
      return java.math.BigInteger.valueOf(10L);
    } else if (java.util.Objects.equals(id, __default.DealWelcome())) {
      return java.math.BigInteger.valueOf(15L);
    } else if (java.util.Objects.equals(id, __default.DealLoyalty())) {
      return java.math.BigInteger.valueOf(30L);
    } else {
      return java.math.BigInteger.ZERO;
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
  public boolean HasOpenAccount() {
    return (this).HasOpen((this.bank.model).dtor_accounts());
  }
  public boolean HasOpen(dafny.DafnySequence<? extends Bank.Account> accounts) {
    if ((java.math.BigInteger.valueOf((accounts).length())).signum() == 0) {
      return false;
    } else {
      return (((((Bank.Account)(java.lang.Object)((accounts).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_status()).is_Open()) || ((this).HasOpen((accounts).drop(java.math.BigInteger.ONE)));
    }
  }
  public boolean Applied(java.math.BigInteger id) {
    return (this).ContainsId(this.applied, id);
  }
  public boolean ContainsId(dafny.DafnySequence<? extends java.math.BigInteger> ids, java.math.BigInteger id)
  {
    if ((java.math.BigInteger.valueOf((ids).length())).signum() == 0) {
      return false;
    } else {
      return (java.util.Objects.equals(((java.math.BigInteger)(java.lang.Object)((ids).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO))))), id)) || ((this).ContainsId((ids).drop(java.math.BigInteger.ONE), id));
    }
  }
  public boolean DealVisible(java.math.BigInteger id) {
    return ((((this).DealBonus(id)).compareTo(this.bonusMin) >= 0) && ((!java.util.Objects.equals(id, __default.DealWelcome())) || ((java.math.BigInteger.valueOf(((this.bank.model).dtor_accounts()).length())).signum() == 0))) && ((!java.util.Objects.equals(id, __default.DealLoyalty())) || ((Bank.__default.TotalBalance((this.bank.model).dtor_accounts())).compareTo(java.math.BigInteger.valueOf(50L)) >= 0));
  }
  public java.math.BigInteger Clamp(java.math.BigInteger n, java.math.BigInteger lo, java.math.BigInteger hi)
  {
    if ((n).compareTo(lo) < 0) {
      return lo;
    } else if ((n).compareTo(hi) > 0) {
      return hi;
    } else {
      return n;
    }
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> ToneVariant(dafny.DafnySequence<? extends dafny.CodePoint> tone) {
    if ((tone).equals(dafny.DafnySequence.asUnicodeString("positive"))) {
      return dafny.DafnySequence.asUnicodeString("default");
    } else if ((tone).equals(dafny.DafnySequence.asUnicodeString("danger"))) {
      return dafny.DafnySequence.asUnicodeString("destructive");
    } else if ((tone).equals(dafny.DafnySequence.asUnicodeString("warning"))) {
      return dafny.DafnySequence.asUnicodeString("outline");
    } else {
      return dafny.DafnySequence.asUnicodeString("secondary");
    }
  }
  public void __ctor()
  {
    Bank.Bank _nw0 = new Bank.Bank();
    _nw0.__ctor();
    (this).bank = _nw0;
    (this).page = Page.create_Home();
    (this).selected = java.math.BigInteger.ZERO;
    (this).selectedDeal = java.math.BigInteger.ZERO;
    (this).amountText = dafny.DafnySequence.asUnicodeString("");
    (this).nameText = dafny.DafnySequence.asUnicodeString("");
    (this).limitText = dafny.DafnySequence.asUnicodeString("");
    (this).targetText = dafny.DafnySequence.asUnicodeString("");
    (this).holdText = dafny.DafnySequence.asUnicodeString("");
    (this).message = dafny.DafnySequence.asUnicodeString("");
    (this).bonusMin = java.math.BigInteger.ZERO;
    (this).termMonths = java.math.BigInteger.valueOf(12L);
    (this).videoPlaying = false;
    (this).sheet = Sheet.create_NoSheet();
    (this).applied = dafny.DafnySequence.<java.math.BigInteger> empty(dafny.TypeDescriptor.BIG_INTEGER);
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> AddNav(SpecBuilder b)
  {
    dafny.DafnySequence<? extends dafny.CodePoint> id = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
    if(true) {
      boolean _0_locked;
      _0_locked = !java.util.Objects.equals(this.sheet, Sheet.create_NoSheet());
      dafny.DafnySequence<? extends dafny.CodePoint> _1_accounts;
      dafny.DafnySequence<? extends dafny.CodePoint> _out0;
      _out0 = (b).AddButton(dafny.DafnySequence.asUnicodeString("Accounts"), !(_0_locked), __default.ShowHomeId(), (((((this.page).is_Home()) || ((this.page).is_NewAccount())) || ((this.page).is_Detail())) ? (dafny.DafnySequence.asUnicodeString("primary")) : (dafny.DafnySequence.asUnicodeString("secondary"))));
      _1_accounts = _out0;
      dafny.DafnySequence<? extends dafny.CodePoint> _2_deals;
      dafny.DafnySequence<? extends dafny.CodePoint> _out1;
      _out1 = (b).AddButton(dafny.DafnySequence.asUnicodeString("Deals"), !(_0_locked), __default.ShowDealsId(), ((((this.page).is_Deals()) || ((this.page).is_DealDetail())) ? (dafny.DafnySequence.asUnicodeString("primary")) : (dafny.DafnySequence.asUnicodeString("secondary"))));
      _2_deals = _out1;
      dafny.DafnySequence<? extends dafny.CodePoint> _3_activity;
      dafny.DafnySequence<? extends dafny.CodePoint> _out2;
      _out2 = (b).AddButton(dafny.DafnySequence.asUnicodeString("Activity"), !(_0_locked), __default.ShowJournalId(), (((this.page).is_Journal()) ? (dafny.DafnySequence.asUnicodeString("primary")) : (dafny.DafnySequence.asUnicodeString("secondary"))));
      _3_activity = _out2;
      dafny.DafnySequence<? extends dafny.CodePoint> _4_bounds;
      dafny.DafnySequence<? extends dafny.CodePoint> _out3;
      _out3 = (b).AddButton(dafny.DafnySequence.asUnicodeString("Bounds"), !(_0_locked), __default.ShowBoundsId(), (((this.page).is_Bounds()) ? (dafny.DafnySequence.asUnicodeString("primary")) : (dafny.DafnySequence.asUnicodeString("secondary"))));
      _4_bounds = _out3;
      dafny.DafnySequence<? extends dafny.CodePoint> _5_help;
      dafny.DafnySequence<? extends dafny.CodePoint> _out4;
      _out4 = (b).AddButton(dafny.DafnySequence.asUnicodeString("Help"), !(_0_locked), __default.ShowHelpId(), (((this.page).is_Help()) ? (dafny.DafnySequence.asUnicodeString("primary")) : (dafny.DafnySequence.asUnicodeString("secondary"))));
      _5_help = _out4;
      dafny.DafnySequence<? extends dafny.CodePoint> _out5;
      _out5 = (b).AddFresh(dafny.DafnySequence.asUnicodeString("nav"), Screen.__default.GridEl(java.math.BigInteger.valueOf(2L), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _1_accounts, _2_deals, _3_activity, _4_bounds, _5_help)));
      id = _out5;
    }
    return id;
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> CrumbText()
  {
    dafny.DafnySequence<? extends dafny.CodePoint> text = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
    if(true) {
      if ((this.page).is_Home()) {
        text = dafny.DafnySequence.asUnicodeString("Accounts");
      } else if ((this.page).is_NewAccount()) {
        text = dafny.DafnySequence.asUnicodeString("Accounts  /  New account");
      } else if ((this.page).is_Detail()) {
        text = dafny.DafnySequence.asUnicodeString("Accounts  /  Account");
      } else if ((this.page).is_Journal()) {
        text = dafny.DafnySequence.asUnicodeString("Activity");
      } else if ((this.page).is_Deals()) {
        text = dafny.DafnySequence.asUnicodeString("Deals");
      } else if ((this.page).is_DealDetail()) {
        text = dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("Deals  /  "), (this).DealName(this.selectedDeal));
      } else if ((this.page).is_Bounds()) {
        text = dafny.DafnySequence.asUnicodeString("Bounds");
      } else {
        text = dafny.DafnySequence.asUnicodeString("Help");
      }
    }
    return text;
  }
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> AddAccountCards(SpecBuilder b)
  {
    dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> ids = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR));
    if(true) {
      dafny.DafnySequence<? extends Bank.Account> _0_accounts;
      _0_accounts = (this.bank.model).dtor_accounts();
      ids = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR));
      java.math.BigInteger _1_i = java.math.BigInteger.ZERO;
      _1_i = java.math.BigInteger.ZERO;
      while ((_1_i).compareTo(java.math.BigInteger.valueOf((_0_accounts).length())) < 0) {
        Bank.Account _2_account;
        _2_account = ((Bank.Account)(java.lang.Object)((_0_accounts).select(dafny.Helpers.toInt((_1_i)))));
        java.math.BigInteger _3_tap = java.math.BigInteger.ZERO;
        _3_tap = (__default.SelectAccountBase()).add((_2_account).dtor_id());
        dafny.DafnySequence<? extends dafny.CodePoint> _4_title;
        dafny.DafnySequence<? extends dafny.CodePoint> _out0;
        _out0 = (b).AddText(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate((_2_account).dtor_name(), dafny.DafnySequence.asUnicodeString("  #")), Format.__default.NatToString((_2_account).dtor_id())), dafny.DafnySequence.asUnicodeString("lead"));
        _4_title = _out0;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _5_children;
        _5_children = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _4_title);
        if (((_2_account).dtor_status()).is_Open()) {
          dafny.DafnySequence<? extends dafny.CodePoint> _6_badge;
          dafny.DafnySequence<? extends dafny.CodePoint> _out1;
          _out1 = (b).AddFresh(dafny.DafnySequence.asUnicodeString("badge"), Screen.__default.BadgeEl(dafny.DafnySequence.asUnicodeString("Open"), (this).ToneVariant(dafny.DafnySequence.asUnicodeString("positive"))));
          _6_badge = _out1;
          dafny.DafnySequence<? extends dafny.CodePoint> _7_balance;
          dafny.DafnySequence<? extends dafny.CodePoint> _out2;
          _out2 = (b).AddText(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("Balance "), Format.__default.NatToString((_2_account).dtor_balance())), dafny.DafnySequence.asUnicodeString("body"));
          _7_balance = _out2;
          dafny.DafnySequence<? extends dafny.CodePoint> _8_available;
          dafny.DafnySequence<? extends dafny.CodePoint> _out3;
          _out3 = (b).AddText(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("Available "), Format.__default.NatToString(Bank.__default.Available(_2_account))), dafny.DafnySequence.asUnicodeString("body"));
          _8_available = _out3;
          dafny.DafnySequence<? extends dafny.CodePoint> _9_progress;
          dafny.DafnySequence<? extends dafny.CodePoint> _out4;
          _out4 = (b).AddFresh(dafny.DafnySequence.asUnicodeString("prog"), Screen.__default.ProgressEl(dafny.DafnySequence.asUnicodeString("Daily limit used"), (_2_account).dtor_withdrawnToday(), (_2_account).dtor_dailyLimit()));
          _9_progress = _out4;
          dafny.DafnySequence<? extends dafny.CodePoint> _10_openBtn;
          dafny.DafnySequence<? extends dafny.CodePoint> _out5;
          _out5 = (b).AddButton(dafny.DafnySequence.asUnicodeString("Open account"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), _3_tap, dafny.DafnySequence.asUnicodeString("primary"));
          _10_openBtn = _out5;
          _5_children = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(_5_children, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _6_badge, _7_balance, _8_available, _9_progress, _10_openBtn));
        } else {
          dafny.DafnySequence<? extends dafny.CodePoint> _11_badge;
          dafny.DafnySequence<? extends dafny.CodePoint> _out6;
          _out6 = (b).AddFresh(dafny.DafnySequence.asUnicodeString("badge"), Screen.__default.BadgeEl(dafny.DafnySequence.asUnicodeString("Closed"), (this).ToneVariant(dafny.DafnySequence.asUnicodeString("neutral"))));
          _11_badge = _out6;
          dafny.DafnySequence<? extends dafny.CodePoint> _12_closed;
          dafny.DafnySequence<? extends dafny.CodePoint> _out7;
          _out7 = (b).AddText(dafny.DafnySequence.asUnicodeString("Closed"), dafny.DafnySequence.asUnicodeString("body"));
          _12_closed = _out7;
          dafny.DafnySequence<? extends dafny.CodePoint> _13_viewBtn;
          dafny.DafnySequence<? extends dafny.CodePoint> _out8;
          _out8 = (b).AddButton(dafny.DafnySequence.asUnicodeString("View account"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), _3_tap, dafny.DafnySequence.asUnicodeString("secondary"));
          _13_viewBtn = _out8;
          _5_children = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(_5_children, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _11_badge, _12_closed, _13_viewBtn));
        }
        dafny.DafnySequence<? extends dafny.CodePoint> _14_card;
        dafny.DafnySequence<? extends dafny.CodePoint> _out9;
        _out9 = (b).AddFresh(dafny.DafnySequence.asUnicodeString("card"), Screen.__default.CardEl(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate((_2_account).dtor_name(), dafny.DafnySequence.asUnicodeString("  #")), Format.__default.NatToString((_2_account).dtor_id())), _5_children));
        _14_card = _out9;
        ids = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(ids, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _14_card));
        _1_i = (_1_i).add(java.math.BigInteger.ONE);
      }
    }
    return ids;
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> AddDealCard(SpecBuilder b, java.math.BigInteger id)
  {
    dafny.DafnySequence<? extends dafny.CodePoint> cardId = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
    if(true) {
      java.math.BigInteger _0_openTap = java.math.BigInteger.ZERO;
      _0_openTap = (__default.SelectDealBase()).add(id);
      java.math.BigInteger _1_applyTap = java.math.BigInteger.ZERO;
      _1_applyTap = (__default.ApplyDealBase()).add(id);
      java.math.BigInteger _2_watchTap = java.math.BigInteger.ZERO;
      _2_watchTap = (__default.WatchDealBase()).add(id);
      boolean _3_canApply;
      _3_canApply = (((this).HasOpenAccount()) && (!((this).Applied(id)))) && (java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()));
      dafny.DafnySequence<? extends dafny.CodePoint> _4_title;
      dafny.DafnySequence<? extends dafny.CodePoint> _out0;
      _out0 = (b).AddText((this).DealName(id), dafny.DafnySequence.asUnicodeString("lead"));
      _4_title = _out0;
      dafny.DafnySequence<? extends dafny.CodePoint> _5_bonus;
      dafny.DafnySequence<? extends dafny.CodePoint> _out1;
      _out1 = (b).AddFresh(dafny.DafnySequence.asUnicodeString("badge"), Screen.__default.BadgeEl(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("Bonus "), Format.__default.NatToString((this).DealBonus(id))), (this).ToneVariant(dafny.DafnySequence.asUnicodeString("warning"))));
      _5_bonus = _out1;
      dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _6_children;
      _6_children = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _4_title, _5_bonus);
      if ((this).Applied(id)) {
        dafny.DafnySequence<? extends dafny.CodePoint> _7_appliedBadge;
        dafny.DafnySequence<? extends dafny.CodePoint> _out2;
        _out2 = (b).AddFresh(dafny.DafnySequence.asUnicodeString("badge"), Screen.__default.BadgeEl(dafny.DafnySequence.asUnicodeString("Applied"), (this).ToneVariant(dafny.DafnySequence.asUnicodeString("positive"))));
        _7_appliedBadge = _out2;
        _6_children = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(_6_children, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _7_appliedBadge));
      }
      if (java.util.Objects.equals(id, __default.DealHighYield())) {
        java.math.BigInteger _8_total = java.math.BigInteger.ZERO;
        _8_total = Bank.__default.TotalBalance((this.bank.model).dtor_accounts());
        java.math.BigInteger _9_shown = java.math.BigInteger.ZERO;
        if ((_8_total).compareTo(java.math.BigInteger.valueOf(100L)) > 0) {
          _9_shown = java.math.BigInteger.valueOf(100L);
        } else {
          _9_shown = _8_total;
        }
        dafny.DafnySequence<? extends dafny.CodePoint> _10_extra;
        dafny.DafnySequence<? extends dafny.CodePoint> _out3;
        _out3 = (b).AddFresh(dafny.DafnySequence.asUnicodeString("badge"), Screen.__default.BadgeEl(dafny.DafnySequence.asUnicodeString("New"), (this).ToneVariant(dafny.DafnySequence.asUnicodeString("positive"))));
        _10_extra = _out3;
        dafny.DafnySequence<? extends dafny.CodePoint> _11_line;
        dafny.DafnySequence<? extends dafny.CodePoint> _out4;
        _out4 = (b).AddText(dafny.DafnySequence.asUnicodeString("Unlocks after the bank total reaches 100."), dafny.DafnySequence.asUnicodeString("body"));
        _11_line = _out4;
        dafny.DafnySequence<? extends dafny.CodePoint> _12_progress;
        dafny.DafnySequence<? extends dafny.CodePoint> _out5;
        _out5 = (b).AddFresh(dafny.DafnySequence.asUnicodeString("prog"), Screen.__default.ProgressEl(dafny.DafnySequence.asUnicodeString("Toward unlock"), _9_shown, java.math.BigInteger.valueOf(100L)));
        _12_progress = _out5;
        dafny.DafnySequence<? extends dafny.CodePoint> _13_openBtn;
        dafny.DafnySequence<? extends dafny.CodePoint> _out6;
        _out6 = (b).AddButton(dafny.DafnySequence.asUnicodeString("Open deal"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), _0_openTap, dafny.DafnySequence.asUnicodeString("secondary"));
        _13_openBtn = _out6;
        dafny.DafnySequence<? extends dafny.CodePoint> _14_applyBtn;
        dafny.DafnySequence<? extends dafny.CodePoint> _out7;
        _out7 = (b).AddButton((((this).Applied(id)) ? (dafny.DafnySequence.asUnicodeString("Applied")) : (dafny.DafnySequence.asUnicodeString("Apply"))), _3_canApply, _1_applyTap, dafny.DafnySequence.asUnicodeString("primary"));
        _14_applyBtn = _out7;
        _6_children = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(_6_children, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _10_extra, _11_line, _12_progress, _13_openBtn, _14_applyBtn));
      } else if (java.util.Objects.equals(id, __default.DealTravel())) {
        dafny.DafnySequence<? extends dafny.CodePoint> _15_extra;
        dafny.DafnySequence<? extends dafny.CodePoint> _out8;
        _out8 = (b).AddFresh(dafny.DafnySequence.asUnicodeString("badge"), Screen.__default.BadgeEl(dafny.DafnySequence.asUnicodeString("Limited"), (this).ToneVariant(dafny.DafnySequence.asUnicodeString("danger"))));
        _15_extra = _out8;
        dafny.DafnySequence<? extends dafny.CodePoint> _16_line;
        dafny.DafnySequence<? extends dafny.CodePoint> _out9;
        _out9 = (b).AddText(dafny.DafnySequence.asUnicodeString("Watch the product clip, then apply."), dafny.DafnySequence.asUnicodeString("body"));
        _16_line = _out9;
        dafny.DafnySequence<? extends dafny.CodePoint> _17_watchBtn;
        dafny.DafnySequence<? extends dafny.CodePoint> _out10;
        _out10 = (b).AddButton(dafny.DafnySequence.asUnicodeString("Watch"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), _2_watchTap, dafny.DafnySequence.asUnicodeString("secondary"));
        _17_watchBtn = _out10;
        dafny.DafnySequence<? extends dafny.CodePoint> _18_openBtn;
        dafny.DafnySequence<? extends dafny.CodePoint> _out11;
        _out11 = (b).AddButton(dafny.DafnySequence.asUnicodeString("Open deal"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), _0_openTap, dafny.DafnySequence.asUnicodeString("secondary"));
        _18_openBtn = _out11;
        dafny.DafnySequence<? extends dafny.CodePoint> _19_applyBtn;
        dafny.DafnySequence<? extends dafny.CodePoint> _out12;
        _out12 = (b).AddButton((((this).Applied(id)) ? (dafny.DafnySequence.asUnicodeString("Applied")) : (dafny.DafnySequence.asUnicodeString("Apply"))), _3_canApply, _1_applyTap, dafny.DafnySequence.asUnicodeString("primary"));
        _19_applyBtn = _out12;
        _6_children = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(_6_children, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _15_extra, _16_line, _17_watchBtn, _18_openBtn, _19_applyBtn));
      } else if (java.util.Objects.equals(id, __default.DealTerm())) {
        dafny.DafnySequence<? extends dafny.CodePoint> _20_line;
        dafny.DafnySequence<? extends dafny.CodePoint> _out13;
        _out13 = (b).AddText(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("Current term "), Format.__default.NatToString(this.termMonths)), dafny.DafnySequence.asUnicodeString(" months.")), dafny.DafnySequence.asUnicodeString("body"));
        _20_line = _out13;
        dafny.DafnySequence<? extends dafny.CodePoint> _21_openBtn;
        dafny.DafnySequence<? extends dafny.CodePoint> _out14;
        _out14 = (b).AddButton(dafny.DafnySequence.asUnicodeString("Open deal"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), _0_openTap, dafny.DafnySequence.asUnicodeString("secondary"));
        _21_openBtn = _out14;
        dafny.DafnySequence<? extends dafny.CodePoint> _22_applyBtn;
        dafny.DafnySequence<? extends dafny.CodePoint> _out15;
        _out15 = (b).AddButton((((this).Applied(id)) ? (dafny.DafnySequence.asUnicodeString("Applied")) : (dafny.DafnySequence.asUnicodeString("Apply"))), _3_canApply, _1_applyTap, dafny.DafnySequence.asUnicodeString("primary"));
        _22_applyBtn = _out15;
        _6_children = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(_6_children, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _20_line, _21_openBtn, _22_applyBtn));
      } else if (java.util.Objects.equals(id, __default.DealWelcome())) {
        dafny.DafnySequence<? extends dafny.CodePoint> _23_extra;
        dafny.DafnySequence<? extends dafny.CodePoint> _out16;
        _out16 = (b).AddFresh(dafny.DafnySequence.asUnicodeString("badge"), Screen.__default.BadgeEl(dafny.DafnySequence.asUnicodeString("First account"), (this).ToneVariant(dafny.DafnySequence.asUnicodeString("neutral"))));
        _23_extra = _out16;
        dafny.DafnySequence<? extends dafny.CodePoint> _24_line;
        dafny.DafnySequence<? extends dafny.CodePoint> _out17;
        _out17 = (b).AddText(dafny.DafnySequence.asUnicodeString("Listed only while the bank has no accounts."), dafny.DafnySequence.asUnicodeString("body"));
        _24_line = _out17;
        dafny.DafnySequence<? extends dafny.CodePoint> _25_openBtn;
        dafny.DafnySequence<? extends dafny.CodePoint> _out18;
        _out18 = (b).AddButton(dafny.DafnySequence.asUnicodeString("Open deal"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), _0_openTap, dafny.DafnySequence.asUnicodeString("secondary"));
        _25_openBtn = _out18;
        dafny.DafnySequence<? extends dafny.CodePoint> _26_applyBtn;
        dafny.DafnySequence<? extends dafny.CodePoint> _out19;
        _out19 = (b).AddButton(dafny.DafnySequence.asUnicodeString("Apply"), false, _1_applyTap, dafny.DafnySequence.asUnicodeString("primary"));
        _26_applyBtn = _out19;
        _6_children = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(_6_children, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _23_extra, _24_line, _25_openBtn, _26_applyBtn));
      } else {
        java.math.BigInteger _27_total = java.math.BigInteger.ZERO;
        _27_total = Bank.__default.TotalBalance((this.bank.model).dtor_accounts());
        dafny.DafnySequence<? extends dafny.CodePoint> _28_extra;
        dafny.DafnySequence<? extends dafny.CodePoint> _out20;
        _out20 = (b).AddFresh(dafny.DafnySequence.asUnicodeString("badge"), Screen.__default.BadgeEl(dafny.DafnySequence.asUnicodeString("Balance 50+"), (this).ToneVariant(dafny.DafnySequence.asUnicodeString("positive"))));
        _28_extra = _out20;
        dafny.DafnySequence<? extends dafny.CodePoint> _29_line;
        dafny.DafnySequence<? extends dafny.CodePoint> _out21;
        _out21 = (b).AddText(dafny.DafnySequence.asUnicodeString("Listed only when the bank total is at least 50."), dafny.DafnySequence.asUnicodeString("body"));
        _29_line = _out21;
        dafny.DafnySequence<? extends dafny.CodePoint> _30_progress;
        dafny.DafnySequence<? extends dafny.CodePoint> _out22;
        _out22 = (b).AddFresh(dafny.DafnySequence.asUnicodeString("prog"), Screen.__default.ProgressEl(dafny.DafnySequence.asUnicodeString("Bank total"), (((_27_total).compareTo(java.math.BigInteger.valueOf(50L)) > 0) ? (java.math.BigInteger.valueOf(50L)) : (_27_total)), java.math.BigInteger.valueOf(50L)));
        _30_progress = _out22;
        dafny.DafnySequence<? extends dafny.CodePoint> _31_openBtn;
        dafny.DafnySequence<? extends dafny.CodePoint> _out23;
        _out23 = (b).AddButton(dafny.DafnySequence.asUnicodeString("Open deal"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), _0_openTap, dafny.DafnySequence.asUnicodeString("secondary"));
        _31_openBtn = _out23;
        dafny.DafnySequence<? extends dafny.CodePoint> _32_applyBtn;
        dafny.DafnySequence<? extends dafny.CodePoint> _out24;
        _out24 = (b).AddButton((((this).Applied(id)) ? (dafny.DafnySequence.asUnicodeString("Applied")) : (dafny.DafnySequence.asUnicodeString("Apply"))), _3_canApply, _1_applyTap, dafny.DafnySequence.asUnicodeString("primary"));
        _32_applyBtn = _out24;
        _6_children = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(_6_children, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _28_extra, _29_line, _30_progress, _31_openBtn, _32_applyBtn));
      }
      dafny.DafnySequence<? extends dafny.CodePoint> _out25;
      _out25 = (b).AddFresh(dafny.DafnySequence.asUnicodeString("card"), Screen.__default.CardEl((this).DealName(id), _6_children));
      cardId = _out25;
    }
    return cardId;
  }
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> AddDealCards(SpecBuilder b)
  {
    dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> ids = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR));
    if(true) {
      ids = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR));
      dafny.DafnySequence<? extends java.math.BigInteger> _0_idsToShow;
      _0_idsToShow = dafny.DafnySequence.<java.math.BigInteger> of(dafny.TypeDescriptor.BIG_INTEGER, __default.DealHighYield(), __default.DealTravel(), __default.DealTerm(), __default.DealWelcome(), __default.DealLoyalty());
      java.math.BigInteger _1_i = java.math.BigInteger.ZERO;
      _1_i = java.math.BigInteger.ZERO;
      while ((_1_i).compareTo(java.math.BigInteger.valueOf((_0_idsToShow).length())) < 0) {
        java.math.BigInteger _2_id = java.math.BigInteger.ZERO;
        _2_id = ((java.math.BigInteger)(java.lang.Object)((_0_idsToShow).select(dafny.Helpers.toInt((_1_i)))));
        if ((this).DealVisible(_2_id)) {
          dafny.DafnySequence<? extends dafny.CodePoint> _3_card;
          dafny.DafnySequence<? extends dafny.CodePoint> _out0;
          _out0 = (this).AddDealCard(b, _2_id);
          _3_card = _out0;
          ids = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(ids, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _3_card));
        }
        _1_i = (_1_i).add(java.math.BigInteger.ONE);
      }
    }
    return ids;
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
    }
    return lines;
  }
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> HoldLines()
  {
    dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> lines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR));
    if(true) {
      java.math.BigInteger _0_index = java.math.BigInteger.ZERO;
      _0_index = Bank.__default.FindAccount((this.bank.model).dtor_accounts(), this.selected);
      lines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR));
      if (!(((_0_index).signum() != -1) && ((_0_index).compareTo(java.math.BigInteger.valueOf(((this.bank.model).dtor_accounts()).length())) < 0))) {
        return lines;
      }
      dafny.DafnySequence<? extends Bank.Hold> _1_holds;
      _1_holds = (((Bank.Account)(java.lang.Object)(((this.bank.model).dtor_accounts()).select(dafny.Helpers.toInt((_0_index)))))).dtor_holds();
      java.math.BigInteger _2_i = java.math.BigInteger.ZERO;
      _2_i = java.math.BigInteger.ZERO;
      while ((_2_i).compareTo(java.math.BigInteger.valueOf((_1_holds).length())) < 0) {
        Bank.Hold _3_hold;
        _3_hold = ((Bank.Hold)(java.lang.Object)((_1_holds).select(dafny.Helpers.toInt((_2_i)))));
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
  public dafny.DafnySequence<? extends dafny.CodePoint> AddVideo(SpecBuilder b, dafny.DafnySequence<? extends dafny.CodePoint> poster, dafny.DafnySequence<? extends dafny.CodePoint> overlay)
  {
    dafny.DafnySequence<? extends dafny.CodePoint> id = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
    if(true) {
      dafny.DafnySequence<? extends dafny.CodePoint> _0_action;
      dafny.DafnySequence<? extends dafny.CodePoint> _out0;
      _out0 = (b).AddButton(((this.videoPlaying) ? (dafny.DafnySequence.asUnicodeString("Pause")) : (dafny.DafnySequence.asUnicodeString("Play"))), true, ((this.videoPlaying) ? (__default.PauseVideoId()) : (__default.PlayVideoId())), dafny.DafnySequence.asUnicodeString("secondary"));
      _0_action = _out0;
      dafny.DafnySequence<? extends dafny.CodePoint> _out1;
      _out1 = (b).AddFresh(dafny.DafnySequence.asUnicodeString("video"), Screen.__default.VideoEl(poster, overlay, this.videoPlaying, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _0_action)));
      id = _out1;
    }
    return id;
  }
  public Screen.Spec GetScreen()
  {
    Screen.Spec spec = Screen.Spec.Default();
    if(true) {
      SpecBuilder _0_b;
      SpecBuilder _nw0 = new SpecBuilder();
      _nw0.__ctor();
      _0_b = _nw0;
      dafny.DafnySequence<? extends dafny.CodePoint> _1_title;
      dafny.DafnySequence<? extends dafny.CodePoint> _out0;
      _out0 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("title"), Screen.__default.HeadingEl(dafny.DafnySequence.asUnicodeString("Proofed Bank"), dafny.DafnySequence.asUnicodeString("h1")));
      _1_title = _out0;
      dafny.DafnySequence<? extends dafny.CodePoint> _2_nav;
      dafny.DafnySequence<? extends dafny.CodePoint> _out1;
      _out1 = (this).AddNav(_0_b);
      _2_nav = _out1;
      dafny.DafnySequence<? extends dafny.CodePoint> _3_crumbs;
      dafny.DafnySequence<? extends dafny.CodePoint> _out2;
      _out2 = (this).CrumbText();
      _3_crumbs = _out2;
      dafny.DafnySequence<? extends dafny.CodePoint> _4_crumbId;
      dafny.DafnySequence<? extends dafny.CodePoint> _out3;
      _out3 = (_0_b).AddText(_3_crumbs, dafny.DafnySequence.asUnicodeString("caption"));
      _4_crumbId = _out3;
      dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _5_headerIds;
      dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _out4;
      _out4 = (_0_b).AddTexts((this).HeaderLines(), dafny.DafnySequence.asUnicodeString("body"));
      _5_headerIds = _out4;
      dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _6_bodyIds;
      _6_bodyIds = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR));
      if ((this.page).is_Home()) {
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _7_cards;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _out5;
        _out5 = (this).AddAccountCards(_0_b);
        _7_cards = _out5;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _8_lines;
        _8_lines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR));
        if ((java.math.BigInteger.valueOf((_7_cards).length())).signum() == 0) {
          _8_lines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("No accounts yet."));
        }
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _9_lineIds;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _out6;
        _out6 = (_0_b).AddTexts(_8_lines, dafny.DafnySequence.asUnicodeString("body"));
        _9_lineIds = _out6;
        dafny.DafnySequence<? extends dafny.CodePoint> _10_newBtn;
        dafny.DafnySequence<? extends dafny.CodePoint> _out7;
        _out7 = (_0_b).AddButton(dafny.DafnySequence.asUnicodeString("New account"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), __default.ShowNewAccountId(), dafny.DafnySequence.asUnicodeString("primary"));
        _10_newBtn = _out7;
        dafny.DafnySequence<? extends dafny.CodePoint> _11_undoBtn;
        dafny.DafnySequence<? extends dafny.CodePoint> _out8;
        _out8 = (_0_b).AddButton(dafny.DafnySequence.asUnicodeString("Undo"), (java.util.Objects.equals(this.sheet, Sheet.create_NoSheet())) && ((this.bank).CanUndo()), __default.UndoId(), dafny.DafnySequence.asUnicodeString("secondary"));
        _11_undoBtn = _out8;
        dafny.DafnySequence<? extends dafny.CodePoint> _12_nextBtn;
        dafny.DafnySequence<? extends dafny.CodePoint> _out9;
        _out9 = (_0_b).AddButton(dafny.DafnySequence.asUnicodeString("Next day"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), __default.NextDayId(), dafny.DafnySequence.asUnicodeString("primary"));
        _12_nextBtn = _out9;
        dafny.DafnySequence<? extends dafny.CodePoint> _13_section;
        dafny.DafnySequence<? extends dafny.CodePoint> _out10;
        _out10 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("card"), Screen.__default.CardEl(dafny.DafnySequence.asUnicodeString("Accounts"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(_9_lineIds, _7_cards), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _10_newBtn, _11_undoBtn, _12_nextBtn))));
        _13_section = _out10;
        _6_bodyIds = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _13_section);
      } else if ((this.page).is_NewAccount()) {
        dafny.DafnySequence<? extends dafny.CodePoint> _14_nameField;
        dafny.DafnySequence<? extends dafny.CodePoint> _out11;
        _out11 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("in"), Screen.__default.InputEl(dafny.DafnySequence.asUnicodeString("Account name"), dafny.DafnySequence.asUnicodeString("name"), this.nameText, __default.NameFieldId()));
        _14_nameField = _out11;
        dafny.DafnySequence<? extends dafny.CodePoint> _15_limitField;
        dafny.DafnySequence<? extends dafny.CodePoint> _out12;
        _out12 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("in"), Screen.__default.InputEl(dafny.DafnySequence.asUnicodeString("Daily limit"), dafny.DafnySequence.asUnicodeString("limit"), this.limitText, __default.LimitFieldId()));
        _15_limitField = _out12;
        dafny.DafnySequence<? extends dafny.CodePoint> _16_openBtn;
        dafny.DafnySequence<? extends dafny.CodePoint> _out13;
        _out13 = (_0_b).AddButton(dafny.DafnySequence.asUnicodeString("Open account"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), __default.SubmitOpenAccountId(), dafny.DafnySequence.asUnicodeString("primary"));
        _16_openBtn = _out13;
        dafny.DafnySequence<? extends dafny.CodePoint> _17_backBtn;
        dafny.DafnySequence<? extends dafny.CodePoint> _out14;
        _out14 = (_0_b).AddButton(dafny.DafnySequence.asUnicodeString("Back"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), __default.ShowHomeId(), dafny.DafnySequence.asUnicodeString("secondary"));
        _17_backBtn = _out14;
        dafny.DafnySequence<? extends dafny.CodePoint> _18_section;
        dafny.DafnySequence<? extends dafny.CodePoint> _out15;
        _out15 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("card"), Screen.__default.CardEl(dafny.DafnySequence.asUnicodeString("New account"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _14_nameField, _15_limitField, _16_openBtn, _17_backBtn)));
        _18_section = _out15;
        _6_bodyIds = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _18_section);
      } else if ((this.page).is_Detail()) {
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _19_detailLines;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _out16;
        _out16 = (this).DetailLines();
        _19_detailLines = _out16;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _20_holdLines;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _out17;
        _out17 = (this).HoldLines();
        _20_holdLines = _out17;
        boolean _21_open;
        _21_open = ((this).AccountOpen()) && (java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()));
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _22_lineIds;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _out18;
        _out18 = (_0_b).AddTexts(_19_detailLines, dafny.DafnySequence.asUnicodeString("body"));
        _22_lineIds = _out18;
        dafny.DafnySequence<? extends dafny.CodePoint> _23_amount;
        dafny.DafnySequence<? extends dafny.CodePoint> _out19;
        _out19 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("in"), Screen.__default.InputEl(dafny.DafnySequence.asUnicodeString("Amount"), dafny.DafnySequence.asUnicodeString("amount"), this.amountText, __default.AmountFieldId()));
        _23_amount = _out19;
        dafny.DafnySequence<? extends dafny.CodePoint> _24_target;
        dafny.DafnySequence<? extends dafny.CodePoint> _out20;
        _out20 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("in"), Screen.__default.InputEl(dafny.DafnySequence.asUnicodeString("Target account id"), dafny.DafnySequence.asUnicodeString("target"), this.targetText, __default.TargetFieldId()));
        _24_target = _out20;
        dafny.DafnySequence<? extends dafny.CodePoint> _25_hold;
        dafny.DafnySequence<? extends dafny.CodePoint> _out21;
        _out21 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("in"), Screen.__default.InputEl(dafny.DafnySequence.asUnicodeString("Hold id"), dafny.DafnySequence.asUnicodeString("hold"), this.holdText, __default.HoldFieldId()));
        _25_hold = _out21;
        dafny.DafnySequence<? extends dafny.CodePoint> _26_deposit;
        dafny.DafnySequence<? extends dafny.CodePoint> _out22;
        _out22 = (_0_b).AddButton(dafny.DafnySequence.asUnicodeString("Deposit"), _21_open, __default.DepositId(), dafny.DafnySequence.asUnicodeString("primary"));
        _26_deposit = _out22;
        dafny.DafnySequence<? extends dafny.CodePoint> _27_withdraw;
        dafny.DafnySequence<? extends dafny.CodePoint> _out23;
        _out23 = (_0_b).AddButton(dafny.DafnySequence.asUnicodeString("Withdraw"), _21_open, __default.WithdrawId(), dafny.DafnySequence.asUnicodeString("primary"));
        _27_withdraw = _out23;
        dafny.DafnySequence<? extends dafny.CodePoint> _28_place;
        dafny.DafnySequence<? extends dafny.CodePoint> _out24;
        _out24 = (_0_b).AddButton(dafny.DafnySequence.asUnicodeString("Place hold"), _21_open, __default.PlaceHoldId(), dafny.DafnySequence.asUnicodeString("secondary"));
        _28_place = _out24;
        dafny.DafnySequence<? extends dafny.CodePoint> _29_transfer;
        dafny.DafnySequence<? extends dafny.CodePoint> _out25;
        _out25 = (_0_b).AddButton(dafny.DafnySequence.asUnicodeString("Transfer"), _21_open, __default.TransferId(), dafny.DafnySequence.asUnicodeString("secondary"));
        _29_transfer = _out25;
        dafny.DafnySequence<? extends dafny.CodePoint> _30_capture;
        dafny.DafnySequence<? extends dafny.CodePoint> _out26;
        _out26 = (_0_b).AddButton(dafny.DafnySequence.asUnicodeString("Capture"), _21_open, __default.CaptureHoldId(), dafny.DafnySequence.asUnicodeString("secondary"));
        _30_capture = _out26;
        dafny.DafnySequence<? extends dafny.CodePoint> _31_release;
        dafny.DafnySequence<? extends dafny.CodePoint> _out27;
        _out27 = (_0_b).AddButton(dafny.DafnySequence.asUnicodeString("Release"), _21_open, __default.ReleaseHoldId(), dafny.DafnySequence.asUnicodeString("secondary"));
        _31_release = _out27;
        dafny.DafnySequence<? extends dafny.CodePoint> _32_close;
        dafny.DafnySequence<? extends dafny.CodePoint> _out28;
        _out28 = (_0_b).AddButton(dafny.DafnySequence.asUnicodeString("Close account"), _21_open, __default.CloseAccountId(), dafny.DafnySequence.asUnicodeString("secondary"));
        _32_close = _out28;
        dafny.DafnySequence<? extends dafny.CodePoint> _33_undo;
        dafny.DafnySequence<? extends dafny.CodePoint> _out29;
        _out29 = (_0_b).AddButton(dafny.DafnySequence.asUnicodeString("Undo"), (java.util.Objects.equals(this.sheet, Sheet.create_NoSheet())) && ((this.bank).CanUndo()), __default.UndoId(), dafny.DafnySequence.asUnicodeString("secondary"));
        _33_undo = _out29;
        dafny.DafnySequence<? extends dafny.CodePoint> _34_back;
        dafny.DafnySequence<? extends dafny.CodePoint> _out30;
        _out30 = (_0_b).AddButton(dafny.DafnySequence.asUnicodeString("Back"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), __default.ShowHomeId(), dafny.DafnySequence.asUnicodeString("secondary"));
        _34_back = _out30;
        dafny.DafnySequence<? extends dafny.CodePoint> _35_section;
        dafny.DafnySequence<? extends dafny.CodePoint> _out31;
        _out31 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("card"), Screen.__default.CardEl(dafny.DafnySequence.asUnicodeString("Account"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(_22_lineIds, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _23_amount, _24_target, _25_hold, _26_deposit, _27_withdraw, _28_place, _29_transfer, _30_capture, _31_release, _32_close, _33_undo, _34_back))));
        _35_section = _out31;
        _6_bodyIds = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _35_section);
        if ((java.math.BigInteger.valueOf((_20_holdLines).length())).signum() == 1) {
          dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _36_holdIds;
          dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _out32;
          _out32 = (_0_b).AddTexts(_20_holdLines, dafny.DafnySequence.asUnicodeString("body"));
          _36_holdIds = _out32;
          dafny.DafnySequence<? extends dafny.CodePoint> _37_holds;
          dafny.DafnySequence<? extends dafny.CodePoint> _out33;
          _out33 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("card"), Screen.__default.CardEl(dafny.DafnySequence.asUnicodeString("Holds"), _36_holdIds));
          _37_holds = _out33;
          _6_bodyIds = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(_6_bodyIds, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _37_holds));
        }
      } else if ((this.page).is_Journal()) {
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _38_journalLines;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _out34;
        _out34 = (this).JournalLines();
        _38_journalLines = _out34;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _39_lineIds;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _out35;
        _out35 = (_0_b).AddTexts(_38_journalLines, dafny.DafnySequence.asUnicodeString("body"));
        _39_lineIds = _out35;
        dafny.DafnySequence<? extends dafny.CodePoint> _40_back;
        dafny.DafnySequence<? extends dafny.CodePoint> _out36;
        _out36 = (_0_b).AddButton(dafny.DafnySequence.asUnicodeString("Back"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), __default.ShowHomeId(), dafny.DafnySequence.asUnicodeString("secondary"));
        _40_back = _out36;
        dafny.DafnySequence<? extends dafny.CodePoint> _41_section;
        dafny.DafnySequence<? extends dafny.CodePoint> _out37;
        _out37 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("card"), Screen.__default.CardEl(dafny.DafnySequence.asUnicodeString("Journal"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(_39_lineIds, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _40_back))));
        _41_section = _out37;
        _6_bodyIds = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _41_section);
      } else if ((this.page).is_Deals()) {
        dafny.DafnySequence<? extends dafny.CodePoint> _42_filterLine;
        dafny.DafnySequence<? extends dafny.CodePoint> _out38;
        _out38 = (_0_b).AddText(dafny.DafnySequence.asUnicodeString("Hide deals whose bonus is below this value."), dafny.DafnySequence.asUnicodeString("body"));
        _42_filterLine = _out38;
        dafny.DafnySequence<? extends dafny.CodePoint> _43_slider;
        dafny.DafnySequence<? extends dafny.CodePoint> _out39;
        _out39 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("sld"), Screen.__default.SliderEl(dafny.DafnySequence.asUnicodeString("Minimum bonus"), this.bonusMin, java.math.BigInteger.ZERO, java.math.BigInteger.valueOf(50L), __default.BonusSliderId()));
        _43_slider = _out39;
        dafny.DafnySequence<? extends dafny.CodePoint> _44_filter;
        dafny.DafnySequence<? extends dafny.CodePoint> _out40;
        _out40 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("card"), Screen.__default.CardEl(dafny.DafnySequence.asUnicodeString("Bonus filter"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _42_filterLine, _43_slider)));
        _44_filter = _out40;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _45_dealCards;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _out41;
        _out41 = (this).AddDealCards(_0_b);
        _45_dealCards = _out41;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _46_listingLines;
        if ((java.math.BigInteger.valueOf((_45_dealCards).length())).signum() == 0) {
          _46_listingLines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("No deals match this bonus filter."));
        } else {
          _46_listingLines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("Each listing can show badges, progress, and different actions."));
        }
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _47_listingLineIds;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _out42;
        _out42 = (_0_b).AddTexts(_46_listingLines, dafny.DafnySequence.asUnicodeString("body"));
        _47_listingLineIds = _out42;
        dafny.DafnySequence<? extends dafny.CodePoint> _48_listings;
        dafny.DafnySequence<? extends dafny.CodePoint> _out43;
        _out43 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("card"), Screen.__default.CardEl(dafny.DafnySequence.asUnicodeString("Deal listings"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(_47_listingLineIds, _45_dealCards)));
        _48_listings = _out43;
        _6_bodyIds = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _44_filter, _48_listings);
        if (!((this).HasOpenAccount())) {
          dafny.DafnySequence<? extends dafny.CodePoint> _49_eligLine;
          dafny.DafnySequence<? extends dafny.CodePoint> _out44;
          _out44 = (_0_b).AddText(dafny.DafnySequence.asUnicodeString("Open an account before you can apply for a deal."), dafny.DafnySequence.asUnicodeString("body"));
          _49_eligLine = _out44;
          dafny.DafnySequence<? extends dafny.CodePoint> _50_eligibility;
          dafny.DafnySequence<? extends dafny.CodePoint> _out45;
          _out45 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("card"), Screen.__default.CardEl(dafny.DafnySequence.asUnicodeString("Eligibility"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _49_eligLine)));
          _50_eligibility = _out45;
          _6_bodyIds = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(_6_bodyIds, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _50_eligibility));
        }
      } else if ((this.page).is_DealDetail()) {
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _51_dealLines;
        _51_dealLines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), (this).DealName(this.selectedDeal), dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("Bonus "), Format.__default.NatToString((this).DealBonus(this.selectedDeal))), (((this).Applied(this.selectedDeal)) ? (dafny.DafnySequence.asUnicodeString("You already applied.")) : (dafny.DafnySequence.asUnicodeString("Not applied yet."))));
        boolean _52_canApply;
        _52_canApply = (((this).HasOpenAccount()) && (!((this).Applied(this.selectedDeal)))) && (java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()));
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _53_lineIds;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _out46;
        _out46 = (_0_b).AddTexts(_51_dealLines, dafny.DafnySequence.asUnicodeString("body"));
        _53_lineIds = _out46;
        dafny.DafnySequence<? extends dafny.CodePoint> _54_apply;
        dafny.DafnySequence<? extends dafny.CodePoint> _out47;
        _out47 = (_0_b).AddButton((((this).Applied(this.selectedDeal)) ? (dafny.DafnySequence.asUnicodeString("Applied")) : (dafny.DafnySequence.asUnicodeString("Apply"))), _52_canApply, (__default.ApplyDealBase()).add(this.selectedDeal), dafny.DafnySequence.asUnicodeString("primary"));
        _54_apply = _out47;
        dafny.DafnySequence<? extends dafny.CodePoint> _55_back;
        dafny.DafnySequence<? extends dafny.CodePoint> _out48;
        _out48 = (_0_b).AddButton(dafny.DafnySequence.asUnicodeString("Back"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), __default.ShowDealsId(), dafny.DafnySequence.asUnicodeString("secondary"));
        _55_back = _out48;
        dafny.DafnySequence<? extends dafny.CodePoint> _56_section;
        dafny.DafnySequence<? extends dafny.CodePoint> _out49;
        _out49 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("card"), Screen.__default.CardEl(dafny.DafnySequence.asUnicodeString("Deal"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(_53_lineIds, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _54_apply, _55_back))));
        _56_section = _out49;
        _6_bodyIds = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _56_section);
        if ((java.util.Objects.equals(this.selectedDeal, __default.DealTravel())) || (java.util.Objects.equals(this.selectedDeal, __default.DealHighYield()))) {
          dafny.DafnySequence<? extends dafny.CodePoint> _57_clipLine;
          dafny.DafnySequence<? extends dafny.CodePoint> _out50;
          _out50 = (_0_b).AddText(dafny.DafnySequence.asUnicodeString("The core names the poster, overlay text, and play state. It does not name video pixels."), dafny.DafnySequence.asUnicodeString("muted"));
          _57_clipLine = _out50;
          dafny.DafnySequence<? extends dafny.CodePoint> _58_video;
          dafny.DafnySequence<? extends dafny.CodePoint> _out51;
          _out51 = (this).AddVideo(_0_b, dafny.DafnySequence.<dafny.CodePoint>concatenate((this).DealName(this.selectedDeal), dafny.DafnySequence.asUnicodeString(" poster")), ((this.videoPlaying) ? (dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("Playing  ·  "), (this).DealName(this.selectedDeal))) : (dafny.DafnySequence.asUnicodeString("Paused  ·  tap Play"))));
          _58_video = _out51;
          dafny.DafnySequence<? extends dafny.CodePoint> _59_clip;
          dafny.DafnySequence<? extends dafny.CodePoint> _out52;
          _out52 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("card"), Screen.__default.CardEl(dafny.DafnySequence.asUnicodeString("Product clip"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _57_clipLine, _58_video)));
          _59_clip = _out52;
          _6_bodyIds = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(_6_bodyIds, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _59_clip));
        }
        if (java.util.Objects.equals(this.selectedDeal, __default.DealTerm())) {
          dafny.DafnySequence<? extends dafny.CodePoint> _60_termLine;
          dafny.DafnySequence<? extends dafny.CodePoint> _out53;
          _out53 = (_0_b).AddText(dafny.DafnySequence.asUnicodeString("The slider value lives in the Dafny core."), dafny.DafnySequence.asUnicodeString("body"));
          _60_termLine = _out53;
          dafny.DafnySequence<? extends dafny.CodePoint> _61_termSlider;
          dafny.DafnySequence<? extends dafny.CodePoint> _out54;
          _out54 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("sld"), Screen.__default.SliderEl(dafny.DafnySequence.asUnicodeString("Term in months"), this.termMonths, java.math.BigInteger.valueOf(6L), java.math.BigInteger.valueOf(60L), __default.TermSliderId()));
          _61_termSlider = _out54;
          dafny.DafnySequence<? extends dafny.CodePoint> _62_term;
          dafny.DafnySequence<? extends dafny.CodePoint> _out55;
          _out55 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("card"), Screen.__default.CardEl(dafny.DafnySequence.asUnicodeString("Term"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _60_termLine, _61_termSlider)));
          _62_term = _out55;
          _6_bodyIds = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(_6_bodyIds, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _62_term));
        }
        if ((this).Applied(this.selectedDeal)) {
          dafny.DafnySequence<? extends dafny.CodePoint> _63_appliedLine;
          dafny.DafnySequence<? extends dafny.CodePoint> _out56;
          _out56 = (_0_b).AddText(dafny.DafnySequence.asUnicodeString("This deal stays marked applied until you leave the demo."), dafny.DafnySequence.asUnicodeString("body"));
          _63_appliedLine = _out56;
          dafny.DafnySequence<? extends dafny.CodePoint> _64_appliedSection;
          dafny.DafnySequence<? extends dafny.CodePoint> _out57;
          _out57 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("card"), Screen.__default.CardEl(dafny.DafnySequence.asUnicodeString("Application"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _63_appliedLine)));
          _64_appliedSection = _out57;
          _6_bodyIds = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(_6_bodyIds, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _64_appliedSection));
        }
      } else if ((this.page).is_Bounds()) {
        dafny.DafnySequence<? extends dafny.CodePoint> _65_canLine;
        dafny.DafnySequence<? extends dafny.CodePoint> _out58;
        _out58 = (_0_b).AddText(dafny.DafnySequence.asUnicodeString("Title, nav, crumbs, sections, cards, badges, progress, fields, sliders, buttons, overlays, and a video region."), dafny.DafnySequence.asUnicodeString("body"));
        _65_canLine = _out58;
        dafny.DafnySequence<? extends dafny.CodePoint> _66_decideLine;
        dafny.DafnySequence<? extends dafny.CodePoint> _out59;
        _out59 = (_0_b).AddText(dafny.DafnySequence.asUnicodeString("The core decides which of those appear."), dafny.DafnySequence.asUnicodeString("body"));
        _66_decideLine = _out59;
        dafny.DafnySequence<? extends dafny.CodePoint> _67_sample;
        dafny.DafnySequence<? extends dafny.CodePoint> _out60;
        _out60 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("sld"), Screen.__default.SliderEl(dafny.DafnySequence.asUnicodeString("Sample term"), this.termMonths, java.math.BigInteger.valueOf(6L), java.math.BigInteger.valueOf(60L), __default.TermSliderId()));
        _67_sample = _out60;
        dafny.DafnySequence<? extends dafny.CodePoint> _68_overlayBtn;
        dafny.DafnySequence<? extends dafny.CodePoint> _out61;
        _out61 = (_0_b).AddButton(dafny.DafnySequence.asUnicodeString("Show overlay"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), __default.OpenBoundsSheetId(), dafny.DafnySequence.asUnicodeString("primary"));
        _68_overlayBtn = _out61;
        dafny.DafnySequence<? extends dafny.CodePoint> _69_video;
        dafny.DafnySequence<? extends dafny.CodePoint> _out62;
        _out62 = (this).AddVideo(_0_b, dafny.DafnySequence.asUnicodeString("Bounds poster"), ((this.videoPlaying) ? (dafny.DafnySequence.asUnicodeString("Playing  ·  frames are not in the description")) : (dafny.DafnySequence.asUnicodeString("Paused  ·  poster and overlay text only"))));
        _69_video = _out62;
        dafny.DafnySequence<? extends dafny.CodePoint> _70_can;
        dafny.DafnySequence<? extends dafny.CodePoint> _out63;
        _out63 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("card"), Screen.__default.CardEl(dafny.DafnySequence.asUnicodeString("What the description can say"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _65_canLine, _66_decideLine, _67_sample, _68_overlayBtn, _69_video)));
        _70_can = _out63;
        dafny.DafnySequence<? extends dafny.CodePoint> _71_stop1;
        dafny.DafnySequence<? extends dafny.CodePoint> _out64;
        _out64 = (_0_b).AddText(dafny.DafnySequence.asUnicodeString("Continuous drag is sampled into a slider value. The gesture path is not described."), dafny.DafnySequence.asUnicodeString("body"));
        _71_stop1 = _out64;
        dafny.DafnySequence<? extends dafny.CodePoint> _72_stop2;
        dafny.DafnySequence<? extends dafny.CodePoint> _out65;
        _out65 = (_0_b).AddText(dafny.DafnySequence.asUnicodeString("Animation frames, custom drawing, and video frames are not named."), dafny.DafnySequence.asUnicodeString("body"));
        _72_stop2 = _out65;
        dafny.DafnySequence<? extends dafny.CodePoint> _73_stop3;
        dafny.DafnySequence<? extends dafny.CodePoint> _out66;
        _out66 = (_0_b).AddText(dafny.DafnySequence.asUnicodeString("Accessibility beyond the captions in this description is left to the renderer and the OS."), dafny.DafnySequence.asUnicodeString("body"));
        _73_stop3 = _out66;
        dafny.DafnySequence<? extends dafny.CodePoint> _74_stop;
        dafny.DafnySequence<? extends dafny.CodePoint> _out67;
        _out67 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("card"), Screen.__default.CardEl(dafny.DafnySequence.asUnicodeString("Where the description stops"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _71_stop1, _72_stop2, _73_stop3)));
        _74_stop = _out67;
        _6_bodyIds = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _70_can, _74_stop);
      } else {
        dafny.DafnySequence<? extends dafny.CodePoint> _75_alert;
        dafny.DafnySequence<? extends dafny.CodePoint> _out68;
        _out68 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("alert"), Screen.__default.AlertEl(dafny.DafnySequence.asUnicodeString("New layout, same client"), dafny.DafnySequence.asUnicodeString("This Help page is json-render JSON from Dafny. The Compose client did not change."), dafny.DafnySequence.asUnicodeString("info")));
        _75_alert = _out68;
        dafny.DafnySequence<? extends dafny.CodePoint> _76_intro;
        dafny.DafnySequence<? extends dafny.CodePoint> _out69;
        _out69 = (_0_b).AddText(dafny.DafnySequence.asUnicodeString("A two-column grid of topic cards is a new arrangement of catalog components."), dafny.DafnySequence.asUnicodeString("body"));
        _76_intro = _out69;
        dafny.DafnySequence<? extends dafny.CodePoint> _77_sep;
        dafny.DafnySequence<? extends dafny.CodePoint> _out70;
        _out70 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("sep"), Screen.__default.SeparatorEl());
        _77_sep = _out70;
        dafny.DafnySequence<? extends dafny.CodePoint> _78_accountsTitle;
        dafny.DafnySequence<? extends dafny.CodePoint> _out71;
        _out71 = (_0_b).AddText(dafny.DafnySequence.asUnicodeString("Open accounts, deposit, withdraw, hold, and transfer."), dafny.DafnySequence.asUnicodeString("body"));
        _78_accountsTitle = _out71;
        dafny.DafnySequence<? extends dafny.CodePoint> _79_accountsCard;
        dafny.DafnySequence<? extends dafny.CodePoint> _out72;
        _out72 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("card"), Screen.__default.CardEl(dafny.DafnySequence.asUnicodeString("Accounts"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _78_accountsTitle)));
        _79_accountsCard = _out72;
        dafny.DafnySequence<? extends dafny.CodePoint> _80_dealsTitle;
        dafny.DafnySequence<? extends dafny.CodePoint> _out73;
        _out73 = (_0_b).AddText(dafny.DafnySequence.asUnicodeString("Mixed listings, a bonus slider, video, and an apply sheet."), dafny.DafnySequence.asUnicodeString("body"));
        _80_dealsTitle = _out73;
        dafny.DafnySequence<? extends dafny.CodePoint> _81_dealsCard;
        dafny.DafnySequence<? extends dafny.CodePoint> _out74;
        _out74 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("card"), Screen.__default.CardEl(dafny.DafnySequence.asUnicodeString("Deals"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _80_dealsTitle)));
        _81_dealsCard = _out74;
        dafny.DafnySequence<? extends dafny.CodePoint> _82_proofsTitle;
        dafny.DafnySequence<? extends dafny.CodePoint> _out75;
        _out75 = (_0_b).AddText(dafny.DafnySequence.asUnicodeString("Dafny emits the JSON. The client only draws it and sends events back."), dafny.DafnySequence.asUnicodeString("body"));
        _82_proofsTitle = _out75;
        dafny.DafnySequence<? extends dafny.CodePoint> _83_proofsCard;
        dafny.DafnySequence<? extends dafny.CodePoint> _out76;
        _out76 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("card"), Screen.__default.CardEl(dafny.DafnySequence.asUnicodeString("Proofs"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _82_proofsTitle)));
        _83_proofsCard = _out76;
        dafny.DafnySequence<? extends dafny.CodePoint> _84_grid;
        dafny.DafnySequence<? extends dafny.CodePoint> _out77;
        _out77 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("grid"), Screen.__default.GridEl(java.math.BigInteger.valueOf(2L), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _79_accountsCard, _81_dealsCard, _83_proofsCard)));
        _84_grid = _out77;
        dafny.DafnySequence<? extends dafny.CodePoint> _85_back;
        dafny.DafnySequence<? extends dafny.CodePoint> _out78;
        _out78 = (_0_b).AddButton(dafny.DafnySequence.asUnicodeString("Back"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), __default.ShowHomeId(), dafny.DafnySequence.asUnicodeString("secondary"));
        _85_back = _out78;
        _6_bodyIds = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _75_alert, _76_intro, _77_sep, _84_grid, _85_back);
      }
      dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _86_children;
      _86_children = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _1_title, _2_nav, _4_crumbId), _5_headerIds), _6_bodyIds);
      if ((this.sheet).is_ApplySheet()) {
        dafny.DafnySequence<? extends dafny.CodePoint> _87_line1;
        dafny.DafnySequence<? extends dafny.CodePoint> _out79;
        _out79 = (_0_b).AddText(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("Apply for "), (this).DealName(this.selectedDeal)), dafny.DafnySequence.asUnicodeString("?")), dafny.DafnySequence.asUnicodeString("body"));
        _87_line1 = _out79;
        dafny.DafnySequence<? extends dafny.CodePoint> _88_line2;
        dafny.DafnySequence<? extends dafny.CodePoint> _out80;
        _out80 = (_0_b).AddText(dafny.DafnySequence.asUnicodeString("This sheet sits on top of the deal. The core owns whether it is open."), dafny.DafnySequence.asUnicodeString("body"));
        _88_line2 = _out80;
        dafny.DafnySequence<? extends dafny.CodePoint> _89_confirm;
        dafny.DafnySequence<? extends dafny.CodePoint> _out81;
        _out81 = (_0_b).AddButton(dafny.DafnySequence.asUnicodeString("Confirm"), true, __default.ConfirmApplyId(), dafny.DafnySequence.asUnicodeString("primary"));
        _89_confirm = _out81;
        dafny.DafnySequence<? extends dafny.CodePoint> _90_cancel;
        dafny.DafnySequence<? extends dafny.CodePoint> _out82;
        _out82 = (_0_b).AddButton(dafny.DafnySequence.asUnicodeString("Cancel"), true, __default.CancelSheetId(), dafny.DafnySequence.asUnicodeString("secondary"));
        _90_cancel = _out82;
        dafny.DafnySequence<? extends dafny.CodePoint> _91_drawer;
        dafny.DafnySequence<? extends dafny.CodePoint> _out83;
        _out83 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("drawer"), Screen.__default.DrawerEl(dafny.DafnySequence.asUnicodeString("Confirm application"), dafny.DafnySequence.asUnicodeString("Confirm this deal application."), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _87_line1, _88_line2, _89_confirm, _90_cancel)));
        _91_drawer = _out83;
        _86_children = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(_86_children, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _91_drawer));
      } else if ((this.sheet).is_BoundsSheet()) {
        dafny.DafnySequence<? extends dafny.CodePoint> _92_line1;
        dafny.DafnySequence<? extends dafny.CodePoint> _out84;
        _out84 = (_0_b).AddText(dafny.DafnySequence.asUnicodeString("This sheet is part of the screen description."), dafny.DafnySequence.asUnicodeString("body"));
        _92_line1 = _out84;
        dafny.DafnySequence<? extends dafny.CodePoint> _93_line2;
        dafny.DafnySequence<? extends dafny.CodePoint> _out85;
        _out85 = (_0_b).AddText(dafny.DafnySequence.asUnicodeString("A swipe to dismiss it would be a renderer gesture, not a described control."), dafny.DafnySequence.asUnicodeString("body"));
        _93_line2 = _out85;
        dafny.DafnySequence<? extends dafny.CodePoint> _94_close;
        dafny.DafnySequence<? extends dafny.CodePoint> _out86;
        _out86 = (_0_b).AddButton(dafny.DafnySequence.asUnicodeString("Close"), true, __default.CancelSheetId(), dafny.DafnySequence.asUnicodeString("secondary"));
        _94_close = _out86;
        dafny.DafnySequence<? extends dafny.CodePoint> _95_drawer;
        dafny.DafnySequence<? extends dafny.CodePoint> _out87;
        _out87 = (_0_b).AddFresh(dafny.DafnySequence.asUnicodeString("drawer"), Screen.__default.DrawerEl(dafny.DafnySequence.asUnicodeString("Overlay sample"), dafny.DafnySequence.asUnicodeString("Sample overlay from the core."), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _92_line1, _93_line2, _94_close)));
        _95_drawer = _out87;
        _86_children = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(_86_children, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _95_drawer));
      }
      dafny.DafnySequence<? extends dafny.CodePoint> _96_pageId;
      _96_pageId = dafny.DafnySequence.asUnicodeString("page");
      (_0_b).Add(_96_pageId, Screen.__default.StackEl(_86_children));
      spec = Screen.Spec.create(_96_pageId, _0_b.elements);
    }
    return spec;
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> GetScreenJson()
  {
    dafny.DafnySequence<? extends dafny.CodePoint> json = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
    if(true) {
      Screen.Spec _0_spec;
      Screen.Spec _out0;
      _out0 = (this).GetScreen();
      _0_spec = _out0;
      json = Screen.__default.SerializeSpec(_0_spec);
    }
    return json;
  }
  public java.math.BigInteger FindButton(dafny.DafnySequence<? extends Screen.ScreenButton> buttons, java.math.BigInteger tapId)
  {
    java.math.BigInteger index = java.math.BigInteger.ZERO;
    if(true) {
      index = java.math.BigInteger.valueOf(-1L);
      java.math.BigInteger _0_i = java.math.BigInteger.ZERO;
      _0_i = java.math.BigInteger.ZERO;
      while ((_0_i).compareTo(java.math.BigInteger.valueOf((buttons).length())) < 0) {
        if (((java.util.Objects.equals((((Screen.ScreenButton)(java.lang.Object)((buttons).select(dafny.Helpers.toInt((_0_i)))))).dtor_tapId(), tapId)) && ((((Screen.ScreenButton)(java.lang.Object)((buttons).select(dafny.Helpers.toInt((_0_i)))))).dtor_enabled())) && ((index).signum() == -1)) {
          index = _0_i;
        }
        _0_i = (_0_i).add(java.math.BigInteger.ONE);
      }
    }
    return index;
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
  public void SetSlider(java.math.BigInteger sliderId, java.math.BigInteger value)
  {
    if (java.util.Objects.equals(sliderId, __default.BonusSliderId())) {
      (this).bonusMin = (this).Clamp(value, java.math.BigInteger.ZERO, java.math.BigInteger.valueOf(50L));
    } else if (java.util.Objects.equals(sliderId, __default.TermSliderId())) {
      (this).termMonths = (this).Clamp(value, java.math.BigInteger.valueOf(6L), java.math.BigInteger.valueOf(60L));
    }
  }
  public void Tap(java.math.BigInteger tapId)
  {
    Screen.Spec _0_spec;
    Screen.Spec _out0;
    _out0 = (this).GetScreen();
    _0_spec = _out0;
    dafny.DafnySequence<? extends Screen.ScreenButton> _1_buttons;
    _1_buttons = Screen.__default.SpecButtons(_0_spec);
    java.math.BigInteger _2_index = java.math.BigInteger.ZERO;
    java.math.BigInteger _out1 = java.math.BigInteger.ZERO;
    _out1 = (this).FindButton(_1_buttons, tapId);
    _2_index = _out1;
    if ((_2_index).signum() == -1) {
      return;
    }
    if (java.util.Objects.equals(tapId, __default.ShowNewAccountId())) {
      (this).page = Page.create_NewAccount();
    } else if (java.util.Objects.equals(tapId, __default.ShowJournalId())) {
      (this).page = Page.create_Journal();
      (this).videoPlaying = false;
    } else if (java.util.Objects.equals(tapId, __default.ShowHomeId())) {
      (this).page = Page.create_Home();
      (this).videoPlaying = false;
    } else if (java.util.Objects.equals(tapId, __default.ShowDealsId())) {
      (this).page = Page.create_Deals();
      (this).videoPlaying = false;
    } else if (java.util.Objects.equals(tapId, __default.ShowBoundsId())) {
      (this).page = Page.create_Bounds();
    } else if (java.util.Objects.equals(tapId, __default.ShowHelpId())) {
      (this).page = Page.create_Help();
      (this).videoPlaying = false;
    } else if (java.util.Objects.equals(tapId, __default.UndoId())) {
      Bank.Outcome _3_outcome;
      Bank.Outcome _out2;
      _out2 = (this.bank).Undo();
      _3_outcome = _out2;
      (this).message = (this).OutcomeMessage(_3_outcome);
    } else if (java.util.Objects.equals(tapId, __default.NextDayId())) {
      Bank.Outcome _4_outcome;
      Bank.Outcome _out3;
      _out3 = (this.bank).NextDay();
      _4_outcome = _out3;
      (this).message = (this).OutcomeMessage(_4_outcome);
    } else if (java.util.Objects.equals(tapId, __default.SubmitOpenAccountId())) {
      boolean _5_limitOk;
      java.math.BigInteger _6_limit = java.math.BigInteger.ZERO;
      boolean _out4;
      java.math.BigInteger _out5 = java.math.BigInteger.ZERO;
      dafny.Tuple2<Boolean, java.math.BigInteger> _outcollector0 = Parse.__default.ParsePositive(this.limitText);
      _out4 = (boolean) (Object) _outcollector0.dtor__0();
      _out5 = (java.math.BigInteger) (Object) _outcollector0.dtor__1();
      _5_limitOk = _out4;
      _6_limit = _out5;
      if ((java.math.BigInteger.valueOf((this.nameText).length())).signum() == 0) {
        (this).message = (this).OutcomeMessage(Bank.Outcome.create_EmptyName());
      } else if (!(_5_limitOk)) {
        (this).message = (this).OutcomeMessage(Bank.Outcome.create_BadAmount());
      } else {
        Bank.Outcome _7_outcome;
        java.math.BigInteger _8_id = java.math.BigInteger.ZERO;
        Bank.Outcome _out6;
        java.math.BigInteger _out7 = java.math.BigInteger.ZERO;
        dafny.Tuple2<Bank.Outcome, java.math.BigInteger> _outcollector1 = (this.bank).OpenAccount(this.nameText, _6_limit);
        _out6 = (Bank.Outcome) (Object) _outcollector1.dtor__0();
        _out7 = (java.math.BigInteger) (Object) _outcollector1.dtor__1();
        _7_outcome = _out6;
        _8_id = _out7;
        (this).message = (this).OutcomeMessage(_7_outcome);
        if ((_7_outcome).is_Success()) {
          (this).selected = _8_id;
          (this).page = Page.create_Detail();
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
      boolean _9_amountOk;
      java.math.BigInteger _10_amount = java.math.BigInteger.ZERO;
      boolean _out8;
      java.math.BigInteger _out9 = java.math.BigInteger.ZERO;
      dafny.Tuple2<Boolean, java.math.BigInteger> _outcollector2 = Parse.__default.ParsePositive(this.amountText);
      _out8 = (boolean) (Object) _outcollector2.dtor__0();
      _out9 = (java.math.BigInteger) (Object) _outcollector2.dtor__1();
      _9_amountOk = _out8;
      _10_amount = _out9;
      boolean _11_targetOk;
      java.math.BigInteger _12_target = java.math.BigInteger.ZERO;
      boolean _out10;
      java.math.BigInteger _out11 = java.math.BigInteger.ZERO;
      dafny.Tuple2<Boolean, java.math.BigInteger> _outcollector3 = Parse.__default.ParsePositive(this.targetText);
      _out10 = (boolean) (Object) _outcollector3.dtor__0();
      _out11 = (java.math.BigInteger) (Object) _outcollector3.dtor__1();
      _11_targetOk = _out10;
      _12_target = _out11;
      if ((!(_9_amountOk)) || (!(_11_targetOk))) {
        (this).message = (this).OutcomeMessage(Bank.Outcome.create_BadAmount());
      } else {
        Bank.Outcome _13_outcome;
        Bank.Outcome _out12;
        _out12 = (this.bank).Transfer(this.selected, _12_target, _10_amount);
        _13_outcome = _out12;
        (this).message = (this).OutcomeMessage(_13_outcome);
      }
    } else if (java.util.Objects.equals(tapId, __default.CaptureHoldId())) {
      boolean _14_ok;
      java.math.BigInteger _15_holdId = java.math.BigInteger.ZERO;
      boolean _out13;
      java.math.BigInteger _out14 = java.math.BigInteger.ZERO;
      dafny.Tuple2<Boolean, java.math.BigInteger> _outcollector4 = Parse.__default.ParsePositive(this.holdText);
      _out13 = (boolean) (Object) _outcollector4.dtor__0();
      _out14 = (java.math.BigInteger) (Object) _outcollector4.dtor__1();
      _14_ok = _out13;
      _15_holdId = _out14;
      if (!(_14_ok)) {
        (this).message = dafny.DafnySequence.asUnicodeString("Enter a hold id.");
      } else {
        Bank.Outcome _16_outcome;
        Bank.Outcome _out15;
        _out15 = (this.bank).CaptureHold(this.selected, _15_holdId);
        _16_outcome = _out15;
        (this).message = (this).OutcomeMessage(_16_outcome);
      }
    } else if (java.util.Objects.equals(tapId, __default.ReleaseHoldId())) {
      boolean _17_ok;
      java.math.BigInteger _18_holdId = java.math.BigInteger.ZERO;
      boolean _out16;
      java.math.BigInteger _out17 = java.math.BigInteger.ZERO;
      dafny.Tuple2<Boolean, java.math.BigInteger> _outcollector5 = Parse.__default.ParsePositive(this.holdText);
      _out16 = (boolean) (Object) _outcollector5.dtor__0();
      _out17 = (java.math.BigInteger) (Object) _outcollector5.dtor__1();
      _17_ok = _out16;
      _18_holdId = _out17;
      if (!(_17_ok)) {
        (this).message = dafny.DafnySequence.asUnicodeString("Enter a hold id.");
      } else {
        Bank.Outcome _19_outcome;
        Bank.Outcome _out18;
        _out18 = (this.bank).ReleaseHold(this.selected, _18_holdId);
        _19_outcome = _out18;
        (this).message = (this).OutcomeMessage(_19_outcome);
      }
    } else if (java.util.Objects.equals(tapId, __default.CloseAccountId())) {
      Bank.Outcome _20_outcome;
      Bank.Outcome _out19;
      _out19 = (this.bank).CloseAccount(this.selected);
      _20_outcome = _out19;
      (this).message = (this).OutcomeMessage(_20_outcome);
      if ((_20_outcome).is_Success()) {
        (this).page = Page.create_Home();
      }
    } else if (java.util.Objects.equals(tapId, __default.PlayVideoId())) {
      (this).videoPlaying = true;
    } else if (java.util.Objects.equals(tapId, __default.PauseVideoId())) {
      (this).videoPlaying = false;
    } else if (java.util.Objects.equals(tapId, __default.OpenBoundsSheetId())) {
      (this).sheet = Sheet.create_BoundsSheet();
    } else if (java.util.Objects.equals(tapId, __default.CancelSheetId())) {
      (this).sheet = Sheet.create_NoSheet();
    } else if (java.util.Objects.equals(tapId, __default.ConfirmApplyId())) {
      if ((((this.selectedDeal).signum() == 1) && (!((this).Applied(this.selectedDeal)))) && ((this).HasOpenAccount())) {
        (this).applied = dafny.DafnySequence.<java.math.BigInteger>concatenate(this.applied, dafny.DafnySequence.<java.math.BigInteger> of(dafny.TypeDescriptor.BIG_INTEGER, this.selectedDeal));
        (this).message = dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("Applied for "), (this).DealName(this.selectedDeal)), dafny.DafnySequence.asUnicodeString("."));
      }
      (this).sheet = Sheet.create_NoSheet();
    } else if ((tapId).compareTo((__default.WatchDealBase()).add(java.math.BigInteger.ONE)) >= 0) {
      java.math.BigInteger _21_watchId = java.math.BigInteger.ZERO;
      _21_watchId = (tapId).subtract(__default.WatchDealBase());
      if ((this).DealVisible(_21_watchId)) {
        (this).selectedDeal = _21_watchId;
        (this).page = Page.create_DealDetail();
        (this).videoPlaying = true;
      }
    } else if ((tapId).compareTo((__default.ApplyDealBase()).add(java.math.BigInteger.ONE)) >= 0) {
      java.math.BigInteger _22_applyId = java.math.BigInteger.ZERO;
      _22_applyId = (tapId).subtract(__default.ApplyDealBase());
      if ((((this).DealVisible(_22_applyId)) && ((this).HasOpenAccount())) && (!((this).Applied(_22_applyId)))) {
        (this).selectedDeal = _22_applyId;
        (this).sheet = Sheet.create_ApplySheet();
      }
    } else if ((tapId).compareTo((__default.SelectDealBase()).add(java.math.BigInteger.ONE)) >= 0) {
      java.math.BigInteger _23_dealId = java.math.BigInteger.ZERO;
      _23_dealId = (tapId).subtract(__default.SelectDealBase());
      if ((this).DealVisible(_23_dealId)) {
        (this).selectedDeal = _23_dealId;
        (this).page = Page.create_DealDetail();
        (this).videoPlaying = false;
      }
    } else if ((tapId).compareTo(__default.SelectAccountBase()) > 0) {
      java.math.BigInteger _24_id = java.math.BigInteger.ZERO;
      _24_id = (tapId).subtract(__default.SelectAccountBase());
      if ((Bank.__default.FindAccount((this.bank.model).dtor_accounts(), _24_id)).signum() != -1) {
        (this).selected = _24_id;
        (this).page = Page.create_Detail();
      }
    }
  }
  public void ApplyAmountDeposit()
  {
    boolean _0_accountOpen;
    _0_accountOpen = (this).AccountOpen();
    dafny.DafnySequence<? extends Bank.Account> _1_previous;
    _1_previous = (this.bank.model).dtor_accounts();
    dafny.DafnySequence<? extends dafny.CodePoint> _2_text;
    _2_text = this.amountText;
    boolean _3_ok;
    java.math.BigInteger _4_amount = java.math.BigInteger.ZERO;
    boolean _out0;
    java.math.BigInteger _out1 = java.math.BigInteger.ZERO;
    dafny.Tuple2<Boolean, java.math.BigInteger> _outcollector0 = Parse.__default.ParsePositive(this.amountText);
    _out0 = (boolean) (Object) _outcollector0.dtor__0();
    _out1 = (java.math.BigInteger) (Object) _outcollector0.dtor__1();
    _3_ok = _out0;
    _4_amount = _out1;
    if (!(_3_ok)) {
      (this).message = (this).OutcomeMessage(Bank.Outcome.create_BadAmount());
    } else {
      if (_0_accountOpen) {
        java.math.BigInteger _5_index = java.math.BigInteger.ZERO;
        _5_index = Bank.__default.FindAccount((this.bank.model).dtor_accounts(), this.selected);
      }
      Bank.Outcome _6_outcome;
      Bank.Outcome _out2;
      _out2 = (this.bank).Deposit(this.selected, _4_amount);
      _6_outcome = _out2;
      (this).message = (this).OutcomeMessage(_6_outcome);
    }
  }
  public void ApplyAmountWithdraw()
  {
    boolean _0_accountOpen;
    _0_accountOpen = (this).AccountOpen();
    Bank.Model _1_previous;
    _1_previous = this.bank.model;
    java.math.BigInteger _2_accountId = java.math.BigInteger.ZERO;
    _2_accountId = this.selected;
    dafny.DafnySequence<? extends dafny.CodePoint> _3_text;
    _3_text = this.amountText;
    boolean _4_ok;
    java.math.BigInteger _5_amount = java.math.BigInteger.ZERO;
    boolean _out0;
    java.math.BigInteger _out1 = java.math.BigInteger.ZERO;
    dafny.Tuple2<Boolean, java.math.BigInteger> _outcollector0 = Parse.__default.ParsePositive(this.amountText);
    _out0 = (boolean) (Object) _outcollector0.dtor__0();
    _out1 = (java.math.BigInteger) (Object) _outcollector0.dtor__1();
    _4_ok = _out0;
    _5_amount = _out1;
    if (!(_4_ok)) {
      (this).message = (this).OutcomeMessage(Bank.Outcome.create_BadAmount());
    } else {
      if (_0_accountOpen) {
        java.math.BigInteger _6_index = java.math.BigInteger.ZERO;
        _6_index = Bank.__default.FindAccount((_1_previous).dtor_accounts(), _2_accountId);
      }
      Bank.Outcome _7_outcome;
      Bank.Outcome _out2;
      _out2 = (this.bank).Withdraw(this.selected, _5_amount);
      _7_outcome = _out2;
      (this).message = (this).OutcomeMessage(_7_outcome);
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
