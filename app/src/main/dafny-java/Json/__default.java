// Class __default
// Dafny class __default compiled into Java
package Json;

@SuppressWarnings({"unchecked", "deprecation"})
public class __default {
  public __default() {
  }
  public static dafny.DafnySequence<? extends dafny.CodePoint> EscapeChar(int c) {
    if ((c) == ('"')) {
      return dafny.DafnySequence.asUnicodeString("\\\"");
    } else if ((c) == ('\\')) {
      return dafny.DafnySequence.asUnicodeString("\\\\");
    } else if ((c) == ('\n')) {
      return dafny.DafnySequence.asUnicodeString("\\n");
    } else if ((c) == ('\r')) {
      return dafny.DafnySequence.asUnicodeString("\\r");
    } else if ((c) == ('\t')) {
      return dafny.DafnySequence.asUnicodeString("\\t");
    } else {
      return dafny.DafnySequence.<dafny.CodePoint> of(dafny.TypeDescriptor.UNICODE_CHAR, dafny.CodePoint.valueOf(c));
    }
  }
  public static dafny.DafnySequence<? extends dafny.CodePoint> Escape(dafny.DafnySequence<? extends dafny.CodePoint> s) {
    dafny.DafnySequence<? extends dafny.CodePoint> _0___accumulator = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
    TAIL_CALL_START: while (true) {
      if ((java.math.BigInteger.valueOf((s).length())).signum() == 0) {
        return dafny.DafnySequence.<dafny.CodePoint>concatenate(_0___accumulator, dafny.DafnySequence.asUnicodeString(""));
      } else {
        _0___accumulator = dafny.DafnySequence.<dafny.CodePoint>concatenate(_0___accumulator, __default.EscapeChar(((dafny.CodePoint)((s).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO))))).value()));
        dafny.DafnySequence<? extends dafny.CodePoint> _in0 = (s).drop(java.math.BigInteger.ONE);
        s = _in0;
        continue TAIL_CALL_START;
      }
    }
  }
  public static dafny.DafnySequence<? extends dafny.CodePoint> Quote(dafny.DafnySequence<? extends dafny.CodePoint> s) {
    return dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("\""), __default.Escape(s)), dafny.DafnySequence.asUnicodeString("\""));
  }
  public static dafny.DafnySequence<? extends dafny.CodePoint> IntToJson(java.math.BigInteger n) {
    if ((n).signum() == -1) {
      return dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("-"), Format.__default.NatToString((java.math.BigInteger.ZERO).subtract(n)));
    } else {
      return Format.__default.NatToString(n);
    }
  }
  public static dafny.DafnySequence<? extends dafny.CodePoint> Serialize(JsonVal v) {
    JsonVal _source0 = v;
    if (_source0.is_JNull()) {
      return dafny.DafnySequence.asUnicodeString("null");
    } else if (_source0.is_JBool()) {
      boolean _0___mcc_h0 = ((Json.JsonVal_JBool)_source0)._b;
      boolean _1_b = _0___mcc_h0;
      if (_1_b) {
        return dafny.DafnySequence.asUnicodeString("true");
      } else {
        return dafny.DafnySequence.asUnicodeString("false");
      }
    } else if (_source0.is_JInt()) {
      java.math.BigInteger _2___mcc_h1 = ((Json.JsonVal_JInt)_source0)._n;
      java.math.BigInteger _3_n = _2___mcc_h1;
      return __default.IntToJson(_3_n);
    } else if (_source0.is_JStr()) {
      dafny.DafnySequence<? extends dafny.CodePoint> _4___mcc_h2 = ((Json.JsonVal_JStr)_source0)._s;
      dafny.DafnySequence<? extends dafny.CodePoint> _5_s = _4___mcc_h2;
      return __default.Quote(_5_s);
    } else if (_source0.is_JArr()) {
      dafny.DafnySequence<? extends JsonVal> _6___mcc_h3 = ((Json.JsonVal_JArr)_source0)._items;
      dafny.DafnySequence<? extends JsonVal> _7_items = _6___mcc_h3;
      return dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("["), __default.SerializeSeq(_7_items)), dafny.DafnySequence.asUnicodeString("]"));
    } else {
      dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, JsonVal>> _8___mcc_h4 = ((Json.JsonVal_JObj)_source0)._fields;
      dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, JsonVal>> _9_fields = _8___mcc_h4;
      return dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.asUnicodeString("{"), __default.SerializeFields(_9_fields)), dafny.DafnySequence.asUnicodeString("}"));
    }
  }
  public static dafny.DafnySequence<? extends dafny.CodePoint> SerializeSeq(dafny.DafnySequence<? extends JsonVal> items) {
    if ((java.math.BigInteger.valueOf((items).length())).signum() == 0) {
      return dafny.DafnySequence.asUnicodeString("");
    } else if (java.util.Objects.equals(java.math.BigInteger.valueOf((items).length()), java.math.BigInteger.ONE)) {
      return __default.Serialize(((JsonVal)(java.lang.Object)((items).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO))))));
    } else {
      return dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(__default.Serialize(((JsonVal)(java.lang.Object)((items).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))), dafny.DafnySequence.asUnicodeString(",")), __default.SerializeSeq((items).drop(java.math.BigInteger.ONE)));
    }
  }
  public static dafny.DafnySequence<? extends dafny.CodePoint> SerializeField(dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, JsonVal> field) {
    return dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(__default.Quote((field).dtor__0()), dafny.DafnySequence.asUnicodeString(":")), __default.Serialize((field).dtor__1()));
  }
  public static dafny.DafnySequence<? extends dafny.CodePoint> SerializeFields(dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, JsonVal>> fields) {
    if ((java.math.BigInteger.valueOf((fields).length())).signum() == 0) {
      return dafny.DafnySequence.asUnicodeString("");
    } else if (java.util.Objects.equals(java.math.BigInteger.valueOf((fields).length()), java.math.BigInteger.ONE)) {
      return __default.SerializeField(((dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, JsonVal>)(java.lang.Object)((fields).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO))))));
    } else {
      return dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint>concatenate(__default.SerializeField(((dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, JsonVal>)(java.lang.Object)((fields).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))), dafny.DafnySequence.asUnicodeString(",")), __default.SerializeFields((fields).drop(java.math.BigInteger.ONE)));
    }
  }
  public static JsonVal StringsJson(dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> values) {
    if ((java.math.BigInteger.valueOf((values).length())).signum() == 0) {
      return JsonVal.create_JArr(dafny.DafnySequence.<JsonVal> empty(JsonVal._typeDescriptor()));
    } else {
      JsonVal _0_rest = __default.StringsJson((values).drop(java.math.BigInteger.ONE));
      return JsonVal.create_JArr(dafny.DafnySequence.<JsonVal>concatenate(dafny.DafnySequence.<JsonVal> of(JsonVal._typeDescriptor(), JsonVal.create_JStr(((dafny.DafnySequence<? extends dafny.CodePoint>)(java.lang.Object)((values).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO))))))), (_0_rest).dtor_items()));
    }
  }
  @Override
  public java.lang.String toString() {
    return "Json._default";
  }
}
