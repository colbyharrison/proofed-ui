// json-render screen description.
// Dafny fills a flat tree of named components. The renderer draws that tree
// and sends taps, edits, and slider values back. New layouts reuse these
// catalog types; they do not add Kotlin screen classes.

include "Json.dfy"

module Screen {
  import opened Json

  datatype Action = Action(name: string, tapId: int, fieldId: int, sliderId: int)

  datatype Element = Element(
    typ: string,
    props: seq<(string, JsonVal)>,
    children: seq<string>,
    onPress: seq<Action>,
    onChange: seq<Action>
  )

  datatype Spec = Spec(root: string, elements: seq<(string, Element)>)

  datatype ScreenButton = ScreenButton(caption: string, enabled: bool, tapId: int)

  predicate CatalogType(typ: string)
  {
    typ == "Stack" || typ == "Grid" || typ == "Card" || typ == "Heading" ||
    typ == "Text" || typ == "Badge" || typ == "Progress" || typ == "Button" ||
    typ == "Input" || typ == "Slider" || typ == "Drawer" || typ == "Separator" ||
    typ == "Alert" || typ == "Video"
  }

  function FindElement(elements: seq<(string, Element)>, id: string): int
    decreases |elements|
  {
    if |elements| == 0 then -1
    else if elements[0].0 == id then 0
    else
      var rest := FindElement(elements[1..], id);
      if rest < 0 then -1 else rest + 1
  }

  predicate UniqueIds(elements: seq<(string, Element)>)
    decreases |elements|
  {
    |elements| == 0 ||
    (FindElement(elements[1..], elements[0].0) < 0 && UniqueIds(elements[1..]))
  }

  predicate ChildrenExist(elements: seq<(string, Element)>, children: seq<string>)
    decreases |children|
  {
    |children| == 0 ||
    (FindElement(elements, children[0]) >= 0 && ChildrenExist(elements, children[1..]))
  }

  predicate ElementsWellFormed(all: seq<(string, Element)>, elements: seq<(string, Element)>)
    decreases |elements|
  {
    |elements| == 0 ||
    (CatalogType(elements[0].1.typ) &&
     ChildrenExist(all, elements[0].1.children) &&
     ElementsWellFormed(all, elements[1..]))
  }

  predicate WellFormed(spec: Spec)
  {
    FindElement(spec.elements, spec.root) >= 0 &&
    UniqueIds(spec.elements) &&
    ElementsWellFormed(spec.elements, spec.elements)
  }

  function PropValue(props: seq<(string, JsonVal)>, key: string): JsonVal
    decreases |props|
  {
    if |props| == 0 then JNull
    else if props[0].0 == key then props[0].1
    else PropValue(props[1..], key)
  }

  function ButtonLabel(el: Element): string
  {
    var value := PropValue(el.props, "label");
    if value.JStr? then value.s else ""
  }

  function ButtonDisabled(el: Element): bool
  {
    var value := PropValue(el.props, "disabled");
    value.JBool? && value.b
  }

  function ElementButton(el: Element): seq<ScreenButton>
  {
    if el.typ == "Button" && |el.onPress| == 1 && el.onPress[0].name == "tap" then
      [ScreenButton(ButtonLabel(el), !ButtonDisabled(el), el.onPress[0].tapId)]
    else
      []
  }

  function SpecButtonsFrom(elements: seq<(string, Element)>): seq<ScreenButton>
    decreases |elements|
  {
    if |elements| == 0 then []
    else ElementButton(elements[0].1) + SpecButtonsFrom(elements[1..])
  }

  function SpecButtons(spec: Spec): seq<ScreenButton>
  {
    SpecButtonsFrom(spec.elements)
  }

  function HasTapIn(elements: seq<(string, Element)>, tapId: int): bool
    decreases |elements|
  {
    if |elements| == 0 then false
    else (|ElementButton(elements[0].1)| == 1 && ElementButton(elements[0].1)[0].tapId == tapId)
      || HasTapIn(elements[1..], tapId)
  }

  function HasEnabledTapIn(elements: seq<(string, Element)>, tapId: int): bool
    decreases |elements|
  {
    if |elements| == 0 then false
    else (|ElementButton(elements[0].1)| == 1 &&
          ElementButton(elements[0].1)[0].tapId == tapId &&
          ElementButton(elements[0].1)[0].enabled)
      || HasEnabledTapIn(elements[1..], tapId)
  }

