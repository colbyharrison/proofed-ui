// Class Outcome_BalanceNotZero
// Dafny class Outcome_BalanceNotZero compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public class Outcome_BalanceNotZero extends Outcome {
  public Outcome_BalanceNotZero () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Outcome_BalanceNotZero o = (Outcome_BalanceNotZero)other;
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
    s.append("Bank.Outcome.BalanceNotZero");
    return s.toString();
  }
}
