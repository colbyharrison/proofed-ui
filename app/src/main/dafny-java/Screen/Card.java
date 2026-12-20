// Class Card
// Dafny class Card compiled into Java
package Screen;

@SuppressWarnings({"unchecked", "deprecation"})
public class Card {
  public dafny.DafnySequence<? extends dafny.CodePoint> _title;
  public dafny.DafnySequence<? extends ScreenBadge> _badges;
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _lines;
  public dafny.DafnySequence<? extends ScreenProgress> _progress;
  public dafny.DafnySequence<? extends ScreenButton> _buttons;
  public Card (dafny.DafnySequence<? extends dafny.CodePoint> title, dafny.DafnySequence<? extends ScreenBadge> badges, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> lines, dafny.DafnySequence<? extends ScreenProgress> progress, dafny.DafnySequence<? extends ScreenButton> buttons) {
    this._title = title;
    this._badges = badges;
    this._lines = lines;
    this._progress = progress;
    this._buttons = buttons;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Card o = (Card)other;
    return true && java.util.Objects.equals(this._title, o._title) && java.util.Objects.equals(this._badges, o._badges) && java.util.Objects.equals(this._lines, o._lines) && java.util.Objects.equals(this._progress, o._progress) && java.util.Objects.equals(this._buttons, o._buttons);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._title);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._badges);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._lines);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._progress);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._buttons);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Screen.Card.Card");
    s.append("(");
    s.append(dafny.Helpers.ToStringLiteral(this._title));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._badges));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._lines));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._progress));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._buttons));
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<Card> _TYPE = dafny.TypeDescriptor.<Card>referenceWithInitializer(Card.class, () -> Card.Default());
  public static dafny.TypeDescriptor<Card> _typeDescriptor() {
    return (dafny.TypeDescriptor<Card>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final Card theDefault = Card.create(dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<ScreenBadge> empty(ScreenBadge._typeDescriptor()), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)), dafny.DafnySequence.<ScreenProgress> empty(ScreenProgress._typeDescriptor()), dafny.DafnySequence.<ScreenButton> empty(ScreenButton._typeDescriptor()));
  public static Card Default() {
    return theDefault;
  }
  public static Card create(dafny.DafnySequence<? extends dafny.CodePoint> title, dafny.DafnySequence<? extends ScreenBadge> badges, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> lines, dafny.DafnySequence<? extends ScreenProgress> progress, dafny.DafnySequence<? extends ScreenButton> buttons) {
    return new Card(title, badges, lines, progress, buttons);
  }
  public static Card create_Card(dafny.DafnySequence<? extends dafny.CodePoint> title, dafny.DafnySequence<? extends ScreenBadge> badges, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> lines, dafny.DafnySequence<? extends ScreenProgress> progress, dafny.DafnySequence<? extends ScreenButton> buttons) {
    return create(title, badges, lines, progress, buttons);
  }
  public boolean is_Card() { return true; }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_title() {
    return this._title;
  }
  public dafny.DafnySequence<? extends ScreenBadge> dtor_badges() {
    return this._badges;
  }
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> dtor_lines() {
    return this._lines;
  }
  public dafny.DafnySequence<? extends ScreenProgress> dtor_progress() {
    return this._progress;
  }
  public dafny.DafnySequence<? extends ScreenButton> dtor_buttons() {
    return this._buttons;
  }
}
