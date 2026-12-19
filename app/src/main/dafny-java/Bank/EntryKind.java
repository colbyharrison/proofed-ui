// Class EntryKind
// Dafny class EntryKind compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public abstract class EntryKind {
  public EntryKind() {
  }
  private static final dafny.TypeDescriptor<EntryKind> _TYPE = dafny.TypeDescriptor.<EntryKind>referenceWithInitializer(EntryKind.class, () -> EntryKind.Default());
  public static dafny.TypeDescriptor<EntryKind> _typeDescriptor() {
    return (dafny.TypeDescriptor<EntryKind>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final EntryKind theDefault = EntryKind.create_Opened();
  public static EntryKind Default() {
    return theDefault;
  }
  public static EntryKind create_Opened() {
    return new EntryKind_Opened();
  }
  public static EntryKind create_Closed() {
    return new EntryKind_Closed();
  }
  public static EntryKind create_Deposited() {
    return new EntryKind_Deposited();
  }
  public static EntryKind create_Withdrew() {
    return new EntryKind_Withdrew();
  }
  public static EntryKind create_Transferred() {
    return new EntryKind_Transferred();
  }
  public static EntryKind create_Held() {
    return new EntryKind_Held();
  }
  public static EntryKind create_Captured() {
    return new EntryKind_Captured();
  }
  public static EntryKind create_Released() {
    return new EntryKind_Released();
  }
  public static EntryKind create_DayRolled() {
    return new EntryKind_DayRolled();
  }
  public boolean is_Opened() { return this instanceof EntryKind_Opened; }
  public boolean is_Closed() { return this instanceof EntryKind_Closed; }
  public boolean is_Deposited() { return this instanceof EntryKind_Deposited; }
  public boolean is_Withdrew() { return this instanceof EntryKind_Withdrew; }
  public boolean is_Transferred() { return this instanceof EntryKind_Transferred; }
  public boolean is_Held() { return this instanceof EntryKind_Held; }
  public boolean is_Captured() { return this instanceof EntryKind_Captured; }
  public boolean is_Released() { return this instanceof EntryKind_Released; }
  public boolean is_DayRolled() { return this instanceof EntryKind_DayRolled; }
  public static java.util.ArrayList<EntryKind> AllSingletonConstructors() {
    java.util.ArrayList<EntryKind> singleton_iterator = new java.util.ArrayList<>();
    singleton_iterator.add(new EntryKind_Opened());
    singleton_iterator.add(new EntryKind_Closed());
    singleton_iterator.add(new EntryKind_Deposited());
    singleton_iterator.add(new EntryKind_Withdrew());
    singleton_iterator.add(new EntryKind_Transferred());
    singleton_iterator.add(new EntryKind_Held());
    singleton_iterator.add(new EntryKind_Captured());
    singleton_iterator.add(new EntryKind_Released());
    singleton_iterator.add(new EntryKind_DayRolled());
    return singleton_iterator;
  }
}
