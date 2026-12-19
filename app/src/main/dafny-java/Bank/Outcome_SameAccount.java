// Class Outcome_SameAccount
// Dafny class Outcome_SameAccount compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public class Outcome_SameAccount extends Outcome {
  public Outcome_SameAccount () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Outcome_SameAccount o = (Outcome_SameAccount)other;
    return true;
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 7;
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Bank.Outcome.SameAccount");
    return s.toString();
  }
}
