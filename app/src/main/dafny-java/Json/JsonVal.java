// Class JsonVal
// Dafny class JsonVal compiled into Java
package Json;

@SuppressWarnings({"unchecked", "deprecation"})
public abstract class JsonVal {
  public JsonVal() {
  }
  private static final dafny.TypeDescriptor<JsonVal> _TYPE = dafny.TypeDescriptor.<JsonVal>referenceWithInitializer(JsonVal.class, () -> JsonVal.Default());
  public static dafny.TypeDescriptor<JsonVal> _typeDescriptor() {
    return (dafny.TypeDescriptor<JsonVal>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final JsonVal theDefault = JsonVal.create_JNull();
  public static JsonVal Default() {
    return theDefault;
  }
  public static JsonVal create_JNull() {
    return new JsonVal_JNull();
  }
  public static JsonVal create_JBool(boolean b) {
    return new JsonVal_JBool(b);
  }
  public static JsonVal create_JInt(java.math.BigInteger n) {
    return new JsonVal_JInt(n);
  }
  public static JsonVal create_JStr(dafny.DafnySequence<? extends dafny.CodePoint> s) {
    return new JsonVal_JStr(s);
  }
  public static JsonVal create_JArr(dafny.DafnySequence<? extends JsonVal> items) {
    return new JsonVal_JArr(items);
  }
  public static JsonVal create_JObj(dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, JsonVal>> fields) {
    return new JsonVal_JObj(fields);
  }
  public boolean is_JNull() { return this instanceof JsonVal_JNull; }
  public boolean is_JBool() { return this instanceof JsonVal_JBool; }
  public boolean is_JInt() { return this instanceof JsonVal_JInt; }
  public boolean is_JStr() { return this instanceof JsonVal_JStr; }
  public boolean is_JArr() { return this instanceof JsonVal_JArr; }
  public boolean is_JObj() { return this instanceof JsonVal_JObj; }
  public boolean dtor_b() {
    JsonVal d = this;
    return ((JsonVal_JBool)d)._b;
  }
  public java.math.BigInteger dtor_n() {
    JsonVal d = this;
    return ((JsonVal_JInt)d)._n;
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_s() {
    JsonVal d = this;
    return ((JsonVal_JStr)d)._s;
  }
  public dafny.DafnySequence<? extends JsonVal> dtor_items() {
    JsonVal d = this;
    return ((JsonVal_JArr)d)._items;
  }
  public dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, JsonVal>> dtor_fields() {
    JsonVal d = this;
    return ((JsonVal_JObj)d)._fields;
  }
}
