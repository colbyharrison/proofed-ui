// Class ScreenButton
// Dafny class ScreenButton compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public class ScreenButton {
  public dafny.DafnySequence<? extends dafny.CodePoint> _caption;
  public boolean _enabled;
  public java.math.BigInteger _tapId;
  public ScreenButton (dafny.DafnySequence<? extends dafny.CodePoint> caption, boolean enabled, java.math.BigInteger tapId) {
    this._caption = caption;
    this._enabled = enabled;
    this._tapId = tapId;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    ScreenButton o = (ScreenButton)other;
    return true && java.util.Objects.equals(this._caption, o._caption) && this._enabled == o._enabled && java.util.Objects.equals(this._tapId, o._tapId);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._caption);
    hash = ((hash << 5) + hash) + Boolean.hashCode(this._enabled);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._tapId);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("BankApp.ScreenButton.ScreenButton");
    s.append("(");
    s.append(dafny.Helpers.ToStringLiteral(this._caption));
    s.append(", ");
    s.append(this._enabled);
    s.append(", ");
    s.append(dafny.Helpers.toString(this._tapId));
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<ScreenButton> _TYPE = dafny.TypeDescriptor.<ScreenButton>referenceWithInitializer(ScreenButton.class, () -> ScreenButton.Default());
  public static dafny.TypeDescriptor<ScreenButton> _typeDescriptor() {
    return (dafny.TypeDescriptor<ScreenButton>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final ScreenButton theDefault = ScreenButton.create(dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), false, java.math.BigInteger.ZERO);
  public static ScreenButton Default() {
    return theDefault;
  }
  public static ScreenButton create(dafny.DafnySequence<? extends dafny.CodePoint> caption, boolean enabled, java.math.BigInteger tapId) {
    return new ScreenButton(caption, enabled, tapId);
  }
  public static ScreenButton create_ScreenButton(dafny.DafnySequence<? extends dafny.CodePoint> caption, boolean enabled, java.math.BigInteger tapId) {
    return create(caption, enabled, tapId);
  }
  public boolean is_ScreenButton() { return true; }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_caption() {
    return this._caption;
  }
  public boolean dtor_enabled() {
    return this._enabled;
  }
  public java.math.BigInteger dtor_tapId() {
    return this._tapId;
  }
}
