// Class Action
// Dafny class Action compiled into Java
package Screen;

@SuppressWarnings({"unchecked", "deprecation"})
public class Action {
  public dafny.DafnySequence<? extends dafny.CodePoint> _name;
  public java.math.BigInteger _tapId;
  public java.math.BigInteger _fieldId;
  public java.math.BigInteger _sliderId;
  public Action (dafny.DafnySequence<? extends dafny.CodePoint> name, java.math.BigInteger tapId, java.math.BigInteger fieldId, java.math.BigInteger sliderId) {
    this._name = name;
    this._tapId = tapId;
    this._fieldId = fieldId;
    this._sliderId = sliderId;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Action o = (Action)other;
    return true && java.util.Objects.equals(this._name, o._name) && java.util.Objects.equals(this._tapId, o._tapId) && java.util.Objects.equals(this._fieldId, o._fieldId) && java.util.Objects.equals(this._sliderId, o._sliderId);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._name);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._tapId);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._fieldId);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._sliderId);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Screen.Action.Action");
    s.append("(");
    s.append(dafny.Helpers.ToStringLiteral(this._name));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._tapId));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._fieldId));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._sliderId));
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<Action> _TYPE = dafny.TypeDescriptor.<Action>referenceWithInitializer(Action.class, () -> Action.Default());
  public static dafny.TypeDescriptor<Action> _typeDescriptor() {
    return (dafny.TypeDescriptor<Action>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final Action theDefault = Action.create(dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO);
  public static Action Default() {
    return theDefault;
  }
  public static Action create(dafny.DafnySequence<? extends dafny.CodePoint> name, java.math.BigInteger tapId, java.math.BigInteger fieldId, java.math.BigInteger sliderId) {
    return new Action(name, tapId, fieldId, sliderId);
  }
  public static Action create_Action(dafny.DafnySequence<? extends dafny.CodePoint> name, java.math.BigInteger tapId, java.math.BigInteger fieldId, java.math.BigInteger sliderId) {
    return create(name, tapId, fieldId, sliderId);
  }
  public boolean is_Action() { return true; }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_name() {
    return this._name;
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
}
