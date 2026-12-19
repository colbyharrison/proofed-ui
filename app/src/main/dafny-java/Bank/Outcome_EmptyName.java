// Class Outcome_EmptyName
// Dafny class Outcome_EmptyName compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public class Outcome_EmptyName extends Outcome {
  public Outcome_EmptyName () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Outcome_EmptyName o = (Outcome_EmptyName)other;
    return true;
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 4;
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Bank.Outcome.EmptyName");
    return s.toString();
  }
}
