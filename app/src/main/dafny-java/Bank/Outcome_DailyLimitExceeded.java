// Class Outcome_DailyLimitExceeded
// Dafny class Outcome_DailyLimitExceeded compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public class Outcome_DailyLimitExceeded extends Outcome {
  public Outcome_DailyLimitExceeded () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Outcome_DailyLimitExceeded o = (Outcome_DailyLimitExceeded)other;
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
    s.append("Bank.Outcome.DailyLimitExceeded");
    return s.toString();
  }
}
