// Class Event_SelectAccount
// Dafny class Event_SelectAccount compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public class Event_SelectAccount extends Event {
  public java.math.BigInteger _id;
  public Event_SelectAccount (java.math.BigInteger id) {
    super();
    this._id = id;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Event_SelectAccount o = (Event_SelectAccount)other;
    return true && java.util.Objects.equals(this._id, o._id);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 8;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._id);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("BankApp.Event.SelectAccount");
    s.append("(");
    s.append(dafny.Helpers.toString(this._id));
    s.append(")");
    return s.toString();
  }
}
