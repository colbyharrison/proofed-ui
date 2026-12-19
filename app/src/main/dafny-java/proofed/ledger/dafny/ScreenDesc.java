// Class ScreenDesc
// Dafny class ScreenDesc compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public class ScreenDesc {
  public dafny.DafnySequence<? extends dafny.CodePoint> _title;
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _lines;
  public dafny.DafnySequence<? extends ScreenField> _fields;
  public dafny.DafnySequence<? extends ScreenButton> _buttons;
  public ScreenDesc (dafny.DafnySequence<? extends dafny.CodePoint> title, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> lines, dafny.DafnySequence<? extends ScreenField> fields, dafny.DafnySequence<? extends ScreenButton> buttons) {
    this._title = title;
    this._lines = lines;
    this._fields = fields;
    this._buttons = buttons;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    ScreenDesc o = (ScreenDesc)other;
    return true && java.util.Objects.equals(this._title, o._title) && java.util.Objects.equals(this._lines, o._lines) && java.util.Objects.equals(this._fields, o._fields) && java.util.Objects.equals(this._buttons, o._buttons);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._title);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._lines);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._fields);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._buttons);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("BankApp.ScreenDesc.ScreenDesc");
    s.append("(");
    s.append(dafny.Helpers.ToStringLiteral(this._title));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._lines));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._fields));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._buttons));
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<ScreenDesc> _TYPE = dafny.TypeDescriptor.<ScreenDesc>referenceWithInitializer(ScreenDesc.class, () -> ScreenDesc.Default());
  public static dafny.TypeDescriptor<ScreenDesc> _typeDescriptor() {
    return (dafny.TypeDescriptor<ScreenDesc>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final ScreenDesc theDefault = ScreenDesc.create(dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)), dafny.DafnySequence.<ScreenField> empty(ScreenField._typeDescriptor()), dafny.DafnySequence.<ScreenButton> empty(ScreenButton._typeDescriptor()));
  public static ScreenDesc Default() {
    return theDefault;
  }
  public static ScreenDesc create(dafny.DafnySequence<? extends dafny.CodePoint> title, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> lines, dafny.DafnySequence<? extends ScreenField> fields, dafny.DafnySequence<? extends ScreenButton> buttons) {
    return new ScreenDesc(title, lines, fields, buttons);
  }
  public static ScreenDesc create_ScreenDesc(dafny.DafnySequence<? extends dafny.CodePoint> title, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> lines, dafny.DafnySequence<? extends ScreenField> fields, dafny.DafnySequence<? extends ScreenButton> buttons) {
    return create(title, lines, fields, buttons);
  }
  public boolean is_ScreenDesc() { return true; }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_title() {
    return this._title;
  }
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> dtor_lines() {
    return this._lines;
  }
  public dafny.DafnySequence<? extends ScreenField> dtor_fields() {
    return this._fields;
  }
  public dafny.DafnySequence<? extends ScreenButton> dtor_buttons() {
    return this._buttons;
  }
}
