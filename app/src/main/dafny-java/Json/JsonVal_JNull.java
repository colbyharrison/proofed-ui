// Class JsonVal_JNull
// Dafny class JsonVal_JNull compiled into Java
package Json;

@SuppressWarnings({"unchecked", "deprecation"})
public class JsonVal_JNull extends JsonVal {
  public JsonVal_JNull () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    JsonVal_JNull o = (JsonVal_JNull)other;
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
    s.append("Json.JsonVal.JNull");
    return s.toString();
  }
}
