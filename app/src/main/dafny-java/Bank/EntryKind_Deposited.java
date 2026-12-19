// Class EntryKind_Deposited
// Dafny class EntryKind_Deposited compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public class EntryKind_Deposited extends EntryKind {
  public EntryKind_Deposited () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    EntryKind_Deposited o = (EntryKind_Deposited)other;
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
    s.append("Bank.EntryKind.Deposited");
    return s.toString();
  }
}
