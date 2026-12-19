// Class Outcome_AccountClosed
// Dafny class Outcome_AccountClosed compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public class Outcome_AccountClosed extends Outcome {
  public Outcome_AccountClosed () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Outcome_AccountClosed o = (Outcome_AccountClosed)other;
    return true;
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 2;
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Bank.Outcome.AccountClosed");
    return s.toString();
  }
}
