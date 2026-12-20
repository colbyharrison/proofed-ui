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
  public dafny.DafnySequence<? extends Screen.NavItem> NavItems()
  {
    dafny.DafnySequence<? extends Screen.NavItem> nav = dafny.DafnySequence.<Screen.NavItem> empty(Screen.NavItem._typeDescriptor());
    if(true) {
      boolean _0_locked;
      _0_locked = !java.util.Objects.equals(this.sheet, Sheet.create_NoSheet());
      nav = dafny.DafnySequence.<Screen.NavItem> of(Screen.NavItem._typeDescriptor(), Screen.NavItem.create(dafny.DafnySequence.asUnicodeString("Accounts"), (((this.page).is_Home()) || ((this.page).is_NewAccount())) || ((this.page).is_Detail()), !(_0_locked), __default.ShowHomeId()), Screen.NavItem.create(dafny.DafnySequence.asUnicodeString("Deals"), ((this.page).is_Deals()) || ((this.page).is_DealDetail()), !(_0_locked), __default.ShowDealsId()), Screen.NavItem.create(dafny.DafnySequence.asUnicodeString("Activity"), (this.page).is_Journal(), !(_0_locked), __default.ShowJournalId()), Screen.NavItem.create(dafny.DafnySequence.asUnicodeString("Bounds"), (this.page).is_Bounds(), !(_0_locked), __default.ShowBoundsId()));
    }
    return nav;
  }
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> Crumbs()
  {
    dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> crumbs = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR));
    if(true) {
      if ((this.page).is_Home()) {
        crumbs = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("Accounts"));
      } else if ((this.page).is_NewAccount()) {
        crumbs = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("Accounts"), dafny.DafnySequence.asUnicodeString("New account"));
      } else if ((this.page).is_Detail()) {
        crumbs = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("Accounts"), dafny.DafnySequence.asUnicodeString("Account"));
      } else if ((this.page).is_Journal()) {
        crumbs = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("Activity"));
      } else if ((this.page).is_Deals()) {
        crumbs = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("Deals"));
      } else if ((this.page).is_DealDetail()) {
        crumbs = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("Deals"), (this).DealName(this.selectedDeal));
      } else {
        crumbs = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("Bounds"));
      }
    }
    return crumbs;
  }
  public dafny.DafnySequence<? extends Screen.Card> AccountCards()
  {
    dafny.DafnySequence<? extends Screen.Card> cards = dafny.DafnySequence.<Screen.Card> empty(Screen.Card._typeDescriptor());
    if(true) {
      dafny.DafnySequence<? extends Bank.Account> _0_accounts;
      _0_accounts = (this.bank.model).dtor_accounts();
      cards = dafny.DafnySequence.<Screen.Card> empty(Screen.Card._typeDescriptor());
      java.math.BigInteger _1_i = java.math.BigInteger.ZERO;
      _1_i = java.math.BigInteger.ZERO;
      while ((_1_i).compareTo(java.math.BigInteger.valueOf((_0_accounts).length())) < 0) {
        Bank.Account _2_account;
        _2_account = ((Bank.Account)(java.lang.Object)((_0_accounts).select(dafny.Helpers.toInt((_1_i)))));
        java.math.BigInteger _3_tap = java.math.BigInteger.ZERO;
        _3_tap = (__default.SelectAccountBase()).add((_2_account).dtor_id());
        if (((_2_account).dtor_status()).is_Open()) {
          java.math.BigInteger _4_used = java.math.BigInteger.ZERO;
          _4_used = (_2_account).dtor_withdrawnToday();
          java.math.BigInteger _5_cap = java.math.BigInteger.ZERO;
          _5_cap = (_2_account).dtor_dailyLimit();
          cards = dafny.DafnySequence.<Screen.Card>concatenate(cards, dafny.DafnySequence.<Screen.Card> of(Screen.Card._typeDescriptor(), Screen.Card.create(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate((_2_account).dtor_name(), dafny.DafnySequence.asUnicodeString("  #")), Format.__default.NatToString((_2_account).dtor_id())), dafny.DafnySequence.<Screen.ScreenBadge> of(Screen.ScreenBadge._typeDescriptor(), Screen.ScreenBadge.create(dafny.DafnySequence.asUnicodeString("Open"), Screen.Tone.create_Positive())), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("Balance "), Format.__default.NatToString((_2_account).dtor_balance())), dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("Available "), Format.__default.NatToString(Bank.__default.Available(_2_account)))), dafny.DafnySequence.<Screen.ScreenProgress> of(Screen.ScreenProgress._typeDescriptor(), Screen.ScreenProgress.create(dafny.DafnySequence.asUnicodeString("Daily limit used"), _4_used, _5_cap)), dafny.DafnySequence.<Screen.ScreenButton> of(Screen.ScreenButton._typeDescriptor(), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Open account"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), _3_tap)))));
        } else {
          cards = dafny.DafnySequence.<Screen.Card>concatenate(cards, dafny.DafnySequence.<Screen.Card> of(Screen.Card._typeDescriptor(), Screen.Card.create(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate((_2_account).dtor_name(), dafny.DafnySequence.asUnicodeString("  #")), Format.__default.NatToString((_2_account).dtor_id())), dafny.DafnySequence.<Screen.ScreenBadge> of(Screen.ScreenBadge._typeDescriptor(), Screen.ScreenBadge.create(dafny.DafnySequence.asUnicodeString("Closed"), Screen.Tone.create_Neutral())), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("Closed")), dafny.DafnySequence.<Screen.ScreenProgress> empty(Screen.ScreenProgress._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenButton> of(Screen.ScreenButton._typeDescriptor(), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("View account"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), _3_tap)))));
        }
        _1_i = (_1_i).add(java.math.BigInteger.ONE);
      }
    }
    return cards;
  }
  public dafny.DafnySequence<? extends Screen.Card> DealCards()
  {
    dafny.DafnySequence<? extends Screen.Card> cards = dafny.DafnySequence.<Screen.Card> empty(Screen.Card._typeDescriptor());
    if(true) {
      cards = dafny.DafnySequence.<Screen.Card> empty(Screen.Card._typeDescriptor());
      dafny.DafnySequence<? extends java.math.BigInteger> _0_ids;
      _0_ids = dafny.DafnySequence.<java.math.BigInteger> of(dafny.TypeDescriptor.BIG_INTEGER, __default.DealHighYield(), __default.DealTravel(), __default.DealTerm(), __default.DealWelcome(), __default.DealLoyalty());
      java.math.BigInteger _1_i = java.math.BigInteger.ZERO;
      _1_i = java.math.BigInteger.ZERO;
      while ((_1_i).compareTo(java.math.BigInteger.valueOf((_0_ids).length())) < 0) {
        java.math.BigInteger _2_id = java.math.BigInteger.ZERO;
        _2_id = ((java.math.BigInteger)(java.lang.Object)((_0_ids).select(dafny.Helpers.toInt((_1_i)))));
        if ((this).DealVisible(_2_id)) {
          Screen.Card _3_card;
          Screen.Card _out0;
          _out0 = (this).DealCard(_2_id);
          _3_card = _out0;
          cards = dafny.DafnySequence.<Screen.Card>concatenate(cards, dafny.DafnySequence.<Screen.Card> of(Screen.Card._typeDescriptor(), _3_card));
        }
        _1_i = (_1_i).add(java.math.BigInteger.ONE);
      }
    }
    return cards;
  }
  public Screen.Card DealCard(java.math.BigInteger id)
  {
    Screen.Card card = Screen.Card.Default();
    if(true) {
      java.math.BigInteger _0_openTap = java.math.BigInteger.ZERO;
      _0_openTap = (__default.SelectDealBase()).add(id);
      java.math.BigInteger _1_applyTap = java.math.BigInteger.ZERO;
      _1_applyTap = (__default.ApplyDealBase()).add(id);
      java.math.BigInteger _2_watchTap = java.math.BigInteger.ZERO;
      _2_watchTap = (__default.WatchDealBase()).add(id);
      boolean _3_canApply;
      _3_canApply = (((this).HasOpenAccount()) && (!((this).Applied(id)))) && (java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()));
      dafny.DafnySequence<? extends Screen.ScreenBadge> _4_badges;
      _4_badges = dafny.DafnySequence.<Screen.ScreenBadge> of(Screen.ScreenBadge._typeDescriptor(), Screen.ScreenBadge.create(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("Bonus "), Format.__default.NatToString((this).DealBonus(id))), Screen.Tone.create_Warning()));
      if ((this).Applied(id)) {
        _4_badges = dafny.DafnySequence.<Screen.ScreenBadge>concatenate(_4_badges, dafny.DafnySequence.<Screen.ScreenBadge> of(Screen.ScreenBadge._typeDescriptor(), Screen.ScreenBadge.create(dafny.DafnySequence.asUnicodeString("Applied"), Screen.Tone.create_Positive())));
      }
      if (java.util.Objects.equals(id, __default.DealHighYield())) {
        java.math.BigInteger _5_total = java.math.BigInteger.ZERO;
        _5_total = Bank.__default.TotalBalance((this.bank.model).dtor_accounts());
        java.math.BigInteger _6_shown = java.math.BigInteger.ZERO;
        if ((_5_total).compareTo(java.math.BigInteger.valueOf(100L)) > 0) {
          _6_shown = java.math.BigInteger.valueOf(100L);
        } else {
          _6_shown = _5_total;
        }
        card = Screen.Card.create((this).DealName(id), dafny.DafnySequence.<Screen.ScreenBadge>concatenate(_4_badges, dafny.DafnySequence.<Screen.ScreenBadge> of(Screen.ScreenBadge._typeDescriptor(), Screen.ScreenBadge.create(dafny.DafnySequence.asUnicodeString("New"), Screen.Tone.create_Positive()))), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("Unlocks after the bank total reaches 100.")), dafny.DafnySequence.<Screen.ScreenProgress> of(Screen.ScreenProgress._typeDescriptor(), Screen.ScreenProgress.create(dafny.DafnySequence.asUnicodeString("Toward unlock"), _6_shown, java.math.BigInteger.valueOf(100L))), dafny.DafnySequence.<Screen.ScreenButton> of(Screen.ScreenButton._typeDescriptor(), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Open deal"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), _0_openTap), Screen.ScreenButton.create((((this).Applied(id)) ? (dafny.DafnySequence.asUnicodeString("Applied")) : (dafny.DafnySequence.asUnicodeString("Apply"))), _3_canApply, _1_applyTap)));
      } else if (java.util.Objects.equals(id, __default.DealTravel())) {
        card = Screen.Card.create((this).DealName(id), dafny.DafnySequence.<Screen.ScreenBadge>concatenate(_4_badges, dafny.DafnySequence.<Screen.ScreenBadge> of(Screen.ScreenBadge._typeDescriptor(), Screen.ScreenBadge.create(dafny.DafnySequence.asUnicodeString("Limited"), Screen.Tone.create_Danger()))), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("Watch the product clip, then apply.")), dafny.DafnySequence.<Screen.ScreenProgress> empty(Screen.ScreenProgress._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenButton> of(Screen.ScreenButton._typeDescriptor(), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Watch"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), _2_watchTap), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Open deal"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), _0_openTap), Screen.ScreenButton.create((((this).Applied(id)) ? (dafny.DafnySequence.asUnicodeString("Applied")) : (dafny.DafnySequence.asUnicodeString("Apply"))), _3_canApply, _1_applyTap)));
      } else if (java.util.Objects.equals(id, __default.DealTerm())) {
        card = Screen.Card.create((this).DealName(id), _4_badges, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("Current term "), Format.__default.NatToString(this.termMonths)), dafny.DafnySequence.asUnicodeString(" months."))), dafny.DafnySequence.<Screen.ScreenProgress> empty(Screen.ScreenProgress._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenButton> of(Screen.ScreenButton._typeDescriptor(), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Open deal"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), _0_openTap), Screen.ScreenButton.create((((this).Applied(id)) ? (dafny.DafnySequence.asUnicodeString("Applied")) : (dafny.DafnySequence.asUnicodeString("Apply"))), _3_canApply, _1_applyTap)));
      } else if (java.util.Objects.equals(id, __default.DealWelcome())) {
        card = Screen.Card.create((this).DealName(id), dafny.DafnySequence.<Screen.ScreenBadge>concatenate(_4_badges, dafny.DafnySequence.<Screen.ScreenBadge> of(Screen.ScreenBadge._typeDescriptor(), Screen.ScreenBadge.create(dafny.DafnySequence.asUnicodeString("First account"), Screen.Tone.create_Neutral()))), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("Listed only while the bank has no accounts.")), dafny.DafnySequence.<Screen.ScreenProgress> empty(Screen.ScreenProgress._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenButton> of(Screen.ScreenButton._typeDescriptor(), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Open deal"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), _0_openTap), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Apply"), false, _1_applyTap)));
      } else {
        card = Screen.Card.create((this).DealName(id), dafny.DafnySequence.<Screen.ScreenBadge>concatenate(_4_badges, dafny.DafnySequence.<Screen.ScreenBadge> of(Screen.ScreenBadge._typeDescriptor(), Screen.ScreenBadge.create(dafny.DafnySequence.asUnicodeString("Balance 50+"), Screen.Tone.create_Positive()))), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("Listed only when the bank total is at least 50.")), dafny.DafnySequence.<Screen.ScreenProgress> of(Screen.ScreenProgress._typeDescriptor(), Screen.ScreenProgress.create(dafny.DafnySequence.asUnicodeString("Bank total"), (((Bank.__default.TotalBalance((this.bank.model).dtor_accounts())).compareTo(java.math.BigInteger.valueOf(50L)) > 0) ? (java.math.BigInteger.valueOf(50L)) : (Bank.__default.TotalBalance((this.bank.model).dtor_accounts()))), java.math.BigInteger.valueOf(50L))), dafny.DafnySequence.<Screen.ScreenButton> of(Screen.ScreenButton._typeDescriptor(), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Open deal"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), _0_openTap), Screen.ScreenButton.create((((this).Applied(id)) ? (dafny.DafnySequence.asUnicodeString("Applied")) : (dafny.DafnySequence.asUnicodeString("Apply"))), _3_canApply, _1_applyTap)));
      }
    }
    return card;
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
  public Screen.Section EmptySection(dafny.DafnySequence<? extends dafny.CodePoint> title, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> lines)
  {
    Screen.Section section = Screen.Section.Default();
    if(true) {
      section = Screen.Section.create(title, lines, dafny.DafnySequence.<Screen.Card> empty(Screen.Card._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenField> empty(Screen.ScreenField._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenSlider> empty(Screen.ScreenSlider._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenButton> empty(Screen.ScreenButton._typeDescriptor()), dafny.DafnySequence.<Screen.VideoRegion> empty(Screen.VideoRegion._typeDescriptor()));
    }
    return section;
  }
  public Screen.ScreenDesc GetScreen()
  {
    Screen.ScreenDesc desc = Screen.ScreenDesc.Default();
    if(true) {
      dafny.DafnySequence<? extends Screen.NavItem> _0_nav;
      dafny.DafnySequence<? extends Screen.NavItem> _out0;
      _out0 = (this).NavItems();
      _0_nav = _out0;
      dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _1_crumbs;
      dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _out1;
      _out1 = (this).Crumbs();
      _1_crumbs = _out1;
      dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _2_header;
      _2_header = (this).HeaderLines();
      dafny.DafnySequence<? extends Screen.Section> _3_sections;
      _3_sections = dafny.DafnySequence.<Screen.Section> empty(Screen.Section._typeDescriptor());
      if ((this.page).is_Home()) {
        dafny.DafnySequence<? extends Screen.Card> _4_cards;
        dafny.DafnySequence<? extends Screen.Card> _out2;
        _out2 = (this).AccountCards();
        _4_cards = _out2;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _5_accountLines;
        if ((java.math.BigInteger.valueOf((_4_cards).length())).signum() == 0) {
          _5_accountLines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("No accounts yet."));
        } else {
          _5_accountLines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR));
        }
        _3_sections = dafny.DafnySequence.<Screen.Section> of(Screen.Section._typeDescriptor(), Screen.Section.create(dafny.DafnySequence.asUnicodeString("Accounts"), _5_accountLines, _4_cards, dafny.DafnySequence.<Screen.ScreenField> empty(Screen.ScreenField._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenSlider> empty(Screen.ScreenSlider._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenButton> of(Screen.ScreenButton._typeDescriptor(), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("New account"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), __default.ShowNewAccountId()), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Undo"), (java.util.Objects.equals(this.sheet, Sheet.create_NoSheet())) && ((this.bank).CanUndo()), __default.UndoId()), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Next day"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), __default.NextDayId())), dafny.DafnySequence.<Screen.VideoRegion> empty(Screen.VideoRegion._typeDescriptor())));
      } else if ((this.page).is_NewAccount()) {
        _3_sections = dafny.DafnySequence.<Screen.Section> of(Screen.Section._typeDescriptor(), Screen.Section.create(dafny.DafnySequence.asUnicodeString("New account"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)), dafny.DafnySequence.<Screen.Card> empty(Screen.Card._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenField> of(Screen.ScreenField._typeDescriptor(), Screen.ScreenField.create(__default.NameFieldId(), dafny.DafnySequence.asUnicodeString("Account name"), this.nameText), Screen.ScreenField.create(__default.LimitFieldId(), dafny.DafnySequence.asUnicodeString("Daily limit"), this.limitText)), dafny.DafnySequence.<Screen.ScreenSlider> empty(Screen.ScreenSlider._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenButton> of(Screen.ScreenButton._typeDescriptor(), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Open account"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), __default.SubmitOpenAccountId()), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Back"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), __default.ShowHomeId())), dafny.DafnySequence.<Screen.VideoRegion> empty(Screen.VideoRegion._typeDescriptor())));
      } else if ((this.page).is_Detail()) {
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _6_detailLines;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _out3;
        _out3 = (this).DetailLines();
        _6_detailLines = _out3;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _7_holdLines;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _out4;
        _out4 = (this).HoldLines();
        _7_holdLines = _out4;
        boolean _8_open;
        _8_open = ((this).AccountOpen()) && (java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()));
        _3_sections = dafny.DafnySequence.<Screen.Section> of(Screen.Section._typeDescriptor(), Screen.Section.create(dafny.DafnySequence.asUnicodeString("Account"), _6_detailLines, dafny.DafnySequence.<Screen.Card> empty(Screen.Card._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenField> of(Screen.ScreenField._typeDescriptor(), Screen.ScreenField.create(__default.AmountFieldId(), dafny.DafnySequence.asUnicodeString("Amount"), this.amountText), Screen.ScreenField.create(__default.TargetFieldId(), dafny.DafnySequence.asUnicodeString("Target account id"), this.targetText), Screen.ScreenField.create(__default.HoldFieldId(), dafny.DafnySequence.asUnicodeString("Hold id"), this.holdText)), dafny.DafnySequence.<Screen.ScreenSlider> empty(Screen.ScreenSlider._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenButton> of(Screen.ScreenButton._typeDescriptor(), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Deposit"), _8_open, __default.DepositId()), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Withdraw"), _8_open, __default.WithdrawId()), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Place hold"), _8_open, __default.PlaceHoldId()), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Transfer"), _8_open, __default.TransferId()), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Capture"), _8_open, __default.CaptureHoldId()), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Release"), _8_open, __default.ReleaseHoldId()), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Close account"), _8_open, __default.CloseAccountId()), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Undo"), (java.util.Objects.equals(this.sheet, Sheet.create_NoSheet())) && ((this.bank).CanUndo()), __default.UndoId()), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Back"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), __default.ShowHomeId())), dafny.DafnySequence.<Screen.VideoRegion> empty(Screen.VideoRegion._typeDescriptor())));
        if ((java.math.BigInteger.valueOf((_7_holdLines).length())).signum() == 1) {
          Screen.Section _9_holdsSection;
          Screen.Section _out5;
          _out5 = (this).EmptySection(dafny.DafnySequence.asUnicodeString("Holds"), _7_holdLines);
          _9_holdsSection = _out5;
          _3_sections = dafny.DafnySequence.<Screen.Section>concatenate(_3_sections, dafny.DafnySequence.<Screen.Section> of(Screen.Section._typeDescriptor(), _9_holdsSection));
        }
      } else if ((this.page).is_Journal()) {
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _10_journalLines;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _out6;
        _out6 = (this).JournalLines();
        _10_journalLines = _out6;
        _3_sections = dafny.DafnySequence.<Screen.Section> of(Screen.Section._typeDescriptor(), Screen.Section.create(dafny.DafnySequence.asUnicodeString("Journal"), _10_journalLines, dafny.DafnySequence.<Screen.Card> empty(Screen.Card._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenField> empty(Screen.ScreenField._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenSlider> empty(Screen.ScreenSlider._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenButton> of(Screen.ScreenButton._typeDescriptor(), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Back"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), __default.ShowHomeId())), dafny.DafnySequence.<Screen.VideoRegion> empty(Screen.VideoRegion._typeDescriptor())));
      } else if ((this.page).is_Deals()) {
        dafny.DafnySequence<? extends Screen.Card> _11_dealCards;
        dafny.DafnySequence<? extends Screen.Card> _out7;
        _out7 = (this).DealCards();
        _11_dealCards = _out7;
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _12_listingLines;
        if ((java.math.BigInteger.valueOf((_11_dealCards).length())).signum() == 0) {
          _12_listingLines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("No deals match this bonus filter."));
        } else {
          _12_listingLines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("Each listing can show badges, progress, and different actions."));
        }
        _3_sections = dafny.DafnySequence.<Screen.Section> of(Screen.Section._typeDescriptor(), Screen.Section.create(dafny.DafnySequence.asUnicodeString("Bonus filter"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("Hide deals whose bonus is below this value.")), dafny.DafnySequence.<Screen.Card> empty(Screen.Card._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenField> empty(Screen.ScreenField._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenSlider> of(Screen.ScreenSlider._typeDescriptor(), Screen.ScreenSlider.create(__default.BonusSliderId(), dafny.DafnySequence.asUnicodeString("Minimum bonus"), this.bonusMin, java.math.BigInteger.ZERO, java.math.BigInteger.valueOf(50L))), dafny.DafnySequence.<Screen.ScreenButton> empty(Screen.ScreenButton._typeDescriptor()), dafny.DafnySequence.<Screen.VideoRegion> empty(Screen.VideoRegion._typeDescriptor())), Screen.Section.create(dafny.DafnySequence.asUnicodeString("Deal listings"), _12_listingLines, _11_dealCards, dafny.DafnySequence.<Screen.ScreenField> empty(Screen.ScreenField._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenSlider> empty(Screen.ScreenSlider._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenButton> empty(Screen.ScreenButton._typeDescriptor()), dafny.DafnySequence.<Screen.VideoRegion> empty(Screen.VideoRegion._typeDescriptor())));
        if (!((this).HasOpenAccount())) {
          Screen.Section _13_eligibility;
          Screen.Section _out8;
          _out8 = (this).EmptySection(dafny.DafnySequence.asUnicodeString("Eligibility"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("Open an account before you can apply for a deal.")));
          _13_eligibility = _out8;
          _3_sections = dafny.DafnySequence.<Screen.Section>concatenate(_3_sections, dafny.DafnySequence.<Screen.Section> of(Screen.Section._typeDescriptor(), _13_eligibility));
        }
      } else if ((this.page).is_DealDetail()) {
        dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _14_dealLines;
        _14_dealLines = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), (this).DealName(this.selectedDeal), dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("Bonus "), Format.__default.NatToString((this).DealBonus(this.selectedDeal))), (((this).Applied(this.selectedDeal)) ? (dafny.DafnySequence.asUnicodeString("You already applied.")) : (dafny.DafnySequence.asUnicodeString("Not applied yet."))));
        boolean _15_canApply;
        _15_canApply = (((this).HasOpenAccount()) && (!((this).Applied(this.selectedDeal)))) && (java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()));
        _3_sections = dafny.DafnySequence.<Screen.Section> of(Screen.Section._typeDescriptor(), Screen.Section.create(dafny.DafnySequence.asUnicodeString("Deal"), _14_dealLines, dafny.DafnySequence.<Screen.Card> empty(Screen.Card._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenField> empty(Screen.ScreenField._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenSlider> empty(Screen.ScreenSlider._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenButton> of(Screen.ScreenButton._typeDescriptor(), Screen.ScreenButton.create((((this).Applied(this.selectedDeal)) ? (dafny.DafnySequence.asUnicodeString("Applied")) : (dafny.DafnySequence.asUnicodeString("Apply"))), _15_canApply, (__default.ApplyDealBase()).add(this.selectedDeal)), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Back"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), __default.ShowDealsId())), dafny.DafnySequence.<Screen.VideoRegion> empty(Screen.VideoRegion._typeDescriptor())));
        if ((java.util.Objects.equals(this.selectedDeal, __default.DealTravel())) || (java.util.Objects.equals(this.selectedDeal, __default.DealHighYield()))) {
          _3_sections = dafny.DafnySequence.<Screen.Section>concatenate(_3_sections, dafny.DafnySequence.<Screen.Section> of(Screen.Section._typeDescriptor(), Screen.Section.create(dafny.DafnySequence.asUnicodeString("Product clip"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("The core names the poster, overlay text, and play state. It does not name video pixels.")), dafny.DafnySequence.<Screen.Card> empty(Screen.Card._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenField> empty(Screen.ScreenField._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenSlider> empty(Screen.ScreenSlider._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenButton> empty(Screen.ScreenButton._typeDescriptor()), dafny.DafnySequence.<Screen.VideoRegion> of(Screen.VideoRegion._typeDescriptor(), Screen.VideoRegion.create(dafny.DafnySequence.<dafny.CodePoint>concatenate((this).DealName(this.selectedDeal), dafny.DafnySequence.asUnicodeString(" poster")), ((this.videoPlaying) ? (dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("Playing  ·  "), (this).DealName(this.selectedDeal))) : (dafny.DafnySequence.asUnicodeString("Paused  ·  tap Play"))), this.videoPlaying, __default.PlayVideoId(), __default.PauseVideoId())))));
        }
        if (java.util.Objects.equals(this.selectedDeal, __default.DealTerm())) {
          _3_sections = dafny.DafnySequence.<Screen.Section>concatenate(_3_sections, dafny.DafnySequence.<Screen.Section> of(Screen.Section._typeDescriptor(), Screen.Section.create(dafny.DafnySequence.asUnicodeString("Term"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("The slider value lives in the Dafny core.")), dafny.DafnySequence.<Screen.Card> empty(Screen.Card._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenField> empty(Screen.ScreenField._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenSlider> of(Screen.ScreenSlider._typeDescriptor(), Screen.ScreenSlider.create(__default.TermSliderId(), dafny.DafnySequence.asUnicodeString("Term in months"), this.termMonths, java.math.BigInteger.valueOf(6L), java.math.BigInteger.valueOf(60L))), dafny.DafnySequence.<Screen.ScreenButton> empty(Screen.ScreenButton._typeDescriptor()), dafny.DafnySequence.<Screen.VideoRegion> empty(Screen.VideoRegion._typeDescriptor()))));
        }
        if ((this).Applied(this.selectedDeal)) {
          Screen.Section _16_appliedSection;
          Screen.Section _out9;
          _out9 = (this).EmptySection(dafny.DafnySequence.asUnicodeString("Application"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("This deal stays marked applied until you leave the demo.")));
          _16_appliedSection = _out9;
          _3_sections = dafny.DafnySequence.<Screen.Section>concatenate(_3_sections, dafny.DafnySequence.<Screen.Section> of(Screen.Section._typeDescriptor(), _16_appliedSection));
        }
      } else {
        _3_sections = dafny.DafnySequence.<Screen.Section> of(Screen.Section._typeDescriptor(), Screen.Section.create(dafny.DafnySequence.asUnicodeString("What the description can say"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("Title, nav, crumbs, sections, cards, badges, progress, fields, sliders, buttons, overlays, and a video region."), dafny.DafnySequence.asUnicodeString("The core decides which of those appear.")), dafny.DafnySequence.<Screen.Card> empty(Screen.Card._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenField> empty(Screen.ScreenField._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenSlider> of(Screen.ScreenSlider._typeDescriptor(), Screen.ScreenSlider.create(__default.TermSliderId(), dafny.DafnySequence.asUnicodeString("Sample term"), this.termMonths, java.math.BigInteger.valueOf(6L), java.math.BigInteger.valueOf(60L))), dafny.DafnySequence.<Screen.ScreenButton> of(Screen.ScreenButton._typeDescriptor(), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Show overlay"), java.util.Objects.equals(this.sheet, Sheet.create_NoSheet()), __default.OpenBoundsSheetId())), dafny.DafnySequence.<Screen.VideoRegion> of(Screen.VideoRegion._typeDescriptor(), Screen.VideoRegion.create(dafny.DafnySequence.asUnicodeString("Bounds poster"), ((this.videoPlaying) ? (dafny.DafnySequence.asUnicodeString("Playing  ·  frames are not in the description")) : (dafny.DafnySequence.asUnicodeString("Paused  ·  poster and overlay text only"))), this.videoPlaying, __default.PlayVideoId(), __default.PauseVideoId()))), Screen.Section.create(dafny.DafnySequence.asUnicodeString("Where the description stops"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("Continuous drag is sampled into a slider value. The gesture path is not described."), dafny.DafnySequence.asUnicodeString("Animation frames, custom drawing, and video frames are not named."), dafny.DafnySequence.asUnicodeString("Accessibility beyond the captions in this description is left to the renderer and the OS.")), dafny.DafnySequence.<Screen.Card> empty(Screen.Card._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenField> empty(Screen.ScreenField._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenSlider> empty(Screen.ScreenSlider._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenButton> empty(Screen.ScreenButton._typeDescriptor()), dafny.DafnySequence.<Screen.VideoRegion> empty(Screen.VideoRegion._typeDescriptor())));
      }
      dafny.DafnySequence<? extends Screen.Overlay> _17_overlay;
      _17_overlay = dafny.DafnySequence.<Screen.Overlay> empty(Screen.Overlay._typeDescriptor());
      if ((this.sheet).is_ApplySheet()) {
        _17_overlay = dafny.DafnySequence.<Screen.Overlay> of(Screen.Overlay._typeDescriptor(), Screen.Overlay.create(dafny.DafnySequence.asUnicodeString("Confirm application"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("Apply for "), (this).DealName(this.selectedDeal)), dafny.DafnySequence.asUnicodeString("?")), dafny.DafnySequence.asUnicodeString("This sheet sits on top of the deal. The core owns whether it is open.")), dafny.DafnySequence.<Screen.ScreenField> empty(Screen.ScreenField._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenSlider> empty(Screen.ScreenSlider._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenButton> of(Screen.ScreenButton._typeDescriptor(), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Confirm"), true, __default.ConfirmApplyId()), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Cancel"), true, __default.CancelSheetId()))));
      } else if ((this.sheet).is_BoundsSheet()) {
        _17_overlay = dafny.DafnySequence.<Screen.Overlay> of(Screen.Overlay._typeDescriptor(), Screen.Overlay.create(dafny.DafnySequence.asUnicodeString("Overlay sample"), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.asUnicodeString("This sheet is part of the screen description."), dafny.DafnySequence.asUnicodeString("A swipe to dismiss it would be a renderer gesture, not a described control.")), dafny.DafnySequence.<Screen.ScreenField> empty(Screen.ScreenField._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenSlider> empty(Screen.ScreenSlider._typeDescriptor()), dafny.DafnySequence.<Screen.ScreenButton> of(Screen.ScreenButton._typeDescriptor(), Screen.ScreenButton.create(dafny.DafnySequence.asUnicodeString("Close"), true, __default.CancelSheetId()))));
      }
      desc = Screen.ScreenDesc.create(dafny.DafnySequence.asUnicodeString("Proofed Bank"), _0_nav, _1_crumbs, _2_header, _3_sections, _17_overlay);
    }
    return desc;
  }
  public java.math.BigInteger FindButton(dafny.DafnySequence<? extends Screen.ScreenButton> buttons, java.math.BigInteger tapId)
  {
    java.math.BigInteger index = java.math.BigInteger.ZERO;
    if(true) {
      index = java.math.BigInteger.valueOf(-1L);
      java.math.BigInteger _0_i = java.math.BigInteger.ZERO;
      _0_i = java.math.BigInteger.ZERO;
      while ((_0_i).compareTo(java.math.BigInteger.valueOf((buttons).length())) < 0) {
        if ((java.util.Objects.equals((((Screen.ScreenButton)(java.lang.Object)((buttons).select(dafny.Helpers.toInt((_0_i)))))).dtor_tapId(), tapId)) && ((index).signum() == -1)) {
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
    Screen.ScreenDesc _0_desc;
    Screen.ScreenDesc _out0;
    _out0 = (this).GetScreen();
    _0_desc = _out0;
    dafny.DafnySequence<? extends Screen.ScreenButton> _1_buttons;
    _1_buttons = Screen.__default.AllButtons(_0_desc);
    java.math.BigInteger _2_index = java.math.BigInteger.ZERO;
    java.math.BigInteger _out1 = java.math.BigInteger.ZERO;
    _out1 = (this).FindButton(_1_buttons, tapId);
    _2_index = _out1;
    if (((_2_index).signum() == -1) || (!((((Screen.ScreenButton)(java.lang.Object)((_1_buttons).select(dafny.Helpers.toInt((_2_index)))))).dtor_enabled()))) {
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
