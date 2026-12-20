// Class Sheet_ApplySheet
// Dafny class Sheet_ApplySheet compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public class Sheet_ApplySheet extends Sheet {
  public Sheet_ApplySheet () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Sheet_ApplySheet o = (Sheet_ApplySheet)other;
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
    s.append("BankApp.Sheet.ApplySheet");
    return s.toString();
  }
}
