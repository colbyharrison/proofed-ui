// Class Event
// Dafny class Event compiled into Java
package Checker;

@SuppressWarnings({"unchecked", "deprecation"})
public abstract class Event {
  public Event() {
  }
  private static final dafny.TypeDescriptor<Event> _TYPE = dafny.TypeDescriptor.<Event>referenceWithInitializer(Event.class, () -> Event.Default());
  public static dafny.TypeDescriptor<Event> _typeDescriptor() {
    return (dafny.TypeDescriptor<Event>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final Event theDefault = Event.create_Tap(java.math.BigInteger.ZERO);
  public static Event Default() {
    return theDefault;
  }
  public static Event create_Tap(java.math.BigInteger tapId) {
    return new Event_Tap(tapId);
  }
  public static Event create_Edit(java.math.BigInteger fieldId, dafny.DafnySequence<? extends dafny.CodePoint> text) {
    return new Event_Edit(fieldId, text);
  }
  public static Event create_Slide(java.math.BigInteger sliderId, java.math.BigInteger value) {
    return new Event_Slide(sliderId, value);
  }
  public boolean is_Tap() { return this instanceof Event_Tap; }
  public boolean is_Edit() { return this instanceof Event_Edit; }
  public boolean is_Slide() { return this instanceof Event_Slide; }
  public java.math.BigInteger dtor_tapId() {
    Event d = this;
    return ((Event_Tap)d)._tapId;
  }
  public java.math.BigInteger dtor_fieldId() {
    Event d = this;
    return ((Event_Edit)d)._fieldId;
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_text() {
    Event d = this;
    return ((Event_Edit)d)._text;
  }
  public java.math.BigInteger dtor_sliderId() {
    Event d = this;
    return ((Event_Slide)d)._sliderId;
  }
  public java.math.BigInteger dtor_value() {
    Event d = this;
    return ((Event_Slide)d)._value;
  }
}
