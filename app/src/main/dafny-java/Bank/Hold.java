// Class Hold
// Dafny class Hold compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public class Hold {
  public java.math.BigInteger _id;
  public java.math.BigInteger _amount;
  public Hold (java.math.BigInteger id, java.math.BigInteger amount) {
    this._id = id;
    this._amount = amount;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Hold o = (Hold)other;
    return true && java.util.Objects.equals(this._id, o._id) && java.util.Objects.equals(this._amount, o._amount);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._id);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._amount);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Bank.Hold.Hold");
    s.append("(");
    s.append(dafny.Helpers.toString(this._id));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._amount));
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<Hold> _TYPE = dafny.TypeDescriptor.<Hold>referenceWithInitializer(Hold.class, () -> Hold.Default());
  public static dafny.TypeDescriptor<Hold> _typeDescriptor() {
    return (dafny.TypeDescriptor<Hold>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final Hold theDefault = Hold.create(java.math.BigInteger.ZERO, java.math.BigInteger.ZERO);
  public static Hold Default() {
    return theDefault;
  }
  public static Hold create(java.math.BigInteger id, java.math.BigInteger amount) {
    return new Hold(id, amount);
  }
  public static Hold create_Hold(java.math.BigInteger id, java.math.BigInteger amount) {
    return create(id, amount);
  }
  public boolean is_Hold() { return true; }
  public java.math.BigInteger dtor_id() {
    return this._id;
  }
  public java.math.BigInteger dtor_amount() {
    return this._amount;
  }
}
