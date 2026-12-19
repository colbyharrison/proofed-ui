// Class Snapshot
// Dafny class Snapshot compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public class Snapshot {
  public java.math.BigInteger _balance;
  public dafny.DafnySequence<? extends java.math.BigInteger> _history;
  public Snapshot (java.math.BigInteger balance, dafny.DafnySequence<? extends java.math.BigInteger> history) {
    this._balance = balance;
    this._history = history;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Snapshot o = (Snapshot)other;
    return true && java.util.Objects.equals(this._balance, o._balance) && java.util.Objects.equals(this._history, o._history);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._balance);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._history);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("LedgerCore.Snapshot.Snapshot");
    s.append("(");
    s.append(dafny.Helpers.toString(this._balance));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._history));
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<Snapshot> _TYPE = dafny.TypeDescriptor.<Snapshot>referenceWithInitializer(Snapshot.class, () -> Snapshot.Default());
  public static dafny.TypeDescriptor<Snapshot> _typeDescriptor() {
    return (dafny.TypeDescriptor<Snapshot>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final Snapshot theDefault = Snapshot.create(java.math.BigInteger.ZERO, dafny.DafnySequence.<java.math.BigInteger> empty(dafny.TypeDescriptor.BIG_INTEGER));
  public static Snapshot Default() {
    return theDefault;
  }
  public static Snapshot create(java.math.BigInteger balance, dafny.DafnySequence<? extends java.math.BigInteger> history) {
    return new Snapshot(balance, history);
  }
  public static Snapshot create_Snapshot(java.math.BigInteger balance, dafny.DafnySequence<? extends java.math.BigInteger> history) {
    return create(balance, history);
  }
  public boolean is_Snapshot() { return true; }
  public java.math.BigInteger dtor_balance() {
    return this._balance;
  }
  public dafny.DafnySequence<? extends java.math.BigInteger> dtor_history() {
    return this._history;
  }
}
