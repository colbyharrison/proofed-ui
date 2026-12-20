// Class ScreenBadge
// Dafny class ScreenBadge compiled into Java
package Screen;

@SuppressWarnings({"unchecked", "deprecation"})
public class ScreenBadge {
  public dafny.DafnySequence<? extends dafny.CodePoint> _text;
  public Tone _tone;
  public ScreenBadge (dafny.DafnySequence<? extends dafny.CodePoint> text, Tone tone) {
    this._text = text;
    this._tone = tone;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    ScreenBadge o = (ScreenBadge)other;
    return true && java.util.Objects.equals(this._text, o._text) && java.util.Objects.equals(this._tone, o._tone);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._text);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._tone);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Screen.ScreenBadge.ScreenBadge");
    s.append("(");
    s.append(dafny.Helpers.ToStringLiteral(this._text));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._tone));
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<ScreenBadge> _TYPE = dafny.TypeDescriptor.<ScreenBadge>referenceWithInitializer(ScreenBadge.class, () -> ScreenBadge.Default());
  public static dafny.TypeDescriptor<ScreenBadge> _typeDescriptor() {
    return (dafny.TypeDescriptor<ScreenBadge>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final ScreenBadge theDefault = ScreenBadge.create(dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), Tone.Default());
  public static ScreenBadge Default() {
    return theDefault;
  }
  public static ScreenBadge create(dafny.DafnySequence<? extends dafny.CodePoint> text, Tone tone) {
    return new ScreenBadge(text, tone);
  }
  public static ScreenBadge create_ScreenBadge(dafny.DafnySequence<? extends dafny.CodePoint> text, Tone tone) {
    return create(text, tone);
  }
  public boolean is_ScreenBadge() { return true; }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_text() {
    return this._text;
  }
  public Tone dtor_tone() {
    return this._tone;
  }
}
