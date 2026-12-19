// Class Event_SubmitOpenAccount
// Dafny class Event_SubmitOpenAccount compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public class Event_SubmitOpenAccount extends Event {
  public Event_SubmitOpenAccount () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Event_SubmitOpenAccount o = (Event_SubmitOpenAccount)other;
    return true;
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 9;
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("BankApp.Event.SubmitOpenAccount");
    return s.toString();
  }
}
