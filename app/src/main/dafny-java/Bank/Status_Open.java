// Class Status_Open
// Dafny class Status_Open compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public class Status_Open extends Status {
  public Status_Open () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Status_Open o = (Status_Open)other;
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
    s.append("Bank.Status.Open");
    return s.toString();
  }
}