  function HasTap(spec: Spec, tapId: int): bool
  {
    HasTapIn(spec.elements, tapId)
  }

  function HasEnabledTap(spec: Spec, tapId: int): bool
  {
    HasEnabledTapIn(spec.elements, tapId)
  }

  function HasTypeIn(elements: seq<(string, Element)>, typ: string): bool
    decreases |elements|
  {
    if |elements| == 0 then false
    else elements[0].1.typ == typ || HasTypeIn(elements[1..], typ)
  }

  function HasType(spec: Spec, typ: string): bool
  {
    HasTypeIn(spec.elements, typ)
  }

  function HeadingTextIn(elements: seq<(string, Element)>): string
    decreases |elements|
  {
    if |elements| == 0 then ""
    else if elements[0].1.typ == "Heading" then
      var value := PropValue(elements[0].1.props, "text");
      if value.JStr? then value.s else ""
    else HeadingTextIn(elements[1..])
  }

  function HeadingText(spec: Spec): string
  {
    HeadingTextIn(spec.elements)
  }

  function ElementJson(el: Element): JsonVal
  {
    var fields: seq<(string, JsonVal)> := [
      ("type", JStr(el.typ)),
      ("props", JObj(el.props)),
      ("children", StringsJson(el.children))
    ];
    if |el.onPress| == 0 && |el.onChange| == 0 then
      JObj(fields)
    else
      JObj(fields + [("on", OnJson(el))])
  }

  function ActionJson(action: Action): JsonVal
  {
    var params: seq<(string, JsonVal)> :=
      if action.name == "tap" then [("tapId", JInt(action.tapId))]
      else if action.name == "edit" then [("fieldId", JInt(action.fieldId))]
      else if action.name == "slide" then [("sliderId", JInt(action.sliderId))]
      else [];
    JObj([("action", JStr(action.name)), ("params", JObj(params))])
  }

  function OnJson(el: Element): JsonVal
  {
    var press: seq<(string, JsonVal)> :=
      if |el.onPress| == 1 then [("press", ActionJson(el.onPress[0]))] else [];
    var change: seq<(string, JsonVal)> :=
      if |el.onChange| == 1 then [("change", ActionJson(el.onChange[0]))] else [];
    JObj(press + change)
  }

  function ElementFields(elements: seq<(string, Element)>): seq<(string, JsonVal)>
    decreases |elements|
  {
    if |elements| == 0 then []
    else [(elements[0].0, ElementJson(elements[0].1))] + ElementFields(elements[1..])
  }

  function SpecJson(spec: Spec): JsonVal
  {
    JObj([
      ("root", JStr(spec.root)),
      ("elements", JObj(ElementFields(spec.elements)))
    ])
  }

  function SerializeSpec(spec: Spec): string
  {
    Serialize(SpecJson(spec))
  }

  lemma SerializeSpecBraces(spec: Spec)
    ensures |SerializeSpec(spec)| >= 2
    ensures SerializeSpec(spec)[0] == '{'
    ensures SerializeSpec(spec)[|SerializeSpec(spec)| - 1] == '}'
  {
    SerializeObjectBraces([
      ("root", JStr(spec.root)),
      ("elements", JObj(ElementFields(spec.elements)))
    ]);
  }

  function StackEl(children: seq<string>): Element
  {
    Element("Stack", [("direction", JStr("vertical")), ("gap", JStr("md"))], children, [], [])
  }

  function GridEl(columns: int, children: seq<string>): Element
  {
    Element("Grid", [("columns", JInt(columns)), ("gap", JStr("sm"))], children, [], [])
  }

  function CardEl(title: string, children: seq<string>): Element
  {
    Element("Card", [("title", JStr(title))], children, [], [])
  }

  function HeadingEl(text: string, level: string): Element
  {
    Element("Heading", [("text", JStr(text)), ("level", JStr(level))], [], [], [])
  }

  function TextEl(text: string, variant: string): Element
  {
    Element("Text", [("text", JStr(text)), ("variant", JStr(variant))], [], [], [])
  }

  function BadgeEl(text: string, variant: string): Element
  {
    Element("Badge", [("text", JStr(text)), ("variant", JStr(variant))], [], [], [])
  }

  function ProgressEl(caption: string, value: int, maximum: int): Element
  {
    Element("Progress", [("label", JStr(caption)), ("value", JInt(value)), ("max", JInt(maximum))], [], [], [])
  }

