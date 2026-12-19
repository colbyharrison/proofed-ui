// Class View
// Dafny class View compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public class View {
  public Screen _screen;
  public java.math.BigInteger _day;
  public java.math.BigInteger _total;
  public dafny.DafnySequence<? extends AccountCard> _accounts;
  public java.math.BigInteger _selected;
  public AccountCard _selectedAccount;
  public boolean _hasSelection;
  public dafny.DafnySequence<? extends HoldCard> _holds;
  public dafny.DafnySequence<? extends JournalCard> _journal;
  public dafny.DafnySequence<? extends dafny.CodePoint> _amountText;
  public dafny.DafnySequence<? extends dafny.CodePoint> _nameText;
  public dafny.DafnySequence<? extends dafny.CodePoint> _limitText;
  public dafny.DafnySequence<? extends dafny.CodePoint> _targetText;
  public dafny.DafnySequence<? extends dafny.CodePoint> _holdText;
  public dafny.DafnySequence<? extends dafny.CodePoint> _message;
  public boolean _canUndo;
  public View (Screen screen, java.math.BigInteger day, java.math.BigInteger total, dafny.DafnySequence<? extends AccountCard> accounts, java.math.BigInteger selected, AccountCard selectedAccount, boolean hasSelection, dafny.DafnySequence<? extends HoldCard> holds, dafny.DafnySequence<? extends JournalCard> journal, dafny.DafnySequence<? extends dafny.CodePoint> amountText, dafny.DafnySequence<? extends dafny.CodePoint> nameText, dafny.DafnySequence<? extends dafny.CodePoint> limitText, dafny.DafnySequence<? extends dafny.CodePoint> targetText, dafny.DafnySequence<? extends dafny.CodePoint> holdText, dafny.DafnySequence<? extends dafny.CodePoint> message, boolean canUndo) {
    this._screen = screen;
    this._day = day;
    this._total = total;
    this._accounts = accounts;
    this._selected = selected;
    this._selectedAccount = selectedAccount;
    this._hasSelection = hasSelection;
    this._holds = holds;
    this._journal = journal;
    this._amountText = amountText;
    this._nameText = nameText;
    this._limitText = limitText;
    this._targetText = targetText;
    this._holdText = holdText;
    this._message = message;
    this._canUndo = canUndo;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    View o = (View)other;
    return true && java.util.Objects.equals(this._screen, o._screen) && java.util.Objects.equals(this._day, o._day) && java.util.Objects.equals(this._total, o._total) && java.util.Objects.equals(this._accounts, o._accounts) && java.util.Objects.equals(this._selected, o._selected) && java.util.Objects.equals(this._selectedAccount, o._selectedAccount) && this._hasSelection == o._hasSelection && java.util.Objects.equals(this._holds, o._holds) && java.util.Objects.equals(this._journal, o._journal) && java.util.Objects.equals(this._amountText, o._amountText) && java.util.Objects.equals(this._nameText, o._nameText) && java.util.Objects.equals(this._limitText, o._limitText) && java.util.Objects.equals(this._targetText, o._targetText) && java.util.Objects.equals(this._holdText, o._holdText) && java.util.Objects.equals(this._message, o._message) && this._canUndo == o._canUndo;
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._screen);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._day);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._total);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._accounts);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._selected);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._selectedAccount);
    hash = ((hash << 5) + hash) + Boolean.hashCode(this._hasSelection);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._holds);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._journal);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._amountText);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._nameText);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._limitText);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._targetText);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._holdText);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._message);
    hash = ((hash << 5) + hash) + Boolean.hashCode(this._canUndo);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("BankApp.View.View");
    s.append("(");
    s.append(dafny.Helpers.toString(this._screen));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._day));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._total));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._accounts));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._selected));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._selectedAccount));
    s.append(", ");
    s.append(this._hasSelection);
    s.append(", ");
    s.append(dafny.Helpers.toString(this._holds));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._journal));
    s.append(", ");
    s.append(dafny.Helpers.ToStringLiteral(this._amountText));
    s.append(", ");
    s.append(dafny.Helpers.ToStringLiteral(this._nameText));
    s.append(", ");
    s.append(dafny.Helpers.ToStringLiteral(this._limitText));
    s.append(", ");
    s.append(dafny.Helpers.ToStringLiteral(this._targetText));
    s.append(", ");
    s.append(dafny.Helpers.ToStringLiteral(this._holdText));
    s.append(", ");
    s.append(dafny.Helpers.ToStringLiteral(this._message));
    s.append(", ");
    s.append(this._canUndo);
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<View> _TYPE = dafny.TypeDescriptor.<View>referenceWithInitializer(View.class, () -> View.Default());
  public static dafny.TypeDescriptor<View> _typeDescriptor() {
    return (dafny.TypeDescriptor<View>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final View theDefault = View.create(Screen.Default(), java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, dafny.DafnySequence.<AccountCard> empty(AccountCard._typeDescriptor()), java.math.BigInteger.ZERO, AccountCard.Default(), false, dafny.DafnySequence.<HoldCard> empty(HoldCard._typeDescriptor()), dafny.DafnySequence.<JournalCard> empty(JournalCard._typeDescriptor()), dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), false);
  public static View Default() {
    return theDefault;
  }
  public static View create(Screen screen, java.math.BigInteger day, java.math.BigInteger total, dafny.DafnySequence<? extends AccountCard> accounts, java.math.BigInteger selected, AccountCard selectedAccount, boolean hasSelection, dafny.DafnySequence<? extends HoldCard> holds, dafny.DafnySequence<? extends JournalCard> journal, dafny.DafnySequence<? extends dafny.CodePoint> amountText, dafny.DafnySequence<? extends dafny.CodePoint> nameText, dafny.DafnySequence<? extends dafny.CodePoint> limitText, dafny.DafnySequence<? extends dafny.CodePoint> targetText, dafny.DafnySequence<? extends dafny.CodePoint> holdText, dafny.DafnySequence<? extends dafny.CodePoint> message, boolean canUndo) {
    return new View(screen, day, total, accounts, selected, selectedAccount, hasSelection, holds, journal, amountText, nameText, limitText, targetText, holdText, message, canUndo);
  }
  public static View create_View(Screen screen, java.math.BigInteger day, java.math.BigInteger total, dafny.DafnySequence<? extends AccountCard> accounts, java.math.BigInteger selected, AccountCard selectedAccount, boolean hasSelection, dafny.DafnySequence<? extends HoldCard> holds, dafny.DafnySequence<? extends JournalCard> journal, dafny.DafnySequence<? extends dafny.CodePoint> amountText, dafny.DafnySequence<? extends dafny.CodePoint> nameText, dafny.DafnySequence<? extends dafny.CodePoint> limitText, dafny.DafnySequence<? extends dafny.CodePoint> targetText, dafny.DafnySequence<? extends dafny.CodePoint> holdText, dafny.DafnySequence<? extends dafny.CodePoint> message, boolean canUndo) {
    return create(screen, day, total, accounts, selected, selectedAccount, hasSelection, holds, journal, amountText, nameText, limitText, targetText, holdText, message, canUndo);
  }
  public boolean is_View() { return true; }
  public Screen dtor_screen() {
    return this._screen;
  }
  public java.math.BigInteger dtor_day() {
    return this._day;
  }
  public java.math.BigInteger dtor_total() {
    return this._total;
  }
  public dafny.DafnySequence<? extends AccountCard> dtor_accounts() {
    return this._accounts;
  }
  public java.math.BigInteger dtor_selected() {
    return this._selected;
  }
  public AccountCard dtor_selectedAccount() {
    return this._selectedAccount;
  }
  public boolean dtor_hasSelection() {
    return this._hasSelection;
  }
  public dafny.DafnySequence<? extends HoldCard> dtor_holds() {
    return this._holds;
  }
  public dafny.DafnySequence<? extends JournalCard> dtor_journal() {
    return this._journal;
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_amountText() {
    return this._amountText;
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_nameText() {
    return this._nameText;
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_limitText() {
    return this._limitText;
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_targetText() {
    return this._targetText;
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_holdText() {
    return this._holdText;
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_message() {
    return this._message;
  }
  public boolean dtor_canUndo() {
    return this._canUndo;
  }
}
