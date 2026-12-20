// Class Screen
// Dafny class Screen compiled into Java
package Checker;

@SuppressWarnings({"unchecked", "deprecation"})
public class Screen {
  public dafny.DafnySequence<? extends dafny.CodePoint> _root;
  public dafny.DafnySequence<? extends Node> _nodes;
  public Screen (dafny.DafnySequence<? extends dafny.CodePoint> root, dafny.DafnySequence<? extends Node> nodes) {
    this._root = root;
    this._nodes = nodes;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Screen o = (Screen)other;
    return true && java.util.Objects.equals(this._root, o._root) && java.util.Objects.equals(this._nodes, o._nodes);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._root);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._nodes);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Checker.Screen.Screen");
    s.append("(");
    s.append(dafny.Helpers.ToStringLiteral(this._root));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._nodes));
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<Screen> _TYPE = dafny.TypeDescriptor.<Screen>referenceWithInitializer(Screen.class, () -> Screen.Default());
  public static dafny.TypeDescriptor<Screen> _typeDescriptor() {
    return (dafny.TypeDescriptor<Screen>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final Screen theDefault = Screen.create(dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<Node> empty(Node._typeDescriptor()));
  public static Screen Default() {
    return theDefault;
  }
  public static Screen create(dafny.DafnySequence<? extends dafny.CodePoint> root, dafny.DafnySequence<? extends Node> nodes) {
    return new Screen(root, nodes);
  }
  public static Screen create_Screen(dafny.DafnySequence<? extends dafny.CodePoint> root, dafny.DafnySequence<? extends Node> nodes) {
    return create(root, nodes);
  }
  public boolean is_Screen() { return true; }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_root() {
    return this._root;
  }
  public dafny.DafnySequence<? extends Node> dtor_nodes() {
    return this._nodes;
  }
}
