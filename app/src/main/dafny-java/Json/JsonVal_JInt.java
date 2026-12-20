// Class JsonVal_JInt
// Dafny class JsonVal_JInt compiled into Java
package Json;

@SuppressWarnings({"unchecked", "deprecation"})
public class JsonVal_JInt extends JsonVal {
  public java.math.BigInteger _n;
  public JsonVal_JInt (java.math.BigInteger n) {
    super();
    this._n = n;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    JsonVal_JInt o = (JsonVal_JInt)other;
    return true && java.util.Objects.equals(this._n, o._n);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 2;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._n);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Json.JsonVal.JInt");
    s.append("(");
    s.append(dafny.Helpers.toString(this._n));
    s.append(")");
    return s.toString();
  }
}
