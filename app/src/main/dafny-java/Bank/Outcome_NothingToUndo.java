// Class Outcome_NothingToUndo
// Dafny class Outcome_NothingToUndo compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public class Outcome_NothingToUndo extends Outcome {
  public Outcome_NothingToUndo () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Outcome_NothingToUndo o = (Outcome_NothingToUndo)other;
    return true;
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 11;
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Bank.Outcome.NothingToUndo");
    return s.toString();
  }
}
