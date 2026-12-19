// Class Outcome_UnknownAccount
// Dafny class Outcome_UnknownAccount compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public class Outcome_UnknownAccount extends Outcome {
  public Outcome_UnknownAccount () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Outcome_UnknownAccount o = (Outcome_UnknownAccount)other;
    return true;
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 1;
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Bank.Outcome.UnknownAccount");
    return s.toString();
  }
}