  function ButtonEl(caption: string, enabled: bool, tapId: int, variant: string): Element
  {
    Element(
      "Button",
      [("label", JStr(caption)), ("variant", JStr(variant)), ("disabled", JBool(!enabled))],
      [],
      [Action("tap", tapId, 0, 0)],
      []
    )
  }

  function InputEl(caption: string, fieldName: string, value: string, fieldId: int): Element
  {
    Element(
      "Input",
      [("label", JStr(caption)), ("name", JStr(fieldName)), ("value", JStr(value))],
      [],
      [],
      [Action("edit", 0, fieldId, 0)]
    )
  }

  function SliderEl(caption: string, value: int, minimum: int, maximum: int, sliderId: int): Element
  {
    Element(
      "Slider",
      [("label", JStr(caption)), ("value", JInt(value)), ("min", JInt(minimum)), ("max", JInt(maximum)), ("step", JInt(1))],
      [],
      [],
      [Action("slide", 0, 0, sliderId)]
    )
  }

  function DrawerEl(title: string, description: string, children: seq<string>): Element
  {
    Element("Drawer", [("title", JStr(title)), ("description", JStr(description)), ("open", JBool(true))], children, [], [])
  }

  function VideoEl(poster: string, overlay: string, playing: bool, children: seq<string>): Element
  {
    Element(
      "Video",
      [("poster", JStr(poster)), ("overlay", JStr(overlay)), ("playing", JBool(playing))],
      children,
      [],
      []
    )
  }

  function AlertEl(title: string, message: string, kind: string): Element
  {
    Element("Alert", [("title", JStr(title)), ("message", JStr(message)), ("type", JStr(kind))], [], [], [])
  }

  function SeparatorEl(): Element
  {
    Element("Separator", [("orientation", JStr("horizontal"))], [], [], [])
  }

  lemma ButtonElTap(caption: string, enabled: bool, tapId: int, variant: string)
    ensures |ElementButton(ButtonEl(caption, enabled, tapId, variant))| == 1
    ensures ElementButton(ButtonEl(caption, enabled, tapId, variant))[0].caption == caption
    ensures ElementButton(ButtonEl(caption, enabled, tapId, variant))[0].enabled == enabled
    ensures ElementButton(ButtonEl(caption, enabled, tapId, variant))[0].tapId == tapId
  {
    var el := ButtonEl(caption, enabled, tapId, variant);
    assert el.props[0].0 == "label";
    assert el.props[1].0 == "variant";
    assert el.props[2].0 == "disabled";
    assert PropValue(el.props, "label") == JStr(caption);
    assert PropValue(el.props[1..], "disabled") == PropValue(el.props[2..], "disabled");
    assert PropValue(el.props, "disabled") == JBool(!enabled);
    assert ButtonDisabled(el) == !enabled;
  }

  lemma FindElementAppend(elements: seq<(string, Element)>, id: string, pair: (string, Element))
    ensures FindElement(elements + [pair], id) >= 0 <==>
      FindElement(elements, id) >= 0 || pair.0 == id
    decreases |elements|
  {
    if |elements| == 0 {
    } else {
      FindElementAppend(elements[1..], id, pair);
      assert (elements + [pair])[1..] == elements[1..] + [pair];
    }
  }

  lemma HasTapAppend(elements: seq<(string, Element)>, pair: (string, Element), tapId: int)
    ensures HasTapIn(elements + [pair], tapId) <==>
      HasTapIn(elements, tapId) ||
      (|ElementButton(pair.1)| == 1 && ElementButton(pair.1)[0].tapId == tapId)
    decreases |elements|
  {
    if |elements| == 0 {
    } else {
      HasTapAppend(elements[1..], pair, tapId);
      assert (elements + [pair])[1..] == elements[1..] + [pair];
    }
  }

  lemma HasEnabledTapAppend(elements: seq<(string, Element)>, pair: (string, Element), tapId: int)
    ensures HasEnabledTapIn(elements + [pair], tapId) <==>
      HasEnabledTapIn(elements, tapId) ||
      (|ElementButton(pair.1)| == 1 &&
       ElementButton(pair.1)[0].tapId == tapId &&
       ElementButton(pair.1)[0].enabled)
    decreases |elements|
  {
    if |elements| == 0 {
    } else {
      HasEnabledTapAppend(elements[1..], pair, tapId);
      assert (elements + [pair])[1..] == elements[1..] + [pair];
    }
  }

