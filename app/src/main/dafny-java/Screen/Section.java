// Class Section
// Dafny class Section compiled into Java
package Screen;

@SuppressWarnings({"unchecked", "deprecation"})
public class Section {
  public dafny.DafnySequence<? extends dafny.CodePoint> _title;
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _lines;
  public dafny.DafnySequence<? extends Card> _cards;
  public dafny.DafnySequence<? extends ScreenField> _fields;
  public dafny.DafnySequence<? extends ScreenSlider> _sliders;
  public dafny.DafnySequence<? extends ScreenButton> _buttons;
  public dafny.DafnySequence<? extends VideoRegion> _video;
  public Section (dafny.DafnySequence<? extends dafny.CodePoint> title, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> lines, dafny.DafnySequence<? extends Card> cards, dafny.DafnySequence<? extends ScreenField> fields, dafny.DafnySequence<? extends ScreenSlider> sliders, dafny.DafnySequence<? extends ScreenButton> buttons, dafny.DafnySequence<? extends VideoRegion> video) {
    this._title = title;
    this._lines = lines;
    this._cards = cards;
    this._fields = fields;
    this._sliders = sliders;
    this._buttons = buttons;
    this._video = video;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Section o = (Section)other;
    return true && java.util.Objects.equals(this._title, o._title) && java.util.Objects.equals(this._lines, o._lines) && java.util.Objects.equals(this._cards, o._cards) && java.util.Objects.equals(this._fields, o._fields) && java.util.Objects.equals(this._sliders, o._sliders) && java.util.Objects.equals(this._buttons, o._buttons) && java.util.Objects.equals(this._video, o._video);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._title);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._lines);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._cards);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._fields);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._sliders);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._buttons);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._video);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Screen.Section.Section");
    s.append("(");
    s.append(dafny.Helpers.ToStringLiteral(this._title));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._lines));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._cards));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._fields));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._sliders));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._buttons));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._video));
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<Section> _TYPE = dafny.TypeDescriptor.<Section>referenceWithInitializer(Section.class, () -> Section.Default());
  public static dafny.TypeDescriptor<Section> _typeDescriptor() {
    return (dafny.TypeDescriptor<Section>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final Section theDefault = Section.create(dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)), dafny.DafnySequence.<Card> empty(Card._typeDescriptor()), dafny.DafnySequence.<ScreenField> empty(ScreenField._typeDescriptor()), dafny.DafnySequence.<ScreenSlider> empty(ScreenSlider._typeDescriptor()), dafny.DafnySequence.<ScreenButton> empty(ScreenButton._typeDescriptor()), dafny.DafnySequence.<VideoRegion> empty(VideoRegion._typeDescriptor()));
  public static Section Default() {
    return theDefault;
  }
  public static Section create(dafny.DafnySequence<? extends dafny.CodePoint> title, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> lines, dafny.DafnySequence<? extends Card> cards, dafny.DafnySequence<? extends ScreenField> fields, dafny.DafnySequence<? extends ScreenSlider> sliders, dafny.DafnySequence<? extends ScreenButton> buttons, dafny.DafnySequence<? extends VideoRegion> video) {
    return new Section(title, lines, cards, fields, sliders, buttons, video);
  }
  public static Section create_Section(dafny.DafnySequence<? extends dafny.CodePoint> title, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> lines, dafny.DafnySequence<? extends Card> cards, dafny.DafnySequence<? extends ScreenField> fields, dafny.DafnySequence<? extends ScreenSlider> sliders, dafny.DafnySequence<? extends ScreenButton> buttons, dafny.DafnySequence<? extends VideoRegion> video) {
    return create(title, lines, cards, fields, sliders, buttons, video);
  }
  public boolean is_Section() { return true; }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_title() {
    return this._title;
  }
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> dtor_lines() {
    return this._lines;
  }
  public dafny.DafnySequence<? extends Card> dtor_cards() {
    return this._cards;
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
  public dafny.DafnySequence<? extends VideoRegion> dtor_video() {
    return this._video;
  }
}
