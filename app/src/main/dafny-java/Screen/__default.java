// Class __default
// Dafny class __default compiled into Java
package Screen;

@SuppressWarnings({"unchecked", "deprecation"})
public class __default {
  public __default() {
  }
  public static boolean CatalogType(dafny.DafnySequence<? extends dafny.CodePoint> typ) {
    return ((((((((((((((typ).equals(dafny.DafnySequence.asUnicodeString("Stack"))) || ((typ).equals(dafny.DafnySequence.asUnicodeString("Grid")))) || ((typ).equals(dafny.DafnySequence.asUnicodeString("Card")))) || ((typ).equals(dafny.DafnySequence.asUnicodeString("Heading")))) || ((typ).equals(dafny.DafnySequence.asUnicodeString("Text")))) || ((typ).equals(dafny.DafnySequence.asUnicodeString("Badge")))) || ((typ).equals(dafny.DafnySequence.asUnicodeString("Progress")))) || ((typ).equals(dafny.DafnySequence.asUnicodeString("Button")))) || ((typ).equals(dafny.DafnySequence.asUnicodeString("Input")))) || ((typ).equals(dafny.DafnySequence.asUnicodeString("Slider")))) || ((typ).equals(dafny.DafnySequence.asUnicodeString("Drawer")))) || ((typ).equals(dafny.DafnySequence.asUnicodeString("Separator")))) || ((typ).equals(dafny.DafnySequence.asUnicodeString("Alert")))) || ((typ).equals(dafny.DafnySequence.asUnicodeString("Video")));
  }
  public static java.math.BigInteger FindElement(dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>> elements, dafny.DafnySequence<? extends dafny.CodePoint> id)
  {
    if ((java.math.BigInteger.valueOf((elements).length())).signum() == 0) {
      return java.math.BigInteger.valueOf(-1L);
    } else if (((((dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>)(java.lang.Object)((elements).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor__0()).equals(id)) {
      return java.math.BigInteger.ZERO;
    } else {
      java.math.BigInteger _0_rest = __default.FindElement((elements).drop(java.math.BigInteger.ONE), id);
      if ((_0_rest).signum() == -1) {
        return java.math.BigInteger.valueOf(-1L);
      } else {
        return (_0_rest).add(java.math.BigInteger.ONE);
      }
    }
  }
  public static boolean UniqueIds(dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>> elements) {
    return ((java.math.BigInteger.valueOf((elements).length())).signum() == 0) || (((__default.FindElement((elements).drop(java.math.BigInteger.ONE), (((dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>)(java.lang.Object)((elements).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor__0())).signum() == -1) && (__default.UniqueIds((elements).drop(java.math.BigInteger.ONE))));
  }
  public static boolean ChildrenExist(dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>> elements, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> children)
  {
    return ((java.math.BigInteger.valueOf((children).length())).signum() == 0) || (((__default.FindElement(elements, ((dafny.DafnySequence<? extends dafny.CodePoint>)(java.lang.Object)((children).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO))))))).signum() != -1) && (__default.ChildrenExist(elements, (children).drop(java.math.BigInteger.ONE))));
  }
  public static boolean ElementsWellFormed(dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>> all, dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>> elements)
  {
    return ((java.math.BigInteger.valueOf((elements).length())).signum() == 0) || (((__default.CatalogType(((((dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>)(java.lang.Object)((elements).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor__1()).dtor_typ())) && (__default.ChildrenExist(all, ((((dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>)(java.lang.Object)((elements).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor__1()).dtor_children()))) && (__default.ElementsWellFormed(all, (elements).drop(java.math.BigInteger.ONE))));
  }
  public static boolean WellFormed(Spec spec) {
    return (((__default.FindElement((spec).dtor_elements(), (spec).dtor_root())).signum() != -1) && (__default.UniqueIds((spec).dtor_elements()))) && (__default.ElementsWellFormed((spec).dtor_elements(), (spec).dtor_elements()));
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
  public static dafny.DafnySequence<? extends dafny.CodePoint> ButtonLabel(Element el) {
    Json.JsonVal _0_value = __default.PropValue((el).dtor_props(), dafny.DafnySequence.asUnicodeString("label"));
    if ((_0_value).is_JStr()) {
      return (_0_value).dtor_s();
    } else {
      return dafny.DafnySequence.asUnicodeString("");
    }
  }
  public static boolean ButtonDisabled(Element el) {
    Json.JsonVal _0_value = __default.PropValue((el).dtor_props(), dafny.DafnySequence.asUnicodeString("disabled"));
    return ((_0_value).is_JBool()) && ((_0_value).dtor_b());
  }
  public static dafny.DafnySequence<? extends ScreenButton> ElementButton(Element el) {
    if (((((el).dtor_typ()).equals(dafny.DafnySequence.asUnicodeString("Button"))) && (java.util.Objects.equals(java.math.BigInteger.valueOf(((el).dtor_onPress()).length()), java.math.BigInteger.ONE))) && (((((Action)(java.lang.Object)(((el).dtor_onPress()).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_name()).equals(dafny.DafnySequence.asUnicodeString("tap")))) {
      return dafny.DafnySequence.<ScreenButton> of(ScreenButton._typeDescriptor(), ScreenButton.create(__default.ButtonLabel(el), !(__default.ButtonDisabled(el)), (((Action)(java.lang.Object)(((el).dtor_onPress()).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_tapId()));
    } else {
      return dafny.DafnySequence.<ScreenButton> empty(ScreenButton._typeDescriptor());
    }
  }
  public static dafny.DafnySequence<? extends ScreenButton> SpecButtonsFrom(dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>> elements) {
    dafny.DafnySequence<? extends ScreenButton> _0___accumulator = dafny.DafnySequence.<ScreenButton> empty(ScreenButton._typeDescriptor());
    TAIL_CALL_START: while (true) {
      if ((java.math.BigInteger.valueOf((elements).length())).signum() == 0) {
        return dafny.DafnySequence.<ScreenButton>concatenate(_0___accumulator, dafny.DafnySequence.<ScreenButton> empty(ScreenButton._typeDescriptor()));
      } else {
        _0___accumulator = dafny.DafnySequence.<ScreenButton>concatenate(_0___accumulator, __default.ElementButton((((dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>)(java.lang.Object)((elements).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor__1()));
        dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>> _in0 = (elements).drop(java.math.BigInteger.ONE);
        elements = _in0;
        continue TAIL_CALL_START;
      }
    }
  }
  public static dafny.DafnySequence<? extends ScreenButton> SpecButtons(Spec spec) {
    return __default.SpecButtonsFrom((spec).dtor_elements());
  }
  public static boolean HasTapIn(dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>> elements, java.math.BigInteger tapId)
  {
    if ((java.math.BigInteger.valueOf((elements).length())).signum() == 0) {
      return false;
    } else {
      return ((java.util.Objects.equals(java.math.BigInteger.valueOf((__default.ElementButton((((dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>)(java.lang.Object)((elements).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor__1())).length()), java.math.BigInteger.ONE)) && (java.util.Objects.equals((((ScreenButton)(java.lang.Object)((__default.ElementButton((((dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>)(java.lang.Object)((elements).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor__1())).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_tapId(), tapId))) || (__default.HasTapIn((elements).drop(java.math.BigInteger.ONE), tapId));
    }
  }
  public static boolean HasEnabledTapIn(dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>> elements, java.math.BigInteger tapId)
  {
    if ((java.math.BigInteger.valueOf((elements).length())).signum() == 0) {
      return false;
    } else {
      return (((java.util.Objects.equals(java.math.BigInteger.valueOf((__default.ElementButton((((dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>)(java.lang.Object)((elements).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor__1())).length()), java.math.BigInteger.ONE)) && (java.util.Objects.equals((((ScreenButton)(java.lang.Object)((__default.ElementButton((((dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>)(java.lang.Object)((elements).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor__1())).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_tapId(), tapId))) && ((((ScreenButton)(java.lang.Object)((__default.ElementButton((((dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>)(java.lang.Object)((elements).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor__1())).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_enabled())) || (__default.HasEnabledTapIn((elements).drop(java.math.BigInteger.ONE), tapId));
    }
  }
  public static boolean HasTap(Spec spec, java.math.BigInteger tapId)
  {
    return __default.HasTapIn((spec).dtor_elements(), tapId);
  }
  public static boolean HasEnabledTap(Spec spec, java.math.BigInteger tapId)
  {
    return __default.HasEnabledTapIn((spec).dtor_elements(), tapId);
  }
  public static boolean HasTypeIn(dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>> elements, dafny.DafnySequence<? extends dafny.CodePoint> typ)
  {
    if ((java.math.BigInteger.valueOf((elements).length())).signum() == 0) {
      return false;
    } else {
      return ((((((dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>)(java.lang.Object)((elements).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor__1()).dtor_typ()).equals(typ)) || (__default.HasTypeIn((elements).drop(java.math.BigInteger.ONE), typ));
    }
  }
  public static boolean HasType(Spec spec, dafny.DafnySequence<? extends dafny.CodePoint> typ)
  {
    return __default.HasTypeIn((spec).dtor_elements(), typ);
  }
  public static dafny.DafnySequence<? extends dafny.CodePoint> HeadingTextIn(dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>> elements) {
    TAIL_CALL_START: while (true) {
      if ((java.math.BigInteger.valueOf((elements).length())).signum() == 0) {
        return dafny.DafnySequence.asUnicodeString("");
      } else if ((((((dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>)(java.lang.Object)((elements).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor__1()).dtor_typ()).equals(dafny.DafnySequence.asUnicodeString("Heading"))) {
        Json.JsonVal _0_value = __default.PropValue(((((dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>)(java.lang.Object)((elements).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor__1()).dtor_props(), dafny.DafnySequence.asUnicodeString("text"));
        if ((_0_value).is_JStr()) {
          return (_0_value).dtor_s();
        } else {
          return dafny.DafnySequence.asUnicodeString("");
        }
      } else {
        dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>> _in0 = (elements).drop(java.math.BigInteger.ONE);
        elements = _in0;
        continue TAIL_CALL_START;
      }
    }
  }
  public static dafny.DafnySequence<? extends dafny.CodePoint> HeadingText(Spec spec) {
    return __default.HeadingTextIn((spec).dtor_elements());
  }
  public static Json.JsonVal ElementJson(Element el) {
    dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> _0_fields = dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("type"), Json.JsonVal.create_JStr((el).dtor_typ())), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("props"), Json.JsonVal.create_JObj((el).dtor_props())), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("children"), Json.__default.StringsJson((el).dtor_children())));
    if (((java.math.BigInteger.valueOf(((el).dtor_onPress()).length())).signum() == 0) && ((java.math.BigInteger.valueOf(((el).dtor_onChange()).length())).signum() == 0)) {
      return Json.JsonVal.create_JObj(_0_fields);
    } else {
      return Json.JsonVal.create_JObj(dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>>concatenate(_0_fields, dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("on"), __default.OnJson(el)))));
    }
  }
  public static Json.JsonVal ActionJson(Action action) {
    dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> _0_params = ((((action).dtor_name()).equals(dafny.DafnySequence.asUnicodeString("tap"))) ? (dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("tapId"), Json.JsonVal.create_JInt((action).dtor_tapId())))) : (((((action).dtor_name()).equals(dafny.DafnySequence.asUnicodeString("edit"))) ? (dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("fieldId"), Json.JsonVal.create_JInt((action).dtor_fieldId())))) : (((((action).dtor_name()).equals(dafny.DafnySequence.asUnicodeString("slide"))) ? (dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("sliderId"), Json.JsonVal.create_JInt((action).dtor_sliderId())))) : (dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> empty(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()))))))));
    return Json.JsonVal.create_JObj(dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("action"), Json.JsonVal.create_JStr((action).dtor_name())), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("params"), Json.JsonVal.create_JObj(_0_params))));
  }
  public static Json.JsonVal OnJson(Element el) {
    dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> _0_press = ((java.util.Objects.equals(java.math.BigInteger.valueOf(((el).dtor_onPress()).length()), java.math.BigInteger.ONE)) ? (dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("press"), __default.ActionJson(((Action)(java.lang.Object)(((el).dtor_onPress()).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO))))))))) : (dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> empty(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()))));
    dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> _1_change = ((java.util.Objects.equals(java.math.BigInteger.valueOf(((el).dtor_onChange()).length()), java.math.BigInteger.ONE)) ? (dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("change"), __default.ActionJson(((Action)(java.lang.Object)(((el).dtor_onChange()).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO))))))))) : (dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> empty(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()))));
    return Json.JsonVal.create_JObj(dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>>concatenate(_0_press, _1_change));
  }
  public static dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> ElementFields(dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>> elements) {
    dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> _0___accumulator = dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> empty(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()));
    TAIL_CALL_START: while (true) {
      if ((java.math.BigInteger.valueOf((elements).length())).signum() == 0) {
        return dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>>concatenate(_0___accumulator, dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> empty(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor())));
      } else {
        _0___accumulator = dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>>concatenate(_0___accumulator, dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create((((dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>)(java.lang.Object)((elements).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor__0(), __default.ElementJson((((dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>)(java.lang.Object)((elements).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor__1()))));
        dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>> _in0 = (elements).drop(java.math.BigInteger.ONE);
        elements = _in0;
        continue TAIL_CALL_START;
      }
    }
  }
  public static Json.JsonVal SpecJson(Spec spec) {
    return Json.JsonVal.create_JObj(dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("root"), Json.JsonVal.create_JStr((spec).dtor_root())), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("elements"), Json.JsonVal.create_JObj(__default.ElementFields((spec).dtor_elements())))));
  }
  public static dafny.DafnySequence<? extends dafny.CodePoint> SerializeSpec(Spec spec) {
    return Json.__default.Serialize(__default.SpecJson(spec));
  }
  public static Element StackEl(dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> children) {
    return Element.create(dafny.DafnySequence.asUnicodeString("Stack"), dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("direction"), Json.JsonVal.create_JStr(dafny.DafnySequence.asUnicodeString("vertical"))), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("gap"), Json.JsonVal.create_JStr(dafny.DafnySequence.asUnicodeString("md")))), children, dafny.DafnySequence.<Action> empty(Action._typeDescriptor()), dafny.DafnySequence.<Action> empty(Action._typeDescriptor()));
  }
  public static Element GridEl(java.math.BigInteger columns, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> children)
  {
    return Element.create(dafny.DafnySequence.asUnicodeString("Grid"), dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("columns"), Json.JsonVal.create_JInt(columns)), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("gap"), Json.JsonVal.create_JStr(dafny.DafnySequence.asUnicodeString("sm")))), children, dafny.DafnySequence.<Action> empty(Action._typeDescriptor()), dafny.DafnySequence.<Action> empty(Action._typeDescriptor()));
  }
  public static Element CardEl(dafny.DafnySequence<? extends dafny.CodePoint> title, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> children)
  {
    return Element.create(dafny.DafnySequence.asUnicodeString("Card"), dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("title"), Json.JsonVal.create_JStr(title))), children, dafny.DafnySequence.<Action> empty(Action._typeDescriptor()), dafny.DafnySequence.<Action> empty(Action._typeDescriptor()));
  }
  public static Element HeadingEl(dafny.DafnySequence<? extends dafny.CodePoint> text, dafny.DafnySequence<? extends dafny.CodePoint> level)
  {
    return Element.create(dafny.DafnySequence.asUnicodeString("Heading"), dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("text"), Json.JsonVal.create_JStr(text)), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("level"), Json.JsonVal.create_JStr(level))), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)), dafny.DafnySequence.<Action> empty(Action._typeDescriptor()), dafny.DafnySequence.<Action> empty(Action._typeDescriptor()));
  }
  public static Element TextEl(dafny.DafnySequence<? extends dafny.CodePoint> text, dafny.DafnySequence<? extends dafny.CodePoint> variant)
  {
    return Element.create(dafny.DafnySequence.asUnicodeString("Text"), dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("text"), Json.JsonVal.create_JStr(text)), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("variant"), Json.JsonVal.create_JStr(variant))), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)), dafny.DafnySequence.<Action> empty(Action._typeDescriptor()), dafny.DafnySequence.<Action> empty(Action._typeDescriptor()));
  }
  public static Element BadgeEl(dafny.DafnySequence<? extends dafny.CodePoint> text, dafny.DafnySequence<? extends dafny.CodePoint> variant)
  {
    return Element.create(dafny.DafnySequence.asUnicodeString("Badge"), dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("text"), Json.JsonVal.create_JStr(text)), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("variant"), Json.JsonVal.create_JStr(variant))), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)), dafny.DafnySequence.<Action> empty(Action._typeDescriptor()), dafny.DafnySequence.<Action> empty(Action._typeDescriptor()));
  }
  public static Element ProgressEl(dafny.DafnySequence<? extends dafny.CodePoint> caption, java.math.BigInteger value, java.math.BigInteger maximum)
  {
    return Element.create(dafny.DafnySequence.asUnicodeString("Progress"), dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("label"), Json.JsonVal.create_JStr(caption)), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("value"), Json.JsonVal.create_JInt(value)), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("max"), Json.JsonVal.create_JInt(maximum))), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)), dafny.DafnySequence.<Action> empty(Action._typeDescriptor()), dafny.DafnySequence.<Action> empty(Action._typeDescriptor()));
  }
  public static Element ButtonEl(dafny.DafnySequence<? extends dafny.CodePoint> caption, boolean enabled, java.math.BigInteger tapId, dafny.DafnySequence<? extends dafny.CodePoint> variant)
  {
    return Element.create(dafny.DafnySequence.asUnicodeString("Button"), dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("label"), Json.JsonVal.create_JStr(caption)), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("variant"), Json.JsonVal.create_JStr(variant)), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("disabled"), Json.JsonVal.create_JBool(!(enabled)))), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)), dafny.DafnySequence.<Action> of(Action._typeDescriptor(), Action.create(dafny.DafnySequence.asUnicodeString("tap"), tapId, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO)), dafny.DafnySequence.<Action> empty(Action._typeDescriptor()));
  }
  public static Element InputEl(dafny.DafnySequence<? extends dafny.CodePoint> caption, dafny.DafnySequence<? extends dafny.CodePoint> fieldName, dafny.DafnySequence<? extends dafny.CodePoint> value, java.math.BigInteger fieldId)
  {
    return Element.create(dafny.DafnySequence.asUnicodeString("Input"), dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("label"), Json.JsonVal.create_JStr(caption)), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("name"), Json.JsonVal.create_JStr(fieldName)), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("value"), Json.JsonVal.create_JStr(value))), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)), dafny.DafnySequence.<Action> empty(Action._typeDescriptor()), dafny.DafnySequence.<Action> of(Action._typeDescriptor(), Action.create(dafny.DafnySequence.asUnicodeString("edit"), java.math.BigInteger.ZERO, fieldId, java.math.BigInteger.ZERO)));
  }
  public static Element SliderEl(dafny.DafnySequence<? extends dafny.CodePoint> caption, java.math.BigInteger value, java.math.BigInteger minimum, java.math.BigInteger maximum, java.math.BigInteger sliderId)
  {
    return Element.create(dafny.DafnySequence.asUnicodeString("Slider"), dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("label"), Json.JsonVal.create_JStr(caption)), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("value"), Json.JsonVal.create_JInt(value)), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("min"), Json.JsonVal.create_JInt(minimum)), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("max"), Json.JsonVal.create_JInt(maximum)), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("step"), Json.JsonVal.create_JInt(java.math.BigInteger.ONE))), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)), dafny.DafnySequence.<Action> empty(Action._typeDescriptor()), dafny.DafnySequence.<Action> of(Action._typeDescriptor(), Action.create(dafny.DafnySequence.asUnicodeString("slide"), java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, sliderId)));
  }
  public static Element DrawerEl(dafny.DafnySequence<? extends dafny.CodePoint> title, dafny.DafnySequence<? extends dafny.CodePoint> description, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> children)
  {
    return Element.create(dafny.DafnySequence.asUnicodeString("Drawer"), dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("title"), Json.JsonVal.create_JStr(title)), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("description"), Json.JsonVal.create_JStr(description)), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("open"), Json.JsonVal.create_JBool(true))), children, dafny.DafnySequence.<Action> empty(Action._typeDescriptor()), dafny.DafnySequence.<Action> empty(Action._typeDescriptor()));
  }
  public static Element VideoEl(dafny.DafnySequence<? extends dafny.CodePoint> poster, dafny.DafnySequence<? extends dafny.CodePoint> overlay, boolean playing, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> children)
  {
    return Element.create(dafny.DafnySequence.asUnicodeString("Video"), dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("poster"), Json.JsonVal.create_JStr(poster)), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("overlay"), Json.JsonVal.create_JStr(overlay)), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("playing"), Json.JsonVal.create_JBool(playing))), children, dafny.DafnySequence.<Action> empty(Action._typeDescriptor()), dafny.DafnySequence.<Action> empty(Action._typeDescriptor()));
  }
  public static Element AlertEl(dafny.DafnySequence<? extends dafny.CodePoint> title, dafny.DafnySequence<? extends dafny.CodePoint> message, dafny.DafnySequence<? extends dafny.CodePoint> kind)
  {
    return Element.create(dafny.DafnySequence.asUnicodeString("Alert"), dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("title"), Json.JsonVal.create_JStr(title)), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("message"), Json.JsonVal.create_JStr(message)), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("type"), Json.JsonVal.create_JStr(kind))), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)), dafny.DafnySequence.<Action> empty(Action._typeDescriptor()), dafny.DafnySequence.<Action> empty(Action._typeDescriptor()));
  }
  public static Element SeparatorEl() {
    return Element.create(dafny.DafnySequence.asUnicodeString("Separator"), dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>create(dafny.DafnySequence.asUnicodeString("orientation"), Json.JsonVal.create_JStr(dafny.DafnySequence.asUnicodeString("horizontal")))), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)), dafny.DafnySequence.<Action> empty(Action._typeDescriptor()), dafny.DafnySequence.<Action> empty(Action._typeDescriptor()));
  }
  @Override
  public java.lang.String toString() {
    return "Screen._default";
  }
}
