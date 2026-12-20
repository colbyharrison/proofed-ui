// Class Event_Slide
// Dafny class Event_Slide compiled into Java
package Checker;

@SuppressWarnings({"unchecked", "deprecation"})
public class Event_Slide extends Event {
  public java.math.BigInteger _sliderId;
  public java.math.BigInteger _value;
  public Event_Slide (java.math.BigInteger sliderId, java.math.BigInteger value) {
    super();
    this._sliderId = sliderId;
    this._value = value;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Event_Slide o = (Event_Slide)other;
    return true && java.util.Objects.equals(this._sliderId, o._sliderId) && java.util.Objects.equals(this._value, o._value);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 2;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._sliderId);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._value);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Checker.Event.Slide");
    s.append("(");
    s.append(dafny.Helpers.toString(this._sliderId));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._value));
    s.append(")");
    return s.toString();
  }
}
