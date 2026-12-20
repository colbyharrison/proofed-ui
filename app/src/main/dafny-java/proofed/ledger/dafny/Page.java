// Class Page
// Dafny class Page compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public abstract class Page {
  public Page() {
  }
  private static final dafny.TypeDescriptor<Page> _TYPE = dafny.TypeDescriptor.<Page>referenceWithInitializer(Page.class, () -> Page.Default());
  public static dafny.TypeDescriptor<Page> _typeDescriptor() {
    return (dafny.TypeDescriptor<Page>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final Page theDefault = Page.create_Home();
  public static Page Default() {
    return theDefault;
  }
  public static Page create_Home() {
    return new Page_Home();
  }
  public static Page create_NewAccount() {
    return new Page_NewAccount();
  }
  public static Page create_Detail() {
    return new Page_Detail();
  }
  public static Page create_Journal() {
    return new Page_Journal();
  }
  public static Page create_Deals() {
    return new Page_Deals();
  }
  public static Page create_DealDetail() {
    return new Page_DealDetail();
  }
  public static Page create_Bounds() {
    return new Page_Bounds();
  }
  public static Page create_Help() {
    return new Page_Help();
  }
  public boolean is_Home() { return this instanceof Page_Home; }
  public boolean is_NewAccount() { return this instanceof Page_NewAccount; }
  public boolean is_Detail() { return this instanceof Page_Detail; }
  public boolean is_Journal() { return this instanceof Page_Journal; }
  public boolean is_Deals() { return this instanceof Page_Deals; }
  public boolean is_DealDetail() { return this instanceof Page_DealDetail; }
  public boolean is_Bounds() { return this instanceof Page_Bounds; }
  public boolean is_Help() { return this instanceof Page_Help; }
  public static java.util.ArrayList<Page> AllSingletonConstructors() {
    java.util.ArrayList<Page> singleton_iterator = new java.util.ArrayList<>();
    singleton_iterator.add(new Page_Home());
    singleton_iterator.add(new Page_NewAccount());
    singleton_iterator.add(new Page_Detail());
    singleton_iterator.add(new Page_Journal());
    singleton_iterator.add(new Page_Deals());
    singleton_iterator.add(new Page_DealDetail());
    singleton_iterator.add(new Page_Bounds());
    singleton_iterator.add(new Page_Help());
    return singleton_iterator;
  }
}
