// Class Outcome_InsufficientFunds
// Dafny class Outcome_InsufficientFunds compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public class Outcome_InsufficientFunds extends Outcome {
  public Outcome_InsufficientFunds () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Outcome_InsufficientFunds o = (Outcome_InsufficientFunds)other;
    return true;
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 5;
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Bank.Outcome.InsufficientFunds");
    return s.toString();
  }
}
