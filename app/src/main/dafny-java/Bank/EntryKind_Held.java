// Class EntryKind_Held
// Dafny class EntryKind_Held compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public class EntryKind_Held extends EntryKind {
  public EntryKind_Held () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    EntryKind_Held o = (EntryKind_Held)other;
    return true;
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 5;
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Bank.EntryKind.Held");
    return s.toString();
  }
}
