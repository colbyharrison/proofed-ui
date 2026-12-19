// Class HoldCard
// Dafny class HoldCard compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public class HoldCard {
  public java.math.BigInteger _id;
  public java.math.BigInteger _amount;
  public HoldCard (java.math.BigInteger id, java.math.BigInteger amount) {
    this._id = id;
    this._amount = amount;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    HoldCard o = (HoldCard)other;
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
    s.append("BankApp.HoldCard.HoldCard");
    s.append("(");
    s.append(dafny.Helpers.toString(this._id));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._amount));
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<HoldCard> _TYPE = dafny.TypeDescriptor.<HoldCard>referenceWithInitializer(HoldCard.class, () -> HoldCard.Default());
  public static dafny.TypeDescriptor<HoldCard> _typeDescriptor() {
    return (dafny.TypeDescriptor<HoldCard>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final HoldCard theDefault = HoldCard.create(java.math.BigInteger.ZERO, java.math.BigInteger.ZERO);
  public static HoldCard Default() {
    return theDefault;
  }
  public static HoldCard create(java.math.BigInteger id, java.math.BigInteger amount) {
    return new HoldCard(id, amount);
  }
  public static HoldCard create_HoldCard(java.math.BigInteger id, java.math.BigInteger amount) {
    return create(id, amount);
  }
  public boolean is_HoldCard() { return true; }
  public java.math.BigInteger dtor_id() {
    return this._id;
  }
  public java.math.BigInteger dtor_amount() {
    return this._amount;
  }
}
