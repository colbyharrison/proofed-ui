// Class JsonVal_JObj
// Dafny class JsonVal_JObj compiled into Java
package Json;

@SuppressWarnings({"unchecked", "deprecation"})
public class JsonVal_JObj extends JsonVal {
  public dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, JsonVal>> _fields;
  public JsonVal_JObj (dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, JsonVal>> fields) {
    super();
    this._fields = fields;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    JsonVal_JObj o = (JsonVal_JObj)other;
    return true && java.util.Objects.equals(this._fields, o._fields);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 5;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._fields);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Json.JsonVal.JObj");
    s.append("(");
    s.append(dafny.Helpers.toString(this._fields));
    s.append(")");
    return s.toString();
  }
}
