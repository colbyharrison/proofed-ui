// Class Outcome_UnknownHold
// Dafny class Outcome_UnknownHold compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public class Outcome_UnknownHold extends Outcome {
  public Outcome_UnknownHold () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Outcome_UnknownHold o = (Outcome_UnknownHold)other;
    return true;
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 8;
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Bank.Outcome.UnknownHold");
    return s.toString();
  }
}
