// Class ScreenDesc
// Dafny class ScreenDesc compiled into Java
package Screen;

@SuppressWarnings({"unchecked", "deprecation"})
public class ScreenDesc {
  public dafny.DafnySequence<? extends dafny.CodePoint> _title;
  public dafny.DafnySequence<? extends NavItem> _nav;
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _crumbs;
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> _header;
  public dafny.DafnySequence<? extends Section> _sections;
  public dafny.DafnySequence<? extends Overlay> _overlay;
  public ScreenDesc (dafny.DafnySequence<? extends dafny.CodePoint> title, dafny.DafnySequence<? extends NavItem> nav, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> crumbs, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> header, dafny.DafnySequence<? extends Section> sections, dafny.DafnySequence<? extends Overlay> overlay) {
    this._title = title;
    this._nav = nav;
    this._crumbs = crumbs;
    this._header = header;
    this._sections = sections;
    this._overlay = overlay;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    ScreenDesc o = (ScreenDesc)other;
    return true && java.util.Objects.equals(this._title, o._title) && java.util.Objects.equals(this._nav, o._nav) && java.util.Objects.equals(this._crumbs, o._crumbs) && java.util.Objects.equals(this._header, o._header) && java.util.Objects.equals(this._sections, o._sections) && java.util.Objects.equals(this._overlay, o._overlay);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._title);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._nav);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._crumbs);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._header);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._sections);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._overlay);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Screen.ScreenDesc.ScreenDesc");
    s.append("(");
    s.append(dafny.Helpers.ToStringLiteral(this._title));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._nav));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._crumbs));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._header));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._sections));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._overlay));
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<ScreenDesc> _TYPE = dafny.TypeDescriptor.<ScreenDesc>referenceWithInitializer(ScreenDesc.class, () -> ScreenDesc.Default());
  public static dafny.TypeDescriptor<ScreenDesc> _typeDescriptor() {
    return (dafny.TypeDescriptor<ScreenDesc>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final ScreenDesc theDefault = ScreenDesc.create(dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<NavItem> empty(NavItem._typeDescriptor()), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)), dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR)), dafny.DafnySequence.<Section> empty(Section._typeDescriptor()), dafny.DafnySequence.<Overlay> empty(Overlay._typeDescriptor()));
  public static ScreenDesc Default() {
    return theDefault;
  }
  public static ScreenDesc create(dafny.DafnySequence<? extends dafny.CodePoint> title, dafny.DafnySequence<? extends NavItem> nav, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> crumbs, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> header, dafny.DafnySequence<? extends Section> sections, dafny.DafnySequence<? extends Overlay> overlay) {
    return new ScreenDesc(title, nav, crumbs, header, sections, overlay);
  }
  public static ScreenDesc create_ScreenDesc(dafny.DafnySequence<? extends dafny.CodePoint> title, dafny.DafnySequence<? extends NavItem> nav, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> crumbs, dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> header, dafny.DafnySequence<? extends Section> sections, dafny.DafnySequence<? extends Overlay> overlay) {
    return create(title, nav, crumbs, header, sections, overlay);
  }
  public boolean is_ScreenDesc() { return true; }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_title() {
    return this._title;
  }
  public dafny.DafnySequence<? extends NavItem> dtor_nav() {
    return this._nav;
  }
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> dtor_crumbs() {
    return this._crumbs;
  }
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> dtor_header() {
    return this._header;
  }
  public dafny.DafnySequence<? extends Section> dtor_sections() {
    return this._sections;
  }
  public dafny.DafnySequence<? extends Overlay> dtor_overlay() {
    return this._overlay;
  }
}
