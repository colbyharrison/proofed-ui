// Class Status
// Dafny class Status compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public abstract class Status {
  public Status() {
  }
  private static final dafny.TypeDescriptor<Status> _TYPE = dafny.TypeDescriptor.<Status>referenceWithInitializer(Status.class, () -> Status.Default());
  public static dafny.TypeDescriptor<Status> _typeDescriptor() {
    return (dafny.TypeDescriptor<Status>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final Status theDefault = Status.create_Open();
  public static Status Default() {
    return theDefault;
  }
  public static Status create_Open() {
    return new Status_Open();
  }
  public static Status create_Closed() {
    return new Status_Closed();
  }
  public boolean is_Open() { return this instanceof Status_Open; }
  public boolean is_Closed() { return this instanceof Status_Closed; }
  public static java.util.ArrayList<Status> AllSingletonConstructors() {
    java.util.ArrayList<Status> singleton_iterator = new java.util.ArrayList<>();
    singleton_iterator.add(new Status_Open());
    singleton_iterator.add(new Status_Closed());
    return singleton_iterator;
  }
}
