// Class EntryKind_Released
// Dafny class EntryKind_Released compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public class EntryKind_Released extends EntryKind {
  public EntryKind_Released () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    EntryKind_Released o = (EntryKind_Released)other;
    return true;
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 7;
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Bank.EntryKind.Released");
    return s.toString();
  }
}
