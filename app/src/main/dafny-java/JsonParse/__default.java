// Class __default
// Dafny class __default compiled into Java
package JsonParse;

@SuppressWarnings({"unchecked", "deprecation"})
public class __default {
  public __default() {
  }
  public static boolean IsDigit(int c) {
    return (('0') <= (c)) && ((c) <= ('9'));
  }
  public static boolean IsHex(int c) {
    return ((__default.IsDigit(c)) || ((('a') <= (c)) && ((c) <= ('f')))) || ((('A') <= (c)) && ((c) <= ('F')));
  }
  public static java.math.BigInteger HexValue(int c) {
    if (__default.IsDigit(c)) {
      return __default.DigitValue(c);
    } else if ((('a') <= (c)) && ((c) <= ('f'))) {
      return (java.math.BigInteger.valueOf(10L)).add((java.math.BigInteger.valueOf(c)).subtract(java.math.BigInteger.valueOf('a')));
    } else {
      return (java.math.BigInteger.valueOf(10L)).add((java.math.BigInteger.valueOf(c)).subtract(java.math.BigInteger.valueOf('A')));
    }
  }
  public static int HexChar(int a, int b, int c, int d)
  {
    java.math.BigInteger _0_n = ((((((__default.HexValue(a)).multiply(java.math.BigInteger.valueOf(16L))).add(__default.HexValue(b))).multiply(java.math.BigInteger.valueOf(16L))).add(__default.HexValue(c))).multiply(java.math.BigInteger.valueOf(16L))).add(__default.HexValue(d));
    if ((((_0_n).signum() != -1) && ((_0_n).compareTo(java.math.BigInteger.valueOf(55296L)) < 0)) || (((java.math.BigInteger.valueOf(57343L)).compareTo(_0_n) < 0) && ((_0_n).compareTo(java.math.BigInteger.valueOf(65536L)) < 0))) {
      return (int)dafny.Helpers.toInt((_0_n));
    } else {
      return '?';
    }
  }
  public static java.math.BigInteger DigitValue(int c) {
    return (java.math.BigInteger.valueOf(c)).subtract(java.math.BigInteger.valueOf('0'));
  }
  public static boolean IsWs(int c) {
    return ((((c) == (' ')) || ((c) == ('\n'))) || ((c) == ('\r'))) || ((c) == ('\t'));
  }
  public static java.math.BigInteger SkipWs(dafny.DafnySequence<? extends dafny.CodePoint> s, java.math.BigInteger i)
  {
    TAIL_CALL_START: while (true) {
      if (((i).compareTo(java.math.BigInteger.valueOf((s).length())) < 0) && (__default.IsWs(((dafny.CodePoint)((s).select(dafny.Helpers.toInt((i))))).value()))) {
        dafny.DafnySequence<? extends dafny.CodePoint> _in0 = s;
        java.math.BigInteger _in1 = (i).add(java.math.BigInteger.ONE);
        s = _in0;
        i = _in1;
        continue TAIL_CALL_START;
      } else {
        return i;
      }
    }
  }
  public static dafny.Tuple2<java.math.BigInteger, java.math.BigInteger> ParseNatDigits(dafny.DafnySequence<? extends dafny.CodePoint> s, java.math.BigInteger i, java.math.BigInteger acc)
  {
    TAIL_CALL_START: while (true) {
      if (((i).compareTo(java.math.BigInteger.valueOf((s).length())) < 0) && (__default.IsDigit(((dafny.CodePoint)((s).select(dafny.Helpers.toInt((i))))).value()))) {
        dafny.DafnySequence<? extends dafny.CodePoint> _in0 = s;
        java.math.BigInteger _in1 = (i).add(java.math.BigInteger.ONE);
        java.math.BigInteger _in2 = ((acc).multiply(java.math.BigInteger.valueOf(10L))).add(__default.DigitValue(((dafny.CodePoint)((s).select(dafny.Helpers.toInt((i))))).value()));
        s = _in0;
        i = _in1;
        acc = _in2;
        continue TAIL_CALL_START;
      } else {
        return dafny.Tuple2.<java.math.BigInteger, java.math.BigInteger>create(acc, i);
      }
    }
  }
  public static dafny.Tuple3<Boolean, dafny.DafnySequence<? extends dafny.CodePoint>, java.math.BigInteger> ParseStringChars(dafny.DafnySequence<? extends dafny.CodePoint> s, java.math.BigInteger i, dafny.DafnySequence<? extends dafny.CodePoint> acc)
  {
    TAIL_CALL_START: while (true) {
      if ((i).compareTo(java.math.BigInteger.valueOf((s).length())) >= 0) {
        return dafny.Tuple3.<Boolean, dafny.DafnySequence<? extends dafny.CodePoint>, java.math.BigInteger>create(false, acc, i);
      } else if ((((dafny.CodePoint)((s).select(dafny.Helpers.toInt((i))))).value()) == ('"')) {
        return dafny.Tuple3.<Boolean, dafny.DafnySequence<? extends dafny.CodePoint>, java.math.BigInteger>create(true, acc, (i).add(java.math.BigInteger.ONE));
      } else if ((((dafny.CodePoint)((s).select(dafny.Helpers.toInt((i))))).value()) == ('\\')) {
        if (((i).add(java.math.BigInteger.ONE)).compareTo(java.math.BigInteger.valueOf((s).length())) >= 0) {
          return dafny.Tuple3.<Boolean, dafny.DafnySequence<? extends dafny.CodePoint>, java.math.BigInteger>create(false, acc, i);
        } else {
          int _0_c = ((dafny.CodePoint)((s).select(dafny.Helpers.toInt(((i).add(java.math.BigInteger.ONE)))))).value();
          int _1_decoded = (((_0_c) == ('"')) ? ('"') : ((((_0_c) == ('\\')) ? ('\\') : ((((_0_c) == ('/')) ? ('/') : ((((_0_c) == ('n')) ? ('\n') : ((((_0_c) == ('r')) ? ('\r') : ((((_0_c) == ('t')) ? ('\t') : (_0_c))))))))))));
          if (((((((_0_c) == ('"')) || ((_0_c) == ('\\'))) || ((_0_c) == ('/'))) || ((_0_c) == ('n'))) || ((_0_c) == ('r'))) || ((_0_c) == ('t'))) {
            dafny.DafnySequence<? extends dafny.CodePoint> _in0 = s;
            java.math.BigInteger _in1 = (i).add(java.math.BigInteger.valueOf(2L));
            dafny.DafnySequence<? extends dafny.CodePoint> _in2 = dafny.DafnySequence.<dafny.CodePoint>concatenate(acc, dafny.DafnySequence.<dafny.CodePoint> of(dafny.TypeDescriptor.UNICODE_CHAR, dafny.CodePoint.valueOf(_1_decoded)));
            s = _in0;
            i = _in1;
            acc = _in2;
            continue TAIL_CALL_START;
          } else if (((((((_0_c) == ('u')) && (((i).add(java.math.BigInteger.valueOf(5L))).compareTo(java.math.BigInteger.valueOf((s).length())) < 0)) && (__default.IsHex(((dafny.CodePoint)((s).select(dafny.Helpers.toInt(((i).add(java.math.BigInteger.valueOf(2L))))))).value()))) && (__default.IsHex(((dafny.CodePoint)((s).select(dafny.Helpers.toInt(((i).add(java.math.BigInteger.valueOf(3L))))))).value()))) && (__default.IsHex(((dafny.CodePoint)((s).select(dafny.Helpers.toInt(((i).add(java.math.BigInteger.valueOf(4L))))))).value()))) && (__default.IsHex(((dafny.CodePoint)((s).select(dafny.Helpers.toInt(((i).add(java.math.BigInteger.valueOf(5L))))))).value()))) {
            dafny.DafnySequence<? extends dafny.CodePoint> _in3 = s;
            java.math.BigInteger _in4 = (i).add(java.math.BigInteger.valueOf(6L));
            dafny.DafnySequence<? extends dafny.CodePoint> _in5 = dafny.DafnySequence.<dafny.CodePoint>concatenate(acc, dafny.DafnySequence.<dafny.CodePoint> of(dafny.TypeDescriptor.UNICODE_CHAR, dafny.CodePoint.valueOf(__default.HexChar(((dafny.CodePoint)((s).select(dafny.Helpers.toInt(((i).add(java.math.BigInteger.valueOf(2L))))))).value(), ((dafny.CodePoint)((s).select(dafny.Helpers.toInt(((i).add(java.math.BigInteger.valueOf(3L))))))).value(), ((dafny.CodePoint)((s).select(dafny.Helpers.toInt(((i).add(java.math.BigInteger.valueOf(4L))))))).value(), ((dafny.CodePoint)((s).select(dafny.Helpers.toInt(((i).add(java.math.BigInteger.valueOf(5L))))))).value()))));
            s = _in3;
            i = _in4;
            acc = _in5;
            continue TAIL_CALL_START;
          } else {
            return dafny.Tuple3.<Boolean, dafny.DafnySequence<? extends dafny.CodePoint>, java.math.BigInteger>create(false, acc, i);
          }
        }
      } else {
        dafny.DafnySequence<? extends dafny.CodePoint> _in6 = s;
        java.math.BigInteger _in7 = (i).add(java.math.BigInteger.ONE);
        dafny.DafnySequence<? extends dafny.CodePoint> _in8 = dafny.DafnySequence.<dafny.CodePoint>concatenate(acc, dafny.DafnySequence.<dafny.CodePoint> of(dafny.TypeDescriptor.UNICODE_CHAR, dafny.CodePoint.valueOf(((dafny.CodePoint)((s).select(dafny.Helpers.toInt((i))))).value())));
        s = _in6;
        i = _in7;
        acc = _in8;
        continue TAIL_CALL_START;
      }
    }
  }
  public static dafny.Tuple3<Boolean, dafny.DafnySequence<? extends dafny.CodePoint>, java.math.BigInteger> ParseString(dafny.DafnySequence<? extends dafny.CodePoint> s, java.math.BigInteger i)
  {
    if (((i).compareTo(java.math.BigInteger.valueOf((s).length())) < 0) && ((((dafny.CodePoint)((s).select(dafny.Helpers.toInt((i))))).value()) == ('"'))) {
      return __default.ParseStringChars(s, (i).add(java.math.BigInteger.ONE), dafny.DafnySequence.asUnicodeString(""));
    } else {
      return dafny.Tuple3.<Boolean, dafny.DafnySequence<? extends dafny.CodePoint>, java.math.BigInteger>create(false, dafny.DafnySequence.asUnicodeString(""), i);
    }
  }
  public static boolean StartsWith(dafny.DafnySequence<? extends dafny.CodePoint> s, java.math.BigInteger i, dafny.DafnySequence<? extends dafny.CodePoint> lit)
  {
    return (((i).add(java.math.BigInteger.valueOf((lit).length()))).compareTo(java.math.BigInteger.valueOf((s).length())) <= 0) && (((s).subsequence(dafny.Helpers.toInt((i)), dafny.Helpers.toInt(((i).add(java.math.BigInteger.valueOf((lit).length())))))).equals(lit));
  }
  public static dafny.Tuple3<Boolean, Json.JsonVal, java.math.BigInteger> ParseValue(dafny.DafnySequence<? extends dafny.CodePoint> s, java.math.BigInteger i0, java.math.BigInteger fuel)
  {
    java.math.BigInteger _0_i = __default.SkipWs(s, i0);
    if (((_0_i).compareTo(java.math.BigInteger.valueOf((s).length())) >= 0) || ((fuel).signum() == 0)) {
      return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(false, Json.JsonVal.create_JNull(), i0);
    } else if (((((dafny.CodePoint)((s).select(dafny.Helpers.toInt((_0_i))))).value()) == ('n')) && (__default.StartsWith(s, _0_i, dafny.DafnySequence.asUnicodeString("null")))) {
      return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(true, Json.JsonVal.create_JNull(), (_0_i).add(java.math.BigInteger.valueOf(4L)));
    } else if (((((dafny.CodePoint)((s).select(dafny.Helpers.toInt((_0_i))))).value()) == ('t')) && (__default.StartsWith(s, _0_i, dafny.DafnySequence.asUnicodeString("true")))) {
      return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(true, Json.JsonVal.create_JBool(true), (_0_i).add(java.math.BigInteger.valueOf(4L)));
    } else if (((((dafny.CodePoint)((s).select(dafny.Helpers.toInt((_0_i))))).value()) == ('f')) && (__default.StartsWith(s, _0_i, dafny.DafnySequence.asUnicodeString("false")))) {
      return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(true, Json.JsonVal.create_JBool(false), (_0_i).add(java.math.BigInteger.valueOf(5L)));
    } else if ((((dafny.CodePoint)((s).select(dafny.Helpers.toInt((_0_i))))).value()) == ('"')) {
      dafny.Tuple3<Boolean, dafny.DafnySequence<? extends dafny.CodePoint>, java.math.BigInteger> _1_parsed = __default.ParseString(s, _0_i);
      if ((_1_parsed).dtor__0()) {
        return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(true, Json.JsonVal.create_JStr((_1_parsed).dtor__1()), (_1_parsed).dtor__2());
      } else {
        return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(false, Json.JsonVal.create_JNull(), i0);
      }
    } else if (((((dafny.CodePoint)((s).select(dafny.Helpers.toInt((_0_i))))).value()) == ('-')) || (__default.IsDigit(((dafny.CodePoint)((s).select(dafny.Helpers.toInt((_0_i))))).value()))) {
      java.math.BigInteger _2_sign = (((((dafny.CodePoint)((s).select(dafny.Helpers.toInt((_0_i))))).value()) == ('-')) ? (java.math.BigInteger.valueOf(-1L)) : (java.math.BigInteger.ONE));
      java.math.BigInteger _3_start = (((((dafny.CodePoint)((s).select(dafny.Helpers.toInt((_0_i))))).value()) == ('-')) ? ((_0_i).add(java.math.BigInteger.ONE)) : (_0_i));
      if (((_3_start).compareTo(java.math.BigInteger.valueOf((s).length())) >= 0) || (!(__default.IsDigit(((dafny.CodePoint)((s).select(dafny.Helpers.toInt((_3_start))))).value())))) {
        return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(false, Json.JsonVal.create_JNull(), i0);
      } else {
        dafny.Tuple2<java.math.BigInteger, java.math.BigInteger> _4_digits = __default.ParseNatDigits(s, _3_start, java.math.BigInteger.ZERO);
        if (java.util.Objects.equals((_4_digits).dtor__1(), _3_start)) {
          return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(false, Json.JsonVal.create_JNull(), i0);
        } else {
          return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(true, Json.JsonVal.create_JInt((_2_sign).multiply((_4_digits).dtor__0())), (_4_digits).dtor__1());
        }
      }
    } else if ((((dafny.CodePoint)((s).select(dafny.Helpers.toInt((_0_i))))).value()) == ('[')) {
      dafny.Tuple3<Boolean, Json.JsonVal, java.math.BigInteger> _5_parsed = __default.ParseArray(s, (_0_i).add(java.math.BigInteger.ONE), (fuel).subtract(java.math.BigInteger.ONE), dafny.DafnySequence.<Json.JsonVal> empty(Json.JsonVal._typeDescriptor()));
      if (((_5_parsed).dtor__0()) && (((_5_parsed).dtor__2()).compareTo(i0) > 0)) {
        return _5_parsed;
      } else {
        return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(false, Json.JsonVal.create_JNull(), i0);
      }
    } else if ((((dafny.CodePoint)((s).select(dafny.Helpers.toInt((_0_i))))).value()) == ('{')) {
      dafny.Tuple3<Boolean, Json.JsonVal, java.math.BigInteger> _6_parsed = __default.ParseObject(s, (_0_i).add(java.math.BigInteger.ONE), (fuel).subtract(java.math.BigInteger.ONE), dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> empty(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor())));
      if (((_6_parsed).dtor__0()) && (((_6_parsed).dtor__2()).compareTo(i0) > 0)) {
        return _6_parsed;
      } else {
        return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(false, Json.JsonVal.create_JNull(), i0);
      }
    } else {
      return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(false, Json.JsonVal.create_JNull(), i0);
    }
  }
  public static dafny.Tuple3<Boolean, Json.JsonVal, java.math.BigInteger> ParseArray(dafny.DafnySequence<? extends dafny.CodePoint> s, java.math.BigInteger i0, java.math.BigInteger fuel, dafny.DafnySequence<? extends Json.JsonVal> acc)
  {
    java.math.BigInteger _0_i = __default.SkipWs(s, i0);
    if ((_0_i).compareTo(java.math.BigInteger.valueOf((s).length())) >= 0) {
      return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(false, Json.JsonVal.create_JNull(), i0);
    } else if ((((dafny.CodePoint)((s).select(dafny.Helpers.toInt((_0_i))))).value()) == (']')) {
      return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(true, Json.JsonVal.create_JArr(acc), (_0_i).add(java.math.BigInteger.ONE));
    } else {
      dafny.Tuple3<Boolean, Json.JsonVal, java.math.BigInteger> _1_parsed = __default.ParseValue(s, _0_i, fuel);
      if ((!((_1_parsed).dtor__0())) || (((_1_parsed).dtor__2()).compareTo(_0_i) <= 0)) {
        return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(false, Json.JsonVal.create_JNull(), i0);
      } else {
        java.math.BigInteger _2_j = __default.SkipWs(s, (_1_parsed).dtor__2());
        if (((_2_j).compareTo(java.math.BigInteger.valueOf((s).length())) < 0) && ((((dafny.CodePoint)((s).select(dafny.Helpers.toInt((_2_j))))).value()) == (','))) {
          if (((_2_j).add(java.math.BigInteger.ONE)).compareTo(java.math.BigInteger.valueOf((s).length())) <= 0) {
            return __default.ParseArray(s, (_2_j).add(java.math.BigInteger.ONE), fuel, dafny.DafnySequence.<Json.JsonVal>concatenate(acc, dafny.DafnySequence.<Json.JsonVal> of(Json.JsonVal._typeDescriptor(), (_1_parsed).dtor__1())));
          } else {
            return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(false, Json.JsonVal.create_JNull(), i0);
          }
        } else if (((_2_j).compareTo(java.math.BigInteger.valueOf((s).length())) < 0) && ((((dafny.CodePoint)((s).select(dafny.Helpers.toInt((_2_j))))).value()) == (']'))) {
          return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(true, Json.JsonVal.create_JArr(dafny.DafnySequence.<Json.JsonVal>concatenate(acc, dafny.DafnySequence.<Json.JsonVal> of(Json.JsonVal._typeDescriptor(), (_1_parsed).dtor__1()))), (_2_j).add(java.math.BigInteger.ONE));
        } else {
          return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(false, Json.JsonVal.create_JNull(), i0);
        }
      }
    }
  }
  public static dafny.Tuple3<Boolean, Json.JsonVal, java.math.BigInteger> ParseObject(dafny.DafnySequence<? extends dafny.CodePoint> s, java.math.BigInteger i0, java.math.BigInteger fuel, dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> acc)
  {
    java.math.BigInteger _0_i = __default.SkipWs(s, i0);
    if ((_0_i).compareTo(java.math.BigInteger.valueOf((s).length())) >= 0) {
      return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(false, Json.JsonVal.create_JNull(), i0);
    } else if ((((dafny.CodePoint)((s).select(dafny.Helpers.toInt((_0_i))))).value()) == ('}')) {
      return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(true, Json.JsonVal.create_JObj(acc), (_0_i).add(java.math.BigInteger.ONE));
    } else {
      dafny.Tuple3<Boolean, dafny.DafnySequence<? extends dafny.CodePoint>, java.math.BigInteger> _1_key = __default.ParseString(s, _0_i);
      if (!((_1_key).dtor__0())) {
        return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(false, Json.JsonVal.create_JNull(), i0);
      } else {
        java.math.BigInteger _2_colon = __default.SkipWs(s, (_1_key).dtor__2());
        if (((_2_colon).compareTo(java.math.BigInteger.valueOf((s).length())) >= 0) || ((((dafny.CodePoint)((s).select(dafny.Helpers.toInt((_2_colon))))).value()) != (':'))) {
          return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(false, Json.JsonVal.create_JNull(), i0);
        } else {
          dafny.Tuple3<Boolean, Json.JsonVal, java.math.BigInteger> _3_parsed = __default.ParseValue(s, (_2_colon).add(java.math.BigInteger.ONE), fuel);
          if ((!((_3_parsed).dtor__0())) || (((_3_parsed).dtor__2()).compareTo((_2_colon).add(java.math.BigInteger.ONE)) <= 0)) {
            return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(false, Json.JsonVal.create_JNull(), i0);
          } else {
            java.math.BigInteger _4_j = __default.SkipWs(s, (_3_parsed).dtor__2());
            if ((((_4_j).compareTo(java.math.BigInteger.valueOf((s).length())) < 0) && ((((dafny.CodePoint)((s).select(dafny.Helpers.toInt((_4_j))))).value()) == (','))) && (((_4_j).add(java.math.BigInteger.ONE)).compareTo(java.math.BigInteger.valueOf((s).length())) <= 0)) {
              return __default.ParseObject(s, (_4_j).add(java.math.BigInteger.ONE), fuel, dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>>concatenate(acc, dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create((_1_key).dtor__1(), (_3_parsed).dtor__1()))));
            } else if (((_4_j).compareTo(java.math.BigInteger.valueOf((s).length())) < 0) && ((((dafny.CodePoint)((s).select(dafny.Helpers.toInt((_4_j))))).value()) == ('}'))) {
              return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(true, Json.JsonVal.create_JObj(dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>>concatenate(acc, dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create((_1_key).dtor__1(), (_3_parsed).dtor__1())))), (_4_j).add(java.math.BigInteger.ONE));
            } else {
              return dafny.Tuple3.<Boolean, Json.JsonVal, java.math.BigInteger>create(false, Json.JsonVal.create_JNull(), i0);
            }
          }
        }
      }
    }
  }
  public static dafny.Tuple2<Boolean, Json.JsonVal> ParseJson(dafny.DafnySequence<? extends dafny.CodePoint> s) {
    dafny.Tuple3<Boolean, Json.JsonVal, java.math.BigInteger> _0_parsed = __default.ParseValue(s, java.math.BigInteger.ZERO, java.math.BigInteger.valueOf(64L));
    if (!((_0_parsed).dtor__0())) {
      return dafny.Tuple2.<Boolean, Json.JsonVal>create(false, Json.JsonVal.create_JNull());
    } else {
      java.math.BigInteger _1_j = __default.SkipWs(s, (_0_parsed).dtor__2());
      if (java.util.Objects.equals(_1_j, java.math.BigInteger.valueOf((s).length()))) {
        return dafny.Tuple2.<Boolean, Json.JsonVal>create(true, (_0_parsed).dtor__1());
      } else {
        return dafny.Tuple2.<Boolean, Json.JsonVal>create(false, Json.JsonVal.create_JNull());
      }
    }
  }
  public static Json.JsonVal Field(dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> fields, dafny.DafnySequence<? extends dafny.CodePoint> key)
  {
    TAIL_CALL_START: while (true) {
      if ((java.math.BigInteger.valueOf((fields).length())).signum() == 0) {
        return Json.JsonVal.create_JNull();
      } else if (((((dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>)(java.lang.Object)((fields).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor__0()).equals(key)) {
        return (((dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>)(java.lang.Object)((fields).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor__1();
      } else {
        dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> _in0 = (fields).drop(java.math.BigInteger.ONE);
        dafny.DafnySequence<? extends dafny.CodePoint> _in1 = key;
        fields = _in0;
        key = _in1;
        continue TAIL_CALL_START;
      }
    }
  }
  public static boolean HasField(dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> fields, dafny.DafnySequence<? extends dafny.CodePoint> key)
  {
    return ((java.math.BigInteger.valueOf((fields).length())).signum() == 1) && ((((((dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>)(java.lang.Object)((fields).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor__0()).equals(key)) || (__default.HasField((fields).drop(java.math.BigInteger.ONE), key)));
  }
  @Override
  public java.lang.String toString() {
    return "JsonParse._default";
  }
}
