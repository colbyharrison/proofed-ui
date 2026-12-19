// Class Event_LimitChanged
// Dafny class Event_LimitChanged compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public class Event_LimitChanged extends Event {
  public dafny.DafnySequence<? extends dafny.CodePoint> _text;
  public Event_LimitChanged (dafny.DafnySequence<? extends dafny.CodePoint> text) {
    super();
    this._text = text;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Event_LimitChanged o = (Event_LimitChanged)other;
    return true && java.util.Objects.equals(this._text, o._text);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 2;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._text);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("BankApp.Event.LimitChanged");
    s.append("(");
    s.append(dafny.Helpers.ToStringLiteral(this._text));
    s.append(")");
    return s.toString();
  }
}
