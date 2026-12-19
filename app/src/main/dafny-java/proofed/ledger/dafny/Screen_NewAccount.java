// Class Screen_NewAccount
// Dafny class Screen_NewAccount compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public class Screen_NewAccount extends Screen {
  public Screen_NewAccount () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Screen_NewAccount o = (Screen_NewAccount)other;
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
    s.append("BankApp.Screen.NewAccount");
    return s.toString();
  }
}
