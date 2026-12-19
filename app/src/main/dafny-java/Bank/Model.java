// Class Model
// Dafny class Model compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public class Model {
  public dafny.DafnySequence<? extends Account> _accounts;
  public dafny.DafnySequence<? extends Entry> _journal;
  public java.math.BigInteger _nextAccountId;
  public java.math.BigInteger _nextHoldId;
  public java.math.BigInteger _day;
  public Model (dafny.DafnySequence<? extends Account> accounts, dafny.DafnySequence<? extends Entry> journal, java.math.BigInteger nextAccountId, java.math.BigInteger nextHoldId, java.math.BigInteger day) {
    this._accounts = accounts;
    this._journal = journal;
    this._nextAccountId = nextAccountId;
    this._nextHoldId = nextHoldId;
    this._day = day;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Model o = (Model)other;
    return true && java.util.Objects.equals(this._accounts, o._accounts) && java.util.Objects.equals(this._journal, o._journal) && java.util.Objects.equals(this._nextAccountId, o._nextAccountId) && java.util.Objects.equals(this._nextHoldId, o._nextHoldId) && java.util.Objects.equals(this._day, o._day);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._accounts);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._journal);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._nextAccountId);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._nextHoldId);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._day);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Bank.Model.Model");
    s.append("(");
    s.append(dafny.Helpers.toString(this._accounts));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._journal));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._nextAccountId));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._nextHoldId));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._day));
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<Model> _TYPE = dafny.TypeDescriptor.<Model>referenceWithInitializer(Model.class, () -> Model.Default());
  public static dafny.TypeDescriptor<Model> _typeDescriptor() {
    return (dafny.TypeDescriptor<Model>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final Model theDefault = Model.create(dafny.DafnySequence.<Account> empty(Account._typeDescriptor()), dafny.DafnySequence.<Entry> empty(Entry._typeDescriptor()), java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO);
  public static Model Default() {
    return theDefault;
  }
  public static Model create(dafny.DafnySequence<? extends Account> accounts, dafny.DafnySequence<? extends Entry> journal, java.math.BigInteger nextAccountId, java.math.BigInteger nextHoldId, java.math.BigInteger day) {
    return new Model(accounts, journal, nextAccountId, nextHoldId, day);
  }
  public static Model create_Model(dafny.DafnySequence<? extends Account> accounts, dafny.DafnySequence<? extends Entry> journal, java.math.BigInteger nextAccountId, java.math.BigInteger nextHoldId, java.math.BigInteger day) {
    return create(accounts, journal, nextAccountId, nextHoldId, day);
  }
  public boolean is_Model() { return true; }
  public dafny.DafnySequence<? extends Account> dtor_accounts() {
    return this._accounts;
  }
  public dafny.DafnySequence<? extends Entry> dtor_journal() {
    return this._journal;
  }
  public java.math.BigInteger dtor_nextAccountId() {
    return this._nextAccountId;
  }
  public java.math.BigInteger dtor_nextHoldId() {
    return this._nextHoldId;
  }
  public java.math.BigInteger dtor_day() {
    return this._day;
  }
}
