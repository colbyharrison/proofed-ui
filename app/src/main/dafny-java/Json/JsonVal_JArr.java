// Class JsonVal_JArr
// Dafny class JsonVal_JArr compiled into Java
package Json;

@SuppressWarnings({"unchecked", "deprecation"})
public class JsonVal_JArr extends JsonVal {
  public dafny.DafnySequence<? extends JsonVal> _items;
  public JsonVal_JArr (dafny.DafnySequence<? extends JsonVal> items) {
    super();
    this._items = items;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    JsonVal_JArr o = (JsonVal_JArr)other;
    return true && java.util.Objects.equals(this._items, o._items);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 4;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._items);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Json.JsonVal.JArr");
    s.append("(");
    s.append(dafny.Helpers.toString(this._items));
    s.append(")");
    return s.toString();
  }
}
