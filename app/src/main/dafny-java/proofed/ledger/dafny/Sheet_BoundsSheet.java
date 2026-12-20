// Class Sheet_BoundsSheet
// Dafny class Sheet_BoundsSheet compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public class Sheet_BoundsSheet extends Sheet {
  public Sheet_BoundsSheet () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Sheet_BoundsSheet o = (Sheet_BoundsSheet)other;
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
    s.append("BankApp.Sheet.BoundsSheet");
    return s.toString();
  }
}
