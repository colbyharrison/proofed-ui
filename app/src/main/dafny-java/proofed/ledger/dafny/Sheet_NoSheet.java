// Class Sheet_NoSheet
// Dafny class Sheet_NoSheet compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public class Sheet_NoSheet extends Sheet {
  public Sheet_NoSheet () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Sheet_NoSheet o = (Sheet_NoSheet)other;
    return true;
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("BankApp.Sheet.NoSheet");
    return s.toString();
  }
}
