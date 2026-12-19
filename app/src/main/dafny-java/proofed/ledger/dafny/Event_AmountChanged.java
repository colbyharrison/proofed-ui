// Class Event_AmountChanged
// Dafny class Event_AmountChanged compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public class Event_AmountChanged extends Event {
  public dafny.DafnySequence<? extends dafny.CodePoint> _text;
  public Event_AmountChanged (dafny.DafnySequence<? extends dafny.CodePoint> text) {
    super();
    this._text = text;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Event_AmountChanged o = (Event_AmountChanged)other;
    return true && java.util.Objects.equals(this._text, o._text);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._text);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("BankApp.Event.AmountChanged");
    s.append("(");
    s.append(dafny.Helpers.ToStringLiteral(this._text));
    s.append(")");
    return s.toString();
  }
}
