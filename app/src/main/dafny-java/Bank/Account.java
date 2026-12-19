// Class Account
// Dafny class Account compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public class Account {
  public java.math.BigInteger _id;
  public dafny.DafnySequence<? extends dafny.CodePoint> _name;
  public Status _status;
  public java.math.BigInteger _balance;
  public dafny.DafnySequence<? extends Hold> _holds;
  public java.math.BigInteger _dailyLimit;
  public java.math.BigInteger _withdrawnToday;
  public Account (java.math.BigInteger id, dafny.DafnySequence<? extends dafny.CodePoint> name, Status status, java.math.BigInteger balance, dafny.DafnySequence<? extends Hold> holds, java.math.BigInteger dailyLimit, java.math.BigInteger withdrawnToday) {
    this._id = id;
    this._name = name;
    this._status = status;
    this._balance = balance;
    this._holds = holds;
    this._dailyLimit = dailyLimit;
    this._withdrawnToday = withdrawnToday;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Account o = (Account)other;
    return true && java.util.Objects.equals(this._id, o._id) && java.util.Objects.equals(this._name, o._name) && java.util.Objects.equals(this._status, o._status) && java.util.Objects.equals(this._balance, o._balance) && java.util.Objects.equals(this._holds, o._holds) && java.util.Objects.equals(this._dailyLimit, o._dailyLimit) && java.util.Objects.equals(this._withdrawnToday, o._withdrawnToday);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._id);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._name);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._status);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._balance);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._holds);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._dailyLimit);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._withdrawnToday);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Bank.Account.Account");
    s.append("(");
    s.append(dafny.Helpers.toString(this._id));
    s.append(", ");
    s.append(dafny.Helpers.ToStringLiteral(this._name));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._status));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._balance));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._holds));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._dailyLimit));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._withdrawnToday));
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<Account> _TYPE = dafny.TypeDescriptor.<Account>referenceWithInitializer(Account.class, () -> Account.Default());
  public static dafny.TypeDescriptor<Account> _typeDescriptor() {
    return (dafny.TypeDescriptor<Account>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final Account theDefault = Account.create(java.math.BigInteger.ZERO, dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), Status.Default(), java.math.BigInteger.ZERO, dafny.DafnySequence.<Hold> empty(Hold._typeDescriptor()), java.math.BigInteger.ZERO, java.math.BigInteger.ZERO);
  public static Account Default() {
    return theDefault;
  }
  public static Account create(java.math.BigInteger id, dafny.DafnySequence<? extends dafny.CodePoint> name, Status status, java.math.BigInteger balance, dafny.DafnySequence<? extends Hold> holds, java.math.BigInteger dailyLimit, java.math.BigInteger withdrawnToday) {
    return new Account(id, name, status, balance, holds, dailyLimit, withdrawnToday);
  }
  public static Account create_Account(java.math.BigInteger id, dafny.DafnySequence<? extends dafny.CodePoint> name, Status status, java.math.BigInteger balance, dafny.DafnySequence<? extends Hold> holds, java.math.BigInteger dailyLimit, java.math.BigInteger withdrawnToday) {
    return create(id, name, status, balance, holds, dailyLimit, withdrawnToday);
  }
  public boolean is_Account() { return true; }
  public java.math.BigInteger dtor_id() {
    return this._id;
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_name() {
    return this._name;
  }
  public Status dtor_status() {
    return this._status;
  }
  public java.math.BigInteger dtor_balance() {
    return this._balance;
  }
  public dafny.DafnySequence<? extends Hold> dtor_holds() {
    return this._holds;
  }
  public java.math.BigInteger dtor_dailyLimit() {
    return this._dailyLimit;
  }
  public java.math.BigInteger dtor_withdrawnToday() {
    return this._withdrawnToday;
  }
}
