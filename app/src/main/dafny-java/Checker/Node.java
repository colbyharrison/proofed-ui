// Class Node
// Dafny class Node compiled into Java
package Checker;

@SuppressWarnings({"unchecked", "deprecation"})
public class Node {
  public dafny.DafnySequence<? extends dafny.CodePoint> _id;
  public dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> _props;
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _children;
  public java.math.BigInteger _tapId;
  public java.math.BigInteger _fieldId;
  public java.math.BigInteger _sliderId;
  public boolean _hasTap;
  public boolean _hasField;
  public boolean _hasSlider;
  public Node (dafny.DafnySequence<? extends dafny.CodePoint> id, dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> props, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> children, java.math.BigInteger tapId, java.math.BigInteger fieldId, java.math.BigInteger sliderId, boolean hasTap, boolean hasField, boolean hasSlider) {
    this._id = id;
    this._props = props;
    this._children = children;
    this._tapId = tapId;
    this._fieldId = fieldId;
    this._sliderId = sliderId;
    this._hasTap = hasTap;
    this._hasField = hasField;
    this._hasSlider = hasSlider;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Node o = (Node)other;
    return true && java.util.Objects.equals(this._id, o._id) && java.util.Objects.equals(this._props, o._props) && java.util.Objects.equals(this._children, o._children) && java.util.Objects.equals(this._tapId, o._tapId) && java.util.Objects.equals(this._fieldId, o._fieldId) && java.util.Objects.equals(this._sliderId, o._sliderId) && this._hasTap == o._hasTap && this._hasField == o._hasField && this._hasSlider == o._hasSlider;
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._id);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._props);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._children);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._tapId);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._fieldId);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._sliderId);
    hash = ((hash << 5) + hash) + Boolean.hashCode(this._hasTap);
    hash = ((hash << 5) + hash) + Boolean.hashCode(this._hasField);
    hash = ((hash << 5) + hash) + Boolean.hashCode(this._hasSlider);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Checker.Node.Node");
    s.append("(");
    s.append(dafny.Helpers.ToStringLiteral(this._id));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._props));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._children));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._tapId));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._fieldId));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._sliderId));
    s.append(", ");
    s.append(this._hasTap);
    s.append(", ");
    s.append(this._hasField);
    s.append(", ");
    s.append(this._hasSlider);
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<Node> _TYPE = dafny.TypeDescriptor.<Node>referenceWithInitializer(Node.class, () -> Node.Default());
  public static dafny.TypeDescriptor<Node> _typeDescriptor() {
    return (dafny.TypeDescriptor<Node>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final Node theDefault = Node.create(dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> empty(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Json.JsonVal._typeDescriptor())), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)), java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, false, false, false);
  public static Node Default() {
    return theDefault;
  }
  public static Node create(dafny.DafnySequence<? extends dafny.CodePoint> id, dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> props, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> children, java.math.BigInteger tapId, java.math.BigInteger fieldId, java.math.BigInteger sliderId, boolean hasTap, boolean hasField, boolean hasSlider) {
    return new Node(id, props, children, tapId, fieldId, sliderId, hasTap, hasField, hasSlider);
  }
  public static Node create_Node(dafny.DafnySequence<? extends dafny.CodePoint> id, dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> props, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> children, java.math.BigInteger tapId, java.math.BigInteger fieldId, java.math.BigInteger sliderId, boolean hasTap, boolean hasField, boolean hasSlider) {
    return create(id, props, children, tapId, fieldId, sliderId, hasTap, hasField, hasSlider);
  }
  public boolean is_Node() { return true; }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_id() {
    return this._id;
  }
  public dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Json.JsonVal>> dtor_props() {
    return this._props;
  }
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> dtor_children() {
    return this._children;
  }
  public java.math.BigInteger dtor_tapId() {
    return this._tapId;
  }
  public java.math.BigInteger dtor_fieldId() {
    return this._fieldId;
  }
  public java.math.BigInteger dtor_sliderId() {
    return this._sliderId;
  }
  public boolean dtor_hasTap() {
    return this._hasTap;
  }
  public boolean dtor_hasField() {
    return this._hasField;
  }
  public boolean dtor_hasSlider() {
    return this._hasSlider;
  }
}
