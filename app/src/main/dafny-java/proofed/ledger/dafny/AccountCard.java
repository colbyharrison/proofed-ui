// Class AccountCard
// Dafny class AccountCard compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public class AccountCard {
  public java.math.BigInteger _id;
  public dafny.DafnySequence<? extends dafny.CodePoint> _name;
  public boolean _statusOpen;
  public java.math.BigInteger _balance;
  public java.math.BigInteger _available;
  public java.math.BigInteger _held;
  public java.math.BigInteger _dailyLimit;
  public java.math.BigInteger _withdrawnToday;
  public AccountCard (java.math.BigInteger id, dafny.DafnySequence<? extends dafny.CodePoint> name, boolean statusOpen, java.math.BigInteger balance, java.math.BigInteger available, java.math.BigInteger held, java.math.BigInteger dailyLimit, java.math.BigInteger withdrawnToday) {
    this._id = id;
    this._name = name;
    this._statusOpen = statusOpen;
    this._balance = balance;
    this._available = available;
    this._held = held;
    this._dailyLimit = dailyLimit;
    this._withdrawnToday = withdrawnToday;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    AccountCard o = (AccountCard)other;
    return true && java.util.Objects.equals(this._id, o._id) && java.util.Objects.equals(this._name, o._name) && this._statusOpen == o._statusOpen && java.util.Objects.equals(this._balance, o._balance) && java.util.Objects.equals(this._available, o._available) && java.util.Objects.equals(this._held, o._held) && java.util.Objects.equals(this._dailyLimit, o._dailyLimit) && java.util.Objects.equals(this._withdrawnToday, o._withdrawnToday);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._id);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._name);
    hash = ((hash << 5) + hash) + Boolean.hashCode(this._statusOpen);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._balance);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._available);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._held);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._dailyLimit);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._withdrawnToday);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("BankApp.AccountCard.AccountCard");
    s.append("(");
    s.append(dafny.Helpers.toString(this._id));
    s.append(", ");
    s.append(dafny.Helpers.ToStringLiteral(this._name));
    s.append(", ");
    s.append(this._statusOpen);
    s.append(", ");
    s.append(dafny.Helpers.toString(this._balance));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._available));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._held));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._dailyLimit));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._withdrawnToday));
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<AccountCard> _TYPE = dafny.TypeDescriptor.<AccountCard>referenceWithInitializer(AccountCard.class, () -> AccountCard.Default());
  public static dafny.TypeDescriptor<AccountCard> _typeDescriptor() {
    return (dafny.TypeDescriptor<AccountCard>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final AccountCard theDefault = AccountCard.create(java.math.BigInteger.ZERO, dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), false, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO);
  public static AccountCard Default() {
    return theDefault;
  }
  public static AccountCard create(java.math.BigInteger id, dafny.DafnySequence<? extends dafny.CodePoint> name, boolean statusOpen, java.math.BigInteger balance, java.math.BigInteger available, java.math.BigInteger held, java.math.BigInteger dailyLimit, java.math.BigInteger withdrawnToday) {
    return new AccountCard(id, name, statusOpen, balance, available, held, dailyLimit, withdrawnToday);
  }
  public static AccountCard create_AccountCard(java.math.BigInteger id, dafny.DafnySequence<? extends dafny.CodePoint> name, boolean statusOpen, java.math.BigInteger balance, java.math.BigInteger available, java.math.BigInteger held, java.math.BigInteger dailyLimit, java.math.BigInteger withdrawnToday) {
    return create(id, name, statusOpen, balance, available, held, dailyLimit, withdrawnToday);
  }
  public boolean is_AccountCard() { return true; }
  public java.math.BigInteger dtor_id() {
    return this._id;
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_name() {
    return this._name;
  }
  public boolean dtor_statusOpen() {
    return this._statusOpen;
  }
  public java.math.BigInteger dtor_balance() {
    return this._balance;
  }
  public java.math.BigInteger dtor_available() {
    return this._available;
  }
  public java.math.BigInteger dtor_held() {
    return this._held;
  }
  public java.math.BigInteger dtor_dailyLimit() {
    return this._dailyLimit;
  }
  public java.math.BigInteger dtor_withdrawnToday() {
    return this._withdrawnToday;
  }
}
