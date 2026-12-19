// Class Event
// Dafny class Event compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public abstract class Event {
  public Event() {
  }
  private static final dafny.TypeDescriptor<Event> _TYPE = dafny.TypeDescriptor.<Event>referenceWithInitializer(Event.class, () -> Event.Default());
  public static dafny.TypeDescriptor<Event> _typeDescriptor() {
    return (dafny.TypeDescriptor<Event>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final Event theDefault = Event.create_AmountChanged(dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR));
  public static Event Default() {
    return theDefault;
  }
  public static Event create_AmountChanged(dafny.DafnySequence<? extends dafny.CodePoint> text) {
    return new Event_AmountChanged(text);
  }
  public static Event create_NameChanged(dafny.DafnySequence<? extends dafny.CodePoint> text) {
    return new Event_NameChanged(text);
  }
  public static Event create_LimitChanged(dafny.DafnySequence<? extends dafny.CodePoint> text) {
    return new Event_LimitChanged(text);
  }
  public static Event create_TargetChanged(dafny.DafnySequence<? extends dafny.CodePoint> text) {
    return new Event_TargetChanged(text);
  }
  public static Event create_HoldChanged(dafny.DafnySequence<? extends dafny.CodePoint> text) {
    return new Event_HoldChanged(text);
  }
  public static Event create_ShowHome() {
    return new Event_ShowHome();
  }
  public static Event create_ShowNewAccount() {
    return new Event_ShowNewAccount();
  }
  public static Event create_ShowJournal() {
    return new Event_ShowJournal();
  }
  public static Event create_SelectAccount(java.math.BigInteger id) {
    return new Event_SelectAccount(id);
  }
  public static Event create_SubmitOpenAccount() {
    return new Event_SubmitOpenAccount();
  }
  public static Event create_Deposit() {
    return new Event_Deposit();
  }
  public static Event create_Withdraw() {
    return new Event_Withdraw();
  }
  public static Event create_Transfer() {
    return new Event_Transfer();
  }
  public static Event create_PlaceHold() {
    return new Event_PlaceHold();
  }
  public static Event create_CaptureHold() {
    return new Event_CaptureHold();
  }
  public static Event create_ReleaseHold() {
    return new Event_ReleaseHold();
  }
  public static Event create_CloseAccount() {
    return new Event_CloseAccount();
  }
  public static Event create_Undo() {
    return new Event_Undo();
  }
  public static Event create_NextDay() {
    return new Event_NextDay();
  }
  public boolean is_AmountChanged() { return this instanceof Event_AmountChanged; }
  public boolean is_NameChanged() { return this instanceof Event_NameChanged; }
  public boolean is_LimitChanged() { return this instanceof Event_LimitChanged; }
  public boolean is_TargetChanged() { return this instanceof Event_TargetChanged; }
  public boolean is_HoldChanged() { return this instanceof Event_HoldChanged; }
  public boolean is_ShowHome() { return this instanceof Event_ShowHome; }
  public boolean is_ShowNewAccount() { return this instanceof Event_ShowNewAccount; }
  public boolean is_ShowJournal() { return this instanceof Event_ShowJournal; }
  public boolean is_SelectAccount() { return this instanceof Event_SelectAccount; }
  public boolean is_SubmitOpenAccount() { return this instanceof Event_SubmitOpenAccount; }
  public boolean is_Deposit() { return this instanceof Event_Deposit; }
  public boolean is_Withdraw() { return this instanceof Event_Withdraw; }
  public boolean is_Transfer() { return this instanceof Event_Transfer; }
  public boolean is_PlaceHold() { return this instanceof Event_PlaceHold; }
  public boolean is_CaptureHold() { return this instanceof Event_CaptureHold; }
  public boolean is_ReleaseHold() { return this instanceof Event_ReleaseHold; }
  public boolean is_CloseAccount() { return this instanceof Event_CloseAccount; }
  public boolean is_Undo() { return this instanceof Event_Undo; }
  public boolean is_NextDay() { return this instanceof Event_NextDay; }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_text() {
    Event d = this;
    if (d instanceof Event_AmountChanged) { return ((Event_AmountChanged)d)._text; }
    if (d instanceof Event_NameChanged) { return ((Event_NameChanged)d)._text; }
    if (d instanceof Event_LimitChanged) { return ((Event_LimitChanged)d)._text; }
    if (d instanceof Event_TargetChanged) { return ((Event_TargetChanged)d)._text; }
    return ((Event_HoldChanged)d)._text;
  }
  public java.math.BigInteger dtor_id() {
    Event d = this;
    return ((Event_SelectAccount)d)._id;
  }
}
