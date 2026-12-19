// Class Status_Closed
// Dafny class Status_Closed compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public class Status_Closed extends Status {
  public Status_Closed () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Status_Closed o = (Status_Closed)other;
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
    s.append("Bank.Status.Closed");
    return s.toString();
  }
}
