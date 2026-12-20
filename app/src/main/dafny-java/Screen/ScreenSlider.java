// Class ScreenSlider
// Dafny class ScreenSlider compiled into Java
package Screen;

@SuppressWarnings({"unchecked", "deprecation"})
public class ScreenSlider {
  public java.math.BigInteger _sliderId;
  public dafny.DafnySequence<? extends dafny.CodePoint> _caption;
  public java.math.BigInteger _value;
  public java.math.BigInteger _min;
  public java.math.BigInteger _max;
  public ScreenSlider (java.math.BigInteger sliderId, dafny.DafnySequence<? extends dafny.CodePoint> caption, java.math.BigInteger value, java.math.BigInteger min, java.math.BigInteger max) {
    this._sliderId = sliderId;
    this._caption = caption;
    this._value = value;
    this._min = min;
    this._max = max;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    ScreenSlider o = (ScreenSlider)other;
    return true && java.util.Objects.equals(this._sliderId, o._sliderId) && java.util.Objects.equals(this._caption, o._caption) && java.util.Objects.equals(this._value, o._value) && java.util.Objects.equals(this._min, o._min) && java.util.Objects.equals(this._max, o._max);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._sliderId);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._caption);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._value);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._min);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._max);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Screen.ScreenSlider.ScreenSlider");
    s.append("(");
    s.append(dafny.Helpers.toString(this._sliderId));
    s.append(", ");
    s.append(dafny.Helpers.ToStringLiteral(this._caption));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._value));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._min));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._max));
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<ScreenSlider> _TYPE = dafny.TypeDescriptor.<ScreenSlider>referenceWithInitializer(ScreenSlider.class, () -> ScreenSlider.Default());
  public static dafny.TypeDescriptor<ScreenSlider> _typeDescriptor() {
    return (dafny.TypeDescriptor<ScreenSlider>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final ScreenSlider theDefault = ScreenSlider.create(java.math.BigInteger.ZERO, dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO);
  public static ScreenSlider Default() {
    return theDefault;
  }
  public static ScreenSlider create(java.math.BigInteger sliderId, dafny.DafnySequence<? extends dafny.CodePoint> caption, java.math.BigInteger value, java.math.BigInteger min, java.math.BigInteger max) {
    return new ScreenSlider(sliderId, caption, value, min, max);
  }
  public static ScreenSlider create_ScreenSlider(java.math.BigInteger sliderId, dafny.DafnySequence<? extends dafny.CodePoint> caption, java.math.BigInteger value, java.math.BigInteger min, java.math.BigInteger max) {
    return create(sliderId, caption, value, min, max);
  }
  public boolean is_ScreenSlider() { return true; }
  public java.math.BigInteger dtor_sliderId() {
    return this._sliderId;
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_caption() {
    return this._caption;
  }
  public java.math.BigInteger dtor_value() {
    return this._value;
  }
  public java.math.BigInteger dtor_min() {
    return this._min;
  }
  public java.math.BigInteger dtor_max() {
    return this._max;
  }
}
