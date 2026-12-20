// Class NavItem
// Dafny class NavItem compiled into Java
package Screen;

@SuppressWarnings({"unchecked", "deprecation"})
public class NavItem {
  public dafny.DafnySequence<? extends dafny.CodePoint> _caption;
  public boolean _selected;
  public boolean _enabled;
  public java.math.BigInteger _tapId;
  public NavItem (dafny.DafnySequence<? extends dafny.CodePoint> caption, boolean selected, boolean enabled, java.math.BigInteger tapId) {
    this._caption = caption;
    this._selected = selected;
    this._enabled = enabled;
    this._tapId = tapId;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    NavItem o = (NavItem)other;
    return true && java.util.Objects.equals(this._caption, o._caption) && this._selected == o._selected && this._enabled == o._enabled && java.util.Objects.equals(this._tapId, o._tapId);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._caption);
    hash = ((hash << 5) + hash) + Boolean.hashCode(this._selected);
    hash = ((hash << 5) + hash) + Boolean.hashCode(this._enabled);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._tapId);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Screen.NavItem.NavItem");
    s.append("(");
    s.append(dafny.Helpers.ToStringLiteral(this._caption));
    s.append(", ");
    s.append(this._selected);
    s.append(", ");
    s.append(this._enabled);
    s.append(", ");
    s.append(dafny.Helpers.toString(this._tapId));
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<NavItem> _TYPE = dafny.TypeDescriptor.<NavItem>referenceWithInitializer(NavItem.class, () -> NavItem.Default());
  public static dafny.TypeDescriptor<NavItem> _typeDescriptor() {
    return (dafny.TypeDescriptor<NavItem>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final NavItem theDefault = NavItem.create(dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), false, false, java.math.BigInteger.ZERO);
  public static NavItem Default() {
    return theDefault;
  }
  public static NavItem create(dafny.DafnySequence<? extends dafny.CodePoint> caption, boolean selected, boolean enabled, java.math.BigInteger tapId) {
    return new NavItem(caption, selected, enabled, tapId);
  }
  public static NavItem create_NavItem(dafny.DafnySequence<? extends dafny.CodePoint> caption, boolean selected, boolean enabled, java.math.BigInteger tapId) {
    return create(caption, selected, enabled, tapId);
  }
  public boolean is_NavItem() { return true; }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_caption() {
    return this._caption;
  }
  public boolean dtor_selected() {
    return this._selected;
  }
  public boolean dtor_enabled() {
    return this._enabled;
  }
  public java.math.BigInteger dtor_tapId() {
    return this._tapId;
  }
}
