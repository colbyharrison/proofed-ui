// Class Sheet
// Dafny class Sheet compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public abstract class Sheet {
  public Sheet() {
  }
  private static final dafny.TypeDescriptor<Sheet> _TYPE = dafny.TypeDescriptor.<Sheet>referenceWithInitializer(Sheet.class, () -> Sheet.Default());
  public static dafny.TypeDescriptor<Sheet> _typeDescriptor() {
    return (dafny.TypeDescriptor<Sheet>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final Sheet theDefault = Sheet.create_NoSheet();
  public static Sheet Default() {
    return theDefault;
  }
  public static Sheet create_NoSheet() {
    return new Sheet_NoSheet();
  }
  public static Sheet create_ApplySheet() {
    return new Sheet_ApplySheet();
  }
  public static Sheet create_BoundsSheet() {
    return new Sheet_BoundsSheet();
  }
  public boolean is_NoSheet() { return this instanceof Sheet_NoSheet; }
  public boolean is_ApplySheet() { return this instanceof Sheet_ApplySheet; }
  public boolean is_BoundsSheet() { return this instanceof Sheet_BoundsSheet; }
  public static java.util.ArrayList<Sheet> AllSingletonConstructors() {
    java.util.ArrayList<Sheet> singleton_iterator = new java.util.ArrayList<>();
    singleton_iterator.add(new Sheet_NoSheet());
    singleton_iterator.add(new Sheet_ApplySheet());
    singleton_iterator.add(new Sheet_BoundsSheet());
    return singleton_iterator;
  }
}
