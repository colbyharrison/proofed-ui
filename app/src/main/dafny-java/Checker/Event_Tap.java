// Class Event_Tap
// Dafny class Event_Tap compiled into Java
package Checker;

@SuppressWarnings({"unchecked", "deprecation"})
public class Event_Tap extends Event {
  public java.math.BigInteger _tapId;
  public Event_Tap (java.math.BigInteger tapId) {
    super();
    this._tapId = tapId;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Event_Tap o = (Event_Tap)other;
    return true && java.util.Objects.equals(this._tapId, o._tapId);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._tapId);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Checker.Event.Tap");
    s.append("(");
    s.append(dafny.Helpers.toString(this._tapId));
    s.append(")");
    return s.toString();
  }
}
