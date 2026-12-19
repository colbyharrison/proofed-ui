// Class Event_ShowNewAccount
// Dafny class Event_ShowNewAccount compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public class Event_ShowNewAccount extends Event {
  public Event_ShowNewAccount () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Event_ShowNewAccount o = (Event_ShowNewAccount)other;
    return true;
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 6;
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("BankApp.Event.ShowNewAccount");
    return s.toString();
  }
}
