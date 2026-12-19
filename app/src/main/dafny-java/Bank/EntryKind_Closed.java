// Class EntryKind_Closed
// Dafny class EntryKind_Closed compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public class EntryKind_Closed extends EntryKind {
  public EntryKind_Closed () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    EntryKind_Closed o = (EntryKind_Closed)other;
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
    s.append("Bank.EntryKind.Closed");
    return s.toString();
  }
}
