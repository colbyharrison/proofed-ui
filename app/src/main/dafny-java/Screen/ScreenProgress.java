// Class ScreenProgress
// Dafny class ScreenProgress compiled into Java
package Screen;

@SuppressWarnings({"unchecked", "deprecation"})
public class ScreenProgress {
  public dafny.DafnySequence<? extends dafny.CodePoint> _caption;
  public java.math.BigInteger _value;
  public java.math.BigInteger _maximum;
  public ScreenProgress (dafny.DafnySequence<? extends dafny.CodePoint> caption, java.math.BigInteger value, java.math.BigInteger maximum) {
    this._caption = caption;
    this._value = value;
    this._maximum = maximum;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    ScreenProgress o = (ScreenProgress)other;
    return true && java.util.Objects.equals(this._caption, o._caption) && java.util.Objects.equals(this._value, o._value) && java.util.Objects.equals(this._maximum, o._maximum);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._caption);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._value);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._maximum);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Screen.ScreenProgress.ScreenProgress");
    s.append("(");
    s.append(dafny.Helpers.ToStringLiteral(this._caption));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._value));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._maximum));
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<ScreenProgress> _TYPE = dafny.TypeDescriptor.<ScreenProgress>referenceWithInitializer(ScreenProgress.class, () -> ScreenProgress.Default());
  public static dafny.TypeDescriptor<ScreenProgress> _typeDescriptor() {
    return (dafny.TypeDescriptor<ScreenProgress>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final ScreenProgress theDefault = ScreenProgress.create(dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), java.math.BigInteger.ZERO, java.math.BigInteger.ZERO);
  public static ScreenProgress Default() {
    return theDefault;
  }
  public static ScreenProgress create(dafny.DafnySequence<? extends dafny.CodePoint> caption, java.math.BigInteger value, java.math.BigInteger maximum) {
    return new ScreenProgress(caption, value, maximum);
  }
  public static ScreenProgress create_ScreenProgress(dafny.DafnySequence<? extends dafny.CodePoint> caption, java.math.BigInteger value, java.math.BigInteger maximum) {
    return create(caption, value, maximum);
  }
  public boolean is_ScreenProgress() { return true; }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_caption() {
    return this._caption;
  }
  public java.math.BigInteger dtor_value() {
    return this._value;
  }
  public java.math.BigInteger dtor_maximum() {
    return this._maximum;
  }
}
