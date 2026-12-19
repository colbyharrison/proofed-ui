// Class Screen
// Dafny class Screen compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public abstract class Screen {
  public Screen() {
  }
  private static final dafny.TypeDescriptor<Screen> _TYPE = dafny.TypeDescriptor.<Screen>referenceWithInitializer(Screen.class, () -> Screen.Default());
  public static dafny.TypeDescriptor<Screen> _typeDescriptor() {
    return (dafny.TypeDescriptor<Screen>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final Screen theDefault = Screen.create_Home();
  public static Screen Default() {
    return theDefault;
  }
  public static Screen create_Home() {
    return new Screen_Home();
  }
  public static Screen create_NewAccount() {
    return new Screen_NewAccount();
  }
  public static Screen create_Detail() {
    return new Screen_Detail();
  }
  public static Screen create_Journal() {
    return new Screen_Journal();
  }
  public boolean is_Home() { return this instanceof Screen_Home; }
  public boolean is_NewAccount() { return this instanceof Screen_NewAccount; }
  public boolean is_Detail() { return this instanceof Screen_Detail; }
  public boolean is_Journal() { return this instanceof Screen_Journal; }
  public static java.util.ArrayList<Screen> AllSingletonConstructors() {
    java.util.ArrayList<Screen> singleton_iterator = new java.util.ArrayList<>();
    singleton_iterator.add(new Screen_Home());
    singleton_iterator.add(new Screen_NewAccount());
    singleton_iterator.add(new Screen_Detail());
    singleton_iterator.add(new Screen_Journal());
    return singleton_iterator;
  }
}
