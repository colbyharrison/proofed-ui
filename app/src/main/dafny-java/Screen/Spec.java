// Class Spec
// Dafny class Spec compiled into Java
package Screen;

@SuppressWarnings({"unchecked", "deprecation"})
public class Spec {
  public dafny.DafnySequence<? extends dafny.CodePoint> _root;
  public dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>> _elements;
  public Spec (dafny.DafnySequence<? extends dafny.CodePoint> root, dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>> elements) {
    this._root = root;
    this._elements = elements;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Spec o = (Spec)other;
    return true && java.util.Objects.equals(this._root, o._root) && java.util.Objects.equals(this._elements, o._elements);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._root);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._elements);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Screen.Spec.Spec");
    s.append("(");
    s.append(dafny.Helpers.ToStringLiteral(this._root));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._elements));
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<Spec> _TYPE = dafny.TypeDescriptor.<Spec>referenceWithInitializer(Spec.class, () -> Spec.Default());
  public static dafny.TypeDescriptor<Spec> _typeDescriptor() {
    return (dafny.TypeDescriptor<Spec>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final Spec theDefault = Spec.create(dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>> empty(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Element>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Element._typeDescriptor())));
  public static Spec Default() {
    return theDefault;
  }
  public static Spec create(dafny.DafnySequence<? extends dafny.CodePoint> root, dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>> elements) {
    return new Spec(root, elements);
  }
  public static Spec create_Spec(dafny.DafnySequence<? extends dafny.CodePoint> root, dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>> elements) {
    return create(root, elements);
  }
  public boolean is_Spec() { return true; }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_root() {
    return this._root;
  }
  public dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Element>> dtor_elements() {
    return this._elements;
  }
}
