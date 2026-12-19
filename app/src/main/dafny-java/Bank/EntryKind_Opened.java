// Class EntryKind_Opened
// Dafny class EntryKind_Opened compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public class EntryKind_Opened extends EntryKind {
  public EntryKind_Opened () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    EntryKind_Opened o = (EntryKind_Opened)other;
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
    s.append("Bank.EntryKind.Opened");
    return s.toString();
  }
}
