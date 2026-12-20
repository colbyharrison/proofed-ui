// Class __default
// Dafny class __default compiled into Java
package Checker;

@SuppressWarnings({"unchecked", "deprecation"})
public class __default {
  public __default() {
  }
  public static CheckResult Accept() {
    return CheckResult.create(true, dafny.DafnySequence.asUnicodeString(""));
  }
  public static CheckResult Reject(dafny.DafnySequence<? extends dafny.CodePoint> reason) {
    return CheckResult.create(false, reason);
  }
  public static dafny.Tuple2<Boolean, java.math.BigInteger> AsInt(Json.JsonVal v) {
    if ((v).is_JInt()) {
      return dafny.Tuple2.<Boolean, java.math.BigInteger>create(true, (v).dtor_n());
    } else {
      return dafny.Tuple2.<Boolean, java.math.BigInteger>create(false, java.math.BigInteger.ZERO);
    }
  }
  public static dafny.Tuple2<Boolean, dafny.DafnySequence<? extends dafny.CodePoint>> AsString(Json.JsonVal v) {
    if ((v).is_JStr()) {
      return dafny.Tuple2.<Boolean, dafny.DafnySequence<? extends dafny.CodePoint>>create(true, (v).dtor_s());
    } else {
      return dafny.Tuple2.<Boolean, dafny.DafnySequence<? extends dafny.CodePoint>>create(false, dafny.DafnySequence.asUnicodeString(""));
    }
  }
  public static Json.JsonVal PropValue(dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> props, dafny.DafnySequence<? extends dafny.CodePoint> key)
  {
    TAIL_CALL_START: while (true) {
      if ((java.math.BigInteger.valueOf((props).length())).signum() == 0) {
        return Json.JsonVal.create_JNull();
      } else if (((((dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>)(java.lang.Object)((props).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor__0()).equals(key)) {
        return (((dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>)(java.lang.Object)((props).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor__1();
      } else {
        dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> _in0 = (props).drop(java.math.BigInteger.ONE);
        dafny.DafnySequence<? extends dafny.CodePoint> _in1 = key;
        props = _in0;
        key = _in1;
        continue TAIL_CALL_START;
      }
    }
  }
  public static dafny.Tuple2<Boolean, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>>> StringsFrom(Json.JsonVal v) {
    if ((v).is_JNull()) {
      return dafny.Tuple2.<Boolean, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>>>create(true, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)));
    } else if (!((v).is_JArr())) {
      return dafny.Tuple2.<Boolean, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>>>create(false, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)));
    } else {
      return __default.StringsFromSeq((v).dtor_items());
    }
  }
  public static dafny.Tuple2<Boolean, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>>> StringsFromSeq(dafny.DafnySequence<? extends Json.JsonVal> items) {
    if ((java.math.BigInteger.valueOf((items).length())).signum() == 0) {
      return dafny.Tuple2.<Boolean, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>>>create(true, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)));
    } else if (!((((Json.JsonVal)(java.lang.Object)((items).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).is_JStr())) {
      return dafny.Tuple2.<Boolean, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>>>create(false, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)));
    } else {
      dafny.Tuple2<Boolean, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>>> _0_rest = __default.StringsFromSeq((items).drop(java.math.BigInteger.ONE));
      if ((_0_rest).dtor__0()) {
        return dafny.Tuple2.<Boolean, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>>>create(true, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), (((Json.JsonVal)(java.lang.Object)((items).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_s()), (_0_rest).dtor__1()));
      } else {
        return dafny.Tuple2.<Boolean, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>>>create(false, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)));
      }
    }
  }
  public static dafny.Tuple7<Boolean, java.math.BigInteger, java.math.BigInteger, java.math.BigInteger, Boolean, Boolean, Boolean> ParseActionIds(Json.JsonVal v) {
    if ((v).is_JNull()) {
      return dafny.Tuple7.<Boolean, java.math.BigInteger, java.math.BigInteger, java.math.BigInteger, Boolean, Boolean, Boolean>create(true, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, false, false, false);
    } else if (!((v).is_JObj())) {
      return dafny.Tuple7.<Boolean, java.math.BigInteger, java.math.BigInteger, java.math.BigInteger, Boolean, Boolean, Boolean>create(false, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, false, false, false);
    } else {
      Json.JsonVal _0_nameVal = JsonParse.__default.Field((v).dtor_fields(), dafny.DafnySequence.asUnicodeString("action"));
      Json.JsonVal _1_paramsVal = JsonParse.__default.Field((v).dtor_fields(), dafny.DafnySequence.asUnicodeString("params"));
      if ((!((_0_nameVal).is_JStr())) || (!(((_1_paramsVal).is_JObj()) || ((_1_paramsVal).is_JNull())))) {
        return dafny.Tuple7.<Boolean, java.math.BigInteger, java.math.BigInteger, java.math.BigInteger, Boolean, Boolean, Boolean>create(false, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, false, false, false);
      } else {
        dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> _2_params = (((_1_paramsVal).is_JObj()) ? ((_1_paramsVal).dtor_fields()) : (dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> empty(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()))));
        dafny.DafnySequence<? extends dafny.CodePoint> _3_name = (_0_nameVal).dtor_s();
        if ((_3_name).equals(dafny.DafnySequence.asUnicodeString("tap"))) {
          dafny.Tuple2<Boolean, java.math.BigInteger> _4_tap = __default.AsInt(JsonParse.__default.Field(_2_params, dafny.DafnySequence.asUnicodeString("tapId")));
          if ((_4_tap).dtor__0()) {
            return dafny.Tuple7.<Boolean, java.math.BigInteger, java.math.BigInteger, java.math.BigInteger, Boolean, Boolean, Boolean>create(true, (_4_tap).dtor__1(), java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, true, false, false);
          } else {
            return dafny.Tuple7.<Boolean, java.math.BigInteger, java.math.BigInteger, java.math.BigInteger, Boolean, Boolean, Boolean>create(false, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, false, false, false);
          }
        } else if ((_3_name).equals(dafny.DafnySequence.asUnicodeString("edit"))) {
          dafny.Tuple2<Boolean, java.math.BigInteger> _5_field = __default.AsInt(JsonParse.__default.Field(_2_params, dafny.DafnySequence.asUnicodeString("fieldId")));
          if ((_5_field).dtor__0()) {
            return dafny.Tuple7.<Boolean, java.math.BigInteger, java.math.BigInteger, java.math.BigInteger, Boolean, Boolean, Boolean>create(true, java.math.BigInteger.ZERO, (_5_field).dtor__1(), java.math.BigInteger.ZERO, false, true, false);
          } else {
            return dafny.Tuple7.<Boolean, java.math.BigInteger, java.math.BigInteger, java.math.BigInteger, Boolean, Boolean, Boolean>create(false, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, false, false, false);
          }
        } else if ((_3_name).equals(dafny.DafnySequence.asUnicodeString("slide"))) {
          dafny.Tuple2<Boolean, java.math.BigInteger> _6_slider = __default.AsInt(JsonParse.__default.Field(_2_params, dafny.DafnySequence.asUnicodeString("sliderId")));
          if ((_6_slider).dtor__0()) {
            return dafny.Tuple7.<Boolean, java.math.BigInteger, java.math.BigInteger, java.math.BigInteger, Boolean, Boolean, Boolean>create(true, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, (_6_slider).dtor__1(), false, false, true);
          } else {
            return dafny.Tuple7.<Boolean, java.math.BigInteger, java.math.BigInteger, java.math.BigInteger, Boolean, Boolean, Boolean>create(false, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, false, false, false);
          }
        } else {
          return dafny.Tuple7.<Boolean, java.math.BigInteger, java.math.BigInteger, java.math.BigInteger, Boolean, Boolean, Boolean>create(false, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, false, false, false);
        }
      }
    }
  }
  public static dafny.Tuple2<Boolean, Node> ParseNode(dafny.DafnySequence<? extends dafny.CodePoint> id, Json.JsonVal v)
  {
    if (!((v).is_JObj())) {
      return dafny.Tuple2.<Boolean, Node>create(false, Node.create(id, dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> empty(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor())), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)), java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, false, false, false));
    } else {
      Json.JsonVal _0_propsVal = JsonParse.__default.Field((v).dtor_fields(), dafny.DafnySequence.asUnicodeString("props"));
      dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> _1_props = (((_0_propsVal).is_JObj()) ? ((_0_propsVal).dtor_fields()) : (dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> empty(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()))));
      dafny.Tuple2<Boolean, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>>> _2_children = __default.StringsFrom(((JsonParse.__default.HasField((v).dtor_fields(), dafny.DafnySequence.asUnicodeString("children"))) ? (JsonParse.__default.Field((v).dtor_fields(), dafny.DafnySequence.asUnicodeString("children"))) : (Json.JsonVal.create_JArr(dafny.DafnySequence.<Json.JsonVal> empty(Json.JsonVal._typeDescriptor())))));
      Json.JsonVal _3_onVal = ((JsonParse.__default.HasField((v).dtor_fields(), dafny.DafnySequence.asUnicodeString("on"))) ? (JsonParse.__default.Field((v).dtor_fields(), dafny.DafnySequence.asUnicodeString("on"))) : (Json.JsonVal.create_JNull()));
      if (((!((_2_children).dtor__0())) || (!(((_0_propsVal).is_JObj()) || ((_0_propsVal).is_JNull())))) || (!(((_3_onVal).is_JObj()) || ((_3_onVal).is_JNull())))) {
        return dafny.Tuple2.<Boolean, Node>create(false, Node.create(id, dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> empty(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor())), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)), java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, false, false, false));
      } else {
        Json.JsonVal _4_press = (((_3_onVal).is_JObj()) ? (JsonParse.__default.Field((_3_onVal).dtor_fields(), dafny.DafnySequence.asUnicodeString("press"))) : (Json.JsonVal.create_JNull()));
        Json.JsonVal _5_change = (((_3_onVal).is_JObj()) ? (JsonParse.__default.Field((_3_onVal).dtor_fields(), dafny.DafnySequence.asUnicodeString("change"))) : (Json.JsonVal.create_JNull()));
        dafny.Tuple7<Boolean, java.math.BigInteger, java.math.BigInteger, java.math.BigInteger, Boolean, Boolean, Boolean> _6_pressIds = __default.ParseActionIds(_4_press);
        dafny.Tuple7<Boolean, java.math.BigInteger, java.math.BigInteger, java.math.BigInteger, Boolean, Boolean, Boolean> _7_changeIds = __default.ParseActionIds(_5_change);
        if ((!((_6_pressIds).dtor__0())) || (!((_7_changeIds).dtor__0()))) {
          return dafny.Tuple2.<Boolean, Node>create(false, Node.create(id, dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> empty(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor())), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)), java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, false, false, false));
        } else {
          return dafny.Tuple2.<Boolean, Node>create(true, Node.create(id, _1_props, (_2_children).dtor__1(), (_6_pressIds).dtor__1(), (_7_changeIds).dtor__2(), (_7_changeIds).dtor__3(), (_6_pressIds).dtor__4(), (_7_changeIds).dtor__5(), (_7_changeIds).dtor__6()));
        }
      }
    }
  }
  public static dafny.Tuple2<Boolean, dafny.DafnySequence<? extends Node>> ParseNodes(dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> fields) {
    if ((java.math.BigInteger.valueOf((fields).length())).signum() == 0) {
      return dafny.Tuple2.<Boolean, dafny.DafnySequence<? extends Node>>create(true, dafny.DafnySequence.<Node> empty(Node._typeDescriptor()));
    } else {
      dafny.Tuple2<Boolean, Node> _0_node = __default.ParseNode((((dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>)(java.lang.Object)((fields).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor__0(), (((dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>)(java.lang.Object)((fields).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor__1());
      if (!((_0_node).dtor__0())) {
        return dafny.Tuple2.<Boolean, dafny.DafnySequence<? extends Node>>create(false, dafny.DafnySequence.<Node> empty(Node._typeDescriptor()));
      } else {
        dafny.Tuple2<Boolean, dafny.DafnySequence<? extends Node>> _1_rest = __default.ParseNodes((fields).drop(java.math.BigInteger.ONE));
        if ((_1_rest).dtor__0()) {
          return dafny.Tuple2.<Boolean, dafny.DafnySequence<? extends Node>>create(true, dafny.DafnySequence.<Node>concatenate(dafny.DafnySequence.<Node> of(Node._typeDescriptor(), (_0_node).dtor__1()), (_1_rest).dtor__1()));
        } else {
          return dafny.Tuple2.<Boolean, dafny.DafnySequence<? extends Node>>create(false, dafny.DafnySequence.<Node> empty(Node._typeDescriptor()));
        }
      }
    }
  }
  public static dafny.Tuple2<Boolean, Screen> ScreenFromJson(Json.JsonVal v) {
    if (!((v).is_JObj())) {
      return dafny.Tuple2.<Boolean, Screen>create(false, Screen.create(dafny.DafnySequence.asUnicodeString(""), dafny.DafnySequence.<Node> empty(Node._typeDescriptor())));
    } else {
      dafny.Tuple2<Boolean, dafny.DafnySequence<? extends dafny.CodePoint>> _0_root = __default.AsString(JsonParse.__default.Field((v).dtor_fields(), dafny.DafnySequence.asUnicodeString("root")));
      Json.JsonVal _1_elementsVal = JsonParse.__default.Field((v).dtor_fields(), dafny.DafnySequence.asUnicodeString("elements"));
      if ((!((_0_root).dtor__0())) || (!((_1_elementsVal).is_JObj()))) {
        return dafny.Tuple2.<Boolean, Screen>create(false, Screen.create(dafny.DafnySequence.asUnicodeString(""), dafny.DafnySequence.<Node> empty(Node._typeDescriptor())));
      } else {
        dafny.Tuple2<Boolean, dafny.DafnySequence<? extends Node>> _2_nodes = __default.ParseNodes((_1_elementsVal).dtor_fields());
        if ((_2_nodes).dtor__0()) {
          return dafny.Tuple2.<Boolean, Screen>create(true, Screen.create((_0_root).dtor__1(), (_2_nodes).dtor__1()));
        } else {
          return dafny.Tuple2.<Boolean, Screen>create(false, Screen.create(dafny.DafnySequence.asUnicodeString(""), dafny.DafnySequence.<Node> empty(Node._typeDescriptor())));
        }
      }
    }
  }
  public static dafny.Tuple2<Boolean, Screen> ParseScreen(dafny.DafnySequence<? extends dafny.CodePoint> json) {
    dafny.Tuple2<Boolean, Json.JsonVal> _0_parsed = JsonParse.__default.ParseJson(json);
    if (!((_0_parsed).dtor__0())) {
      return dafny.Tuple2.<Boolean, Screen>create(false, Screen.create(dafny.DafnySequence.asUnicodeString(""), dafny.DafnySequence.<Node> empty(Node._typeDescriptor())));
    } else {
      return __default.ScreenFromJson((_0_parsed).dtor__1());
    }
  }
  public static java.math.BigInteger FindNode(dafny.DafnySequence<? extends Node> nodes, dafny.DafnySequence<? extends dafny.CodePoint> id)
  {
    if ((java.math.BigInteger.valueOf((nodes).length())).signum() == 0) {
      return java.math.BigInteger.valueOf(-1L);
    } else if (((((Node)(java.lang.Object)((nodes).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_id()).equals(id)) {
      return java.math.BigInteger.ZERO;
    } else {
      java.math.BigInteger _0_rest = __default.FindNode((nodes).drop(java.math.BigInteger.ONE), id);
      if ((_0_rest).signum() == -1) {
        return java.math.BigInteger.valueOf(-1L);
      } else {
        return (_0_rest).add(java.math.BigInteger.ONE);
      }
    }
  }
  public static boolean UniqueIds(dafny.DafnySequence<? extends Node> nodes) {
    return ((java.math.BigInteger.valueOf((nodes).length())).signum() == 0) || (((__default.FindNode((nodes).drop(java.math.BigInteger.ONE), (((Node)(java.lang.Object)((nodes).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_id())).signum() == -1) && (__default.UniqueIds((nodes).drop(java.math.BigInteger.ONE))));
  }
  public static boolean ChildrenExist(dafny.DafnySequence<? extends Node> nodes, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> children)
  {
    return ((java.math.BigInteger.valueOf((children).length())).signum() == 0) || (((__default.FindNode(nodes, ((dafny.DafnySequence<? extends dafny.CodePoint>)(java.lang.Object)((children).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO))))))).signum() != -1) && (__default.ChildrenExist(nodes, (children).drop(java.math.BigInteger.ONE))));
  }
  public static boolean AllChildrenExist(dafny.DafnySequence<? extends Node> all, dafny.DafnySequence<? extends Node> nodes)
  {
    return ((java.math.BigInteger.valueOf((nodes).length())).signum() == 0) || ((__default.ChildrenExist(all, (((Node)(java.lang.Object)((nodes).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_children())) && (__default.AllChildrenExist(all, (nodes).drop(java.math.BigInteger.ONE))));
  }
  public static boolean RangeDescribed(Node node) {
    dafny.Tuple2<Boolean, java.math.BigInteger> _0_minimum = __default.AsInt(__default.PropValue((node).dtor_props(), dafny.DafnySequence.asUnicodeString("min")));
    dafny.Tuple2<Boolean, java.math.BigInteger> _1_maximum = __default.AsInt(__default.PropValue((node).dtor_props(), dafny.DafnySequence.asUnicodeString("max")));
    dafny.Tuple2<Boolean, java.math.BigInteger> _2_value = __default.AsInt(__default.PropValue((node).dtor_props(), dafny.DafnySequence.asUnicodeString("value")));
    if ((node).dtor_hasSlider()) {
      return (((((_0_minimum).dtor__0()) && ((_1_maximum).dtor__0())) && ((_2_value).dtor__0())) && (((_0_minimum).dtor__1()).compareTo((_1_maximum).dtor__1()) <= 0)) && ((((_0_minimum).dtor__1()).compareTo((_2_value).dtor__1()) <= 0) && (((_2_value).dtor__1()).compareTo((_1_maximum).dtor__1()) <= 0));
    } else {
      return true;
    }
  }
  public static boolean RangesOk(dafny.DafnySequence<? extends Node> nodes) {
    return ((java.math.BigInteger.valueOf((nodes).length())).signum() == 0) || ((__default.RangeDescribed(((Node)(java.lang.Object)((nodes).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO))))))) && (__default.RangesOk((nodes).drop(java.math.BigInteger.ONE))));
  }
  public static boolean ScreenOk(Screen screen) {
    return ((((__default.FindNode((screen).dtor_nodes(), (screen).dtor_root())).signum() != -1) && (__default.UniqueIds((screen).dtor_nodes()))) && (__default.AllChildrenExist((screen).dtor_nodes(), (screen).dtor_nodes()))) && (__default.RangesOk((screen).dtor_nodes()));
  }
  public static CheckResult CheckScreenJson(dafny.DafnySequence<? extends dafny.CodePoint> json) {
    dafny.Tuple2<Boolean, Screen> _0_parsed = __default.ParseScreen(json);
    if (!((_0_parsed).dtor__0())) {
      return __default.Reject(dafny.DafnySequence.asUnicodeString("The payload is not a json-render screen."));
    } else if ((__default.FindNode(((_0_parsed).dtor__1()).dtor_nodes(), ((_0_parsed).dtor__1()).dtor_root())).signum() == -1) {
      return __default.Reject(dafny.DafnySequence.asUnicodeString("The screen root id is missing."));
    } else if (!(__default.UniqueIds(((_0_parsed).dtor__1()).dtor_nodes()))) {
      return __default.Reject(dafny.DafnySequence.asUnicodeString("The screen has a bad or duplicate id."));
    } else if (!(__default.AllChildrenExist(((_0_parsed).dtor__1()).dtor_nodes(), ((_0_parsed).dtor__1()).dtor_nodes()))) {
      return __default.Reject(dafny.DafnySequence.asUnicodeString("The screen has a bad child id."));
    } else if (!(__default.RangesOk(((_0_parsed).dtor__1()).dtor_nodes()))) {
      return __default.Reject(dafny.DafnySequence.asUnicodeString("A described range is missing or inconsistent."));
    } else {
      return __default.Accept();
    }
  }
  public static dafny.Tuple2<Boolean, Node> FindTap(dafny.DafnySequence<? extends Node> nodes, java.math.BigInteger tapId)
  {
    TAIL_CALL_START: while (true) {
      if ((java.math.BigInteger.valueOf((nodes).length())).signum() == 0) {
        return dafny.Tuple2.<Boolean, Node>create(false, Node.create(dafny.DafnySequence.asUnicodeString(""), dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> empty(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor())), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)), java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, false, false, false));
      } else if (((((Node)(java.lang.Object)((nodes).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_hasTap()) && (java.util.Objects.equals((((Node)(java.lang.Object)((nodes).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_tapId(), tapId))) {
        return dafny.Tuple2.<Boolean, Node>create(true, ((Node)(java.lang.Object)((nodes).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO))))));
      } else {
        dafny.DafnySequence<? extends Node> _in0 = (nodes).drop(java.math.BigInteger.ONE);
        java.math.BigInteger _in1 = tapId;
        nodes = _in0;
        tapId = _in1;
        continue TAIL_CALL_START;
      }
    }
  }
  public static boolean FindField(dafny.DafnySequence<? extends Node> nodes, java.math.BigInteger fieldId)
  {
    return ((java.math.BigInteger.valueOf((nodes).length())).signum() == 1) && ((((((Node)(java.lang.Object)((nodes).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_hasField()) && (java.util.Objects.equals((((Node)(java.lang.Object)((nodes).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_fieldId(), fieldId))) || (__default.FindField((nodes).drop(java.math.BigInteger.ONE), fieldId)));
  }
  public static dafny.Tuple2<Boolean, Node> FindSlider(dafny.DafnySequence<? extends Node> nodes, java.math.BigInteger sliderId)
  {
    TAIL_CALL_START: while (true) {
      if ((java.math.BigInteger.valueOf((nodes).length())).signum() == 0) {
        return dafny.Tuple2.<Boolean, Node>create(false, Node.create(dafny.DafnySequence.asUnicodeString(""), dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> empty(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor())), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)), java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, false, false, false));
      } else if (((((Node)(java.lang.Object)((nodes).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_hasSlider()) && (java.util.Objects.equals((((Node)(java.lang.Object)((nodes).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_sliderId(), sliderId))) {
        return dafny.Tuple2.<Boolean, Node>create(true, ((Node)(java.lang.Object)((nodes).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO))))));
      } else {
        dafny.DafnySequence<? extends Node> _in0 = (nodes).drop(java.math.BigInteger.ONE);
        java.math.BigInteger _in1 = sliderId;
        nodes = _in0;
        sliderId = _in1;
        continue TAIL_CALL_START;
      }
    }
  }
  public static boolean NodeDisabled(Node node) {
    Json.JsonVal _0_disabled = __default.PropValue((node).dtor_props(), dafny.DafnySequence.asUnicodeString("disabled"));
    Json.JsonVal _1_enabled = __default.PropValue((node).dtor_props(), dafny.DafnySequence.asUnicodeString("enabled"));
    return (((_0_disabled).is_JBool()) && ((_0_disabled).dtor_b())) || (((_1_enabled).is_JBool()) && (!((_1_enabled).dtor_b())));
  }
  public static boolean HasEnabledTap(Screen screen, java.math.BigInteger tapId)
  {
    dafny.Tuple2<Boolean, Node> _0_found = __default.FindTap((screen).dtor_nodes(), tapId);
    return ((_0_found).dtor__0()) && (!(__default.NodeDisabled((_0_found).dtor__1())));
  }
  public static boolean SliderRangeOk(Node node, java.math.BigInteger value)
  {
    dafny.Tuple2<Boolean, java.math.BigInteger> _0_minimum = __default.AsInt(__default.PropValue((node).dtor_props(), dafny.DafnySequence.asUnicodeString("min")));
    dafny.Tuple2<Boolean, java.math.BigInteger> _1_maximum = __default.AsInt(__default.PropValue((node).dtor_props(), dafny.DafnySequence.asUnicodeString("max")));
    return (((_0_minimum).dtor__0()) && ((_1_maximum).dtor__0())) && ((((_0_minimum).dtor__1()).compareTo(value) <= 0) && ((value).compareTo((_1_maximum).dtor__1()) <= 0));
  }
  public static boolean BankSliderRule(java.math.BigInteger sliderId, java.math.BigInteger value)
  {
    if (java.util.Objects.equals(sliderId, proofed.ledger.dafny.__default.BonusSliderId())) {
      return ((value).signum() != -1) && ((value).compareTo(java.math.BigInteger.valueOf(50L)) <= 0);
    } else if (java.util.Objects.equals(sliderId, proofed.ledger.dafny.__default.TermSliderId())) {
      return ((java.math.BigInteger.valueOf(6L)).compareTo(value) <= 0) && ((value).compareTo(java.math.BigInteger.valueOf(60L)) <= 0);
    } else {
      return true;
    }
  }
  public static dafny.Tuple2<Boolean, java.math.BigInteger> PositiveAmount(dafny.DafnySequence<? extends dafny.CodePoint> s) {
    if ((((java.math.BigInteger.valueOf((s).length())).signum() == 1) && (Parse.__default.AllDigits(s))) && ((Parse.__default.ParseNat(s)).signum() == 1)) {
      return dafny.Tuple2.<Boolean, java.math.BigInteger>create(true, Parse.__default.ParseNat(s));
    } else {
      return dafny.Tuple2.<Boolean, java.math.BigInteger>create(false, java.math.BigInteger.ZERO);
    }
  }
  public static dafny.Tuple2<Boolean, Bank.Account> SelectedAccount(Bank.Bank bank, java.math.BigInteger selected)
  {
    java.math.BigInteger _0_index = Bank.__default.FindAccount((bank.model).dtor_accounts(), selected);
    if (((_0_index).signum() != -1) && ((_0_index).compareTo(java.math.BigInteger.valueOf(((bank.model).dtor_accounts()).length())) < 0)) {
      return dafny.Tuple2.<Boolean, Bank.Account>create(true, ((Bank.Account)(java.lang.Object)(((bank.model).dtor_accounts()).select(dafny.Helpers.toInt((_0_index))))));
    } else {
      return dafny.Tuple2.<Boolean, Bank.Account>create(false, Bank.Account.create(java.math.BigInteger.ZERO, dafny.DafnySequence.asUnicodeString(""), Bank.Status.create_Closed(), java.math.BigInteger.ZERO, dafny.DafnySequence.<Bank.Hold> empty(Bank.Hold._typeDescriptor()), java.math.BigInteger.ZERO, java.math.BigInteger.ZERO));
    }
  }
  public static CheckResult CheckTapBank(proofed.ledger.dafny.App app, java.math.BigInteger tapId)
  {
    if ((java.util.Objects.equals(tapId, proofed.ledger.dafny.__default.UndoId())) && (!((app.bank).CanUndo()))) {
      return __default.Reject(dafny.DafnySequence.asUnicodeString("Undo would break the bank rule that there is a prior state."));
    } else if (java.util.Objects.equals(tapId, proofed.ledger.dafny.__default.SubmitOpenAccountId())) {
      dafny.Tuple2<Boolean, java.math.BigInteger> _0_limit = __default.PositiveAmount(app.limitText);
      if ((java.math.BigInteger.valueOf((app.nameText).length())).signum() == 0) {
        return __default.Reject(dafny.DafnySequence.asUnicodeString("Opening an account requires a name."));
      } else if (!((_0_limit).dtor__0())) {
        return __default.Reject(dafny.DafnySequence.asUnicodeString("Opening an account requires a positive daily limit."));
      } else {
        return __default.Accept();
      }
    } else if (((((((java.util.Objects.equals(tapId, proofed.ledger.dafny.__default.DepositId())) || (java.util.Objects.equals(tapId, proofed.ledger.dafny.__default.WithdrawId()))) || (java.util.Objects.equals(tapId, proofed.ledger.dafny.__default.PlaceHoldId()))) || (java.util.Objects.equals(tapId, proofed.ledger.dafny.__default.TransferId()))) || (java.util.Objects.equals(tapId, proofed.ledger.dafny.__default.CaptureHoldId()))) || (java.util.Objects.equals(tapId, proofed.ledger.dafny.__default.ReleaseHoldId()))) || (java.util.Objects.equals(tapId, proofed.ledger.dafny.__default.CloseAccountId()))) {
      dafny.Tuple2<Boolean, Bank.Account> _1_selected = __default.SelectedAccount(app.bank, app.selected);
      if (!((_1_selected).dtor__0())) {
        return __default.Reject(dafny.DafnySequence.asUnicodeString("That account does not exist."));
      } else if (!((((_1_selected).dtor__1()).dtor_status()).is_Open())) {
        return __default.Reject(dafny.DafnySequence.asUnicodeString("That account is closed."));
      } else if (java.util.Objects.equals(tapId, proofed.ledger.dafny.__default.CloseAccountId())) {
        if ((((_1_selected).dtor__1()).dtor_balance()).signum() != 0) {
          return __default.Reject(dafny.DafnySequence.asUnicodeString("Closing an account would break the zero-balance rule."));
        } else if ((java.math.BigInteger.valueOf((((_1_selected).dtor__1()).dtor_holds()).length())).signum() != 0) {
          return __default.Reject(dafny.DafnySequence.asUnicodeString("Closing an account would break the no-holds rule."));
        } else {
          return __default.Accept();
        }
      } else if ((java.util.Objects.equals(tapId, proofed.ledger.dafny.__default.CaptureHoldId())) || (java.util.Objects.equals(tapId, proofed.ledger.dafny.__default.ReleaseHoldId()))) {
        dafny.Tuple2<Boolean, java.math.BigInteger> _2_hold = __default.PositiveAmount(app.holdText);
        if (!((_2_hold).dtor__0())) {
          return __default.Reject(dafny.DafnySequence.asUnicodeString("A hold id must be a positive whole number."));
        } else if ((Bank.__default.FindHold(((_1_selected).dtor__1()).dtor_holds(), (_2_hold).dtor__1())).signum() == -1) {
          return __default.Reject(dafny.DafnySequence.asUnicodeString("That hold does not exist."));
        } else {
          return __default.Accept();
        }
      } else {
        dafny.Tuple2<Boolean, java.math.BigInteger> _3_amount = __default.PositiveAmount(app.amountText);
        if (!((_3_amount).dtor__0())) {
          return __default.Reject(dafny.DafnySequence.asUnicodeString("Amounts must be positive whole numbers."));
        } else if ((java.util.Objects.equals(tapId, proofed.ledger.dafny.__default.WithdrawId())) && (((_3_amount).dtor__1()).compareTo(Bank.__default.Available((_1_selected).dtor__1())) > 0)) {
          return __default.Reject(dafny.DafnySequence.asUnicodeString("Withdraw would break the available-funds rule."));
        } else if ((java.util.Objects.equals(tapId, proofed.ledger.dafny.__default.WithdrawId())) && (((((_1_selected).dtor__1()).dtor_withdrawnToday()).add((_3_amount).dtor__1())).compareTo(((_1_selected).dtor__1()).dtor_dailyLimit()) > 0)) {
          return __default.Reject(dafny.DafnySequence.asUnicodeString("Withdraw would break the daily-limit rule."));
        } else if ((java.util.Objects.equals(tapId, proofed.ledger.dafny.__default.PlaceHoldId())) && (((_3_amount).dtor__1()).compareTo(Bank.__default.Available((_1_selected).dtor__1())) > 0)) {
          return __default.Reject(dafny.DafnySequence.asUnicodeString("A hold would break the available-funds rule."));
        } else if (java.util.Objects.equals(tapId, proofed.ledger.dafny.__default.TransferId())) {
          dafny.Tuple2<Boolean, java.math.BigInteger> _4_target = __default.PositiveAmount(app.targetText);
          if (!((_4_target).dtor__0())) {
            return __default.Reject(dafny.DafnySequence.asUnicodeString("A transfer needs a positive target account id."));
          } else if (java.util.Objects.equals((_4_target).dtor__1(), app.selected)) {
            return __default.Reject(dafny.DafnySequence.asUnicodeString("A transfer cannot use the same account twice."));
          } else {
            dafny.Tuple2<Boolean, Bank.Account> _5_dest = __default.SelectedAccount(app.bank, (_4_target).dtor__1());
            if (!((_5_dest).dtor__0())) {
              return __default.Reject(dafny.DafnySequence.asUnicodeString("The target account does not exist."));
            } else if (!((((_5_dest).dtor__1()).dtor_status()).is_Open())) {
              return __default.Reject(dafny.DafnySequence.asUnicodeString("The target account is closed."));
            } else if (((_3_amount).dtor__1()).compareTo(Bank.__default.Available((_1_selected).dtor__1())) > 0) {
              return __default.Reject(dafny.DafnySequence.asUnicodeString("Transfer would break the available-funds rule."));
            } else if (((((_1_selected).dtor__1()).dtor_withdrawnToday()).add((_3_amount).dtor__1())).compareTo(((_1_selected).dtor__1()).dtor_dailyLimit()) > 0) {
              return __default.Reject(dafny.DafnySequence.asUnicodeString("Transfer would break the daily-limit rule."));
            } else {
              return __default.Accept();
            }
          }
        } else {
          return __default.Accept();
        }
      }
    } else {
      return __default.Accept();
    }
  }
  public static CheckResult CheckEvent(Screen screen, Event event, proofed.ledger.dafny.App app)
  {
    if (!(__default.ScreenOk(screen))) {
      return __default.Reject(dafny.DafnySequence.asUnicodeString("The current screen is not valid."));
    } else {
      Event _source0 = event;
      if (_source0.is_Tap()) {
        java.math.BigInteger _0___mcc_h0 = ((Checker.Event_Tap)_source0)._tapId;
        java.math.BigInteger _1_tapId = _0___mcc_h0;
        dafny.Tuple2<Boolean, Node> _2_found = __default.FindTap((screen).dtor_nodes(), _1_tapId);
        if (!((_2_found).dtor__0())) {
          return __default.Reject(dafny.DafnySequence.asUnicodeString("That tap id is not on the current screen."));
        } else if (__default.NodeDisabled((_2_found).dtor__1())) {
          return __default.Reject(dafny.DafnySequence.asUnicodeString("That action is disabled."));
        } else {
          return __default.CheckTapBank(app, _1_tapId);
        }
      } else if (_source0.is_Edit()) {
        java.math.BigInteger _3___mcc_h1 = ((Checker.Event_Edit)_source0)._fieldId;
        dafny.DafnySequence<? extends dafny.CodePoint> _4___mcc_h2 = ((Checker.Event_Edit)_source0)._text;
        java.math.BigInteger _5_fieldId = _3___mcc_h1;
        if (!(__default.FindField((screen).dtor_nodes(), _5_fieldId))) {
          return __default.Reject(dafny.DafnySequence.asUnicodeString("That field id is not on the current screen."));
        } else {
          return __default.Accept();
        }
      } else {
        java.math.BigInteger _6___mcc_h3 = ((Checker.Event_Slide)_source0)._sliderId;
        java.math.BigInteger _7___mcc_h4 = ((Checker.Event_Slide)_source0)._value;
        java.math.BigInteger _8_value = _7___mcc_h4;
        java.math.BigInteger _9_sliderId = _6___mcc_h3;
        dafny.Tuple2<Boolean, Node> _10_found = __default.FindSlider((screen).dtor_nodes(), _9_sliderId);
        if (!((_10_found).dtor__0())) {
          return __default.Reject(dafny.DafnySequence.asUnicodeString("That slider id is not on the current screen."));
        } else if (!(__default.SliderRangeOk((_10_found).dtor__1(), _8_value))) {
          return __default.Reject(dafny.DafnySequence.asUnicodeString("That slider value is outside the described range."));
        } else if (!(__default.BankSliderRule(_9_sliderId, _8_value))) {
          return __default.Reject(dafny.DafnySequence.asUnicodeString("That slider value would break the bank rule for this slider."));
        } else {
          return __default.Accept();
        }
      }
    }
  }
  @Override
  public java.lang.String toString() {
    return "Checker._default";
  }
}
