// Class Outcome_HoldsRemain
// Dafny class Outcome_HoldsRemain compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public class Outcome_HoldsRemain extends Outcome {
  public Outcome_HoldsRemain () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Outcome_HoldsRemain o = (Outcome_HoldsRemain)other;
    return true;
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 10;
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Bank.Outcome.HoldsRemain");
    return s.toString();
  }
}
