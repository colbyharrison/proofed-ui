// Class Overlay
// Dafny class Overlay compiled into Java
package Screen;

@SuppressWarnings({"unchecked", "deprecation"})
public class Overlay {
  public dafny.DafnySequence<? extends dafny.CodePoint> _title;
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _lines;
  public dafny.DafnySequence<? extends ScreenField> _fields;
  public dafny.DafnySequence<? extends ScreenSlider> _sliders;
  public dafny.DafnySequence<? extends ScreenButton> _buttons;
  public Overlay (dafny.DafnySequence<? extends dafny.CodePoint> title, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> lines, dafny.DafnySequence<? extends ScreenField> fields, dafny.DafnySequence<? extends ScreenSlider> sliders, dafny.DafnySequence<? extends ScreenButton> buttons) {
    this._title = title;
    this._lines = lines;
    this._fields = fields;
    this._sliders = sliders;
    this._buttons = buttons;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Overlay o = (Overlay)other;
    return true && java.util.Objects.equals(this._title, o._title) && java.util.Objects.equals(this._lines, o._lines) && java.util.Objects.equals(this._fields, o._fields) && java.util.Objects.equals(this._sliders, o._sliders) && java.util.Objects.equals(this._buttons, o._buttons);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._title);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._lines);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._fields);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._sliders);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._buttons);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Screen.Overlay.Overlay");
    s.append("(");
    s.append(dafny.Helpers.ToStringLiteral(this._title));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._lines));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._fields));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._sliders));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._buttons));
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<Overlay> _TYPE = dafny.TypeDescriptor.<Overlay>referenceWithInitializer(Overlay.class, () -> Overlay.Default());
  public static dafny.TypeDescriptor<Overlay> _typeDescriptor() {
    return (dafny.TypeDescriptor<Overlay>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final Overlay theDefault = Overlay.create(dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)), dafny.DafnySequence.<ScreenField> empty(ScreenField._typeDescriptor()), dafny.DafnySequence.<ScreenSlider> empty(ScreenSlider._typeDescriptor()), dafny.DafnySequence.<ScreenButton> empty(ScreenButton._typeDescriptor()));
  public static Overlay Default() {
    return theDefault;
  }
  public static Overlay create(dafny.DafnySequence<? extends dafny.CodePoint> title, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> lines, dafny.DafnySequence<? extends ScreenField> fields, dafny.DafnySequence<? extends ScreenSlider> sliders, dafny.DafnySequence<? extends ScreenButton> buttons) {
    return new Overlay(title, lines, fields, sliders, buttons);
  }
  public static Overlay create_Overlay(dafny.DafnySequence<? extends dafny.CodePoint> title, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> lines, dafny.DafnySequence<? extends ScreenField> fields, dafny.DafnySequence<? extends ScreenSlider> sliders, dafny.DafnySequence<? extends ScreenButton> buttons) {
    return create(title, lines, fields, sliders, buttons);
  }
  public boolean is_Overlay() { return true; }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_title() {
    return this._title;
  }
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> dtor_lines() {
    return this._lines;
  }
  public dafny.DafnySequence<? extends ScreenField> dtor_fields() {
    return this._fields;
  }
  public dafny.DafnySequence<? extends ScreenSlider> dtor_sliders() {
    return this._sliders;
  }
  public dafny.DafnySequence<? extends ScreenButton> dtor_buttons() {
    return this._buttons;
  }
}