  lemma HasTypeAppend(elements: seq<(string, Element)>, pair: (string, Element), typ: string)
    ensures HasTypeIn(elements + [pair], typ) <==>
      HasTypeIn(elements, typ) || pair.1.typ == typ
    decreases |elements|
  {
    if |elements| == 0 {
    } else {
      HasTypeAppend(elements[1..], pair, typ);
      assert (elements + [pair])[1..] == elements[1..] + [pair];
    }
  }

  lemma SpecButtonsAppend(elements: seq<(string, Element)>, pair: (string, Element))
    ensures SpecButtonsFrom(elements + [pair]) == SpecButtonsFrom(elements) + ElementButton(pair.1)
    decreases |elements|
  {
    if |elements| == 0 {
    } else {
      SpecButtonsAppend(elements[1..], pair);
      assert (elements + [pair])[1..] == elements[1..] + [pair];
    }
  }

  lemma HeadingTextAppend(elements: seq<(string, Element)>, pair: (string, Element))
    requires HeadingTextIn(elements) != ""
    ensures HeadingTextIn(elements + [pair]) == HeadingTextIn(elements)
    decreases |elements|
  {
    if |elements| == 0 {
    } else if elements[0].1.typ == "Heading" {
      assert (elements + [pair])[0] == elements[0];
    } else {
      HeadingTextAppend(elements[1..], pair);
      assert (elements + [pair])[1..] == elements[1..] + [pair];
    }
  }

  lemma HeadingTextFirst(id: string, text: string, level: string, rest: seq<(string, Element)>)
    ensures HeadingTextIn([(id, HeadingEl(text, level))] + rest) == text
  {
  }

  lemma HasEnabledImpliesHasTap(elements: seq<(string, Element)>, tapId: int)
    requires HasEnabledTapIn(elements, tapId)
    ensures HasTapIn(elements, tapId)
    decreases |elements|
  {
    if |elements| != 0 &&
       !(|ElementButton(elements[0].1)| == 1 && ElementButton(elements[0].1)[0].tapId == tapId) {
      HasEnabledImpliesHasTap(elements[1..], tapId);
    }
  }

  lemma HasTapImpliesButtons(elements: seq<(string, Element)>, tapId: int)
    requires HasTapIn(elements, tapId)
    ensures exists i :: 0 <= i < |SpecButtonsFrom(elements)| &&
      SpecButtonsFrom(elements)[i].tapId == tapId
    decreases |elements|
  {
    if |ElementButton(elements[0].1)| == 1 && ElementButton(elements[0].1)[0].tapId == tapId {
      assert SpecButtonsFrom(elements)[0].tapId == tapId;
    } else {
      HasTapImpliesButtons(elements[1..], tapId);
      var i :| 0 <= i < |SpecButtonsFrom(elements[1..])| &&
        SpecButtonsFrom(elements[1..])[i].tapId == tapId;
      if |ElementButton(elements[0].1)| == 0 {
        assert SpecButtonsFrom(elements)[i] == SpecButtonsFrom(elements[1..])[i];
      } else {
        assert SpecButtonsFrom(elements)[i + 1] == SpecButtonsFrom(elements[1..])[i];
      }
    }
  }

  lemma HasEnabledTapImpliesButtons(elements: seq<(string, Element)>, tapId: int)
    requires HasEnabledTapIn(elements, tapId)
    ensures exists i :: 0 <= i < |SpecButtonsFrom(elements)| &&
      SpecButtonsFrom(elements)[i].tapId == tapId &&
      SpecButtonsFrom(elements)[i].enabled
    decreases |elements|
  {
    if |ElementButton(elements[0].1)| == 1 &&
       ElementButton(elements[0].1)[0].tapId == tapId &&
       ElementButton(elements[0].1)[0].enabled {
      assert SpecButtonsFrom(elements)[0] == ElementButton(elements[0].1)[0];
    } else {
      HasEnabledTapImpliesButtons(elements[1..], tapId);
      var i :| 0 <= i < |SpecButtonsFrom(elements[1..])| &&
        SpecButtonsFrom(elements[1..])[i].tapId == tapId &&
        SpecButtonsFrom(elements[1..])[i].enabled;
      if |ElementButton(elements[0].1)| == 0 {
        assert SpecButtonsFrom(elements)[i] == SpecButtonsFrom(elements[1..])[i];
      } else {
        assert SpecButtonsFrom(elements)[i + 1] == SpecButtonsFrom(elements[1..])[i];
      }
    }
  }
}
