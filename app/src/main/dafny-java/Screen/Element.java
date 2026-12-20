// Class Element
// Dafny class Element compiled into Java
package Screen;

@SuppressWarnings({"unchecked", "deprecation"})
public class Element {
  public dafny.DafnySequence<? extends dafny.CodePoint> _typ;
  public dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> _props;
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _children;
  public dafny.DafnySequence<? extends Action> _onPress;
  public dafny.DafnySequence<? extends Action> _onChange;
  public Element (dafny.DafnySequence<? extends dafny.CodePoint> typ, dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> props, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> children, dafny.DafnySequence<? extends Action> onPress, dafny.DafnySequence<? extends Action> onChange) {
    this._typ = typ;
    this._props = props;
    this._children = children;
    this._onPress = onPress;
    this._onChange = onChange;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Element o = (Element)other;
    return true && java.util.Objects.equals(this._typ, o._typ) && java.util.Objects.equals(this._props, o._props) && java.util.Objects.equals(this._children, o._children) && java.util.Objects.equals(this._onPress, o._onPress) && java.util.Objects.equals(this._onChange, o._onChange);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._typ);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._props);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._children);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._onPress);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._onChange);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Screen.Element.Element");
    s.append("(");
    s.append(dafny.Helpers.ToStringLiteral(this._typ));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._props));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._children));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._onPress));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._onChange));
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<Element> _TYPE = dafny.TypeDescriptor.<Element>referenceWithInitializer(Element.class, () -> Element.Default());
  public static dafny.TypeDescriptor<Element> _typeDescriptor() {
    return (dafny.TypeDescriptor<Element>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final Element theDefault = Element.create(dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> empty(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor())), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)), dafny.DafnySequence.<Action> empty(Action._typeDescriptor()), dafny.DafnySequence.<Action> empty(Action._typeDescriptor()));
  public static Element Default() {
    return theDefault;
  }
  public static Element create(dafny.DafnySequence<? extends dafny.CodePoint> typ, dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> props, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> children, dafny.DafnySequence<? extends Action> onPress, dafny.DafnySequence<? extends Action> onChange) {
    return new Element(typ, props, children, onPress, onChange);
  }
  public static Element create_Element(dafny.DafnySequence<? extends dafny.CodePoint> typ, dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> props, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> children, dafny.DafnySequence<? extends Action> onPress, dafny.DafnySequence<? extends Action> onChange) {
    return create(typ, props, children, onPress, onChange);
  }
  public boolean is_Element() { return true; }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_typ() {
    return this._typ;
  }
  public dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> dtor_props() {
    return this._props;
  }
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> dtor_children() {
    return this._children;
  }
  public dafny.DafnySequence<? extends Action> dtor_onPress() {
    return this._onPress;
  }
  public dafny.DafnySequence<? extends Action> dtor_onChange() {
    return this._onChange;
  }
}
