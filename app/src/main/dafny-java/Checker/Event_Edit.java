// Class Event_Edit
// Dafny class Event_Edit compiled into Java
package Checker;

@SuppressWarnings({"unchecked", "deprecation"})
public class Event_Edit extends Event {
  public java.math.BigInteger _fieldId;
  public dafny.DafnySequence<? extends dafny.CodePoint> _text;
  public Event_Edit (java.math.BigInteger fieldId, dafny.DafnySequence<? extends dafny.CodePoint> text) {
    super();
    this._fieldId = fieldId;
    this._text = text;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Event_Edit o = (Event_Edit)other;
    return true && java.util.Objects.equals(this._fieldId, o._fieldId) && java.util.Objects.equals(this._text, o._text);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 1;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._fieldId);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._text);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Checker.Event.Edit");
    s.append("(");
    s.append(dafny.Helpers.toString(this._fieldId));
    s.append(", ");
    s.append(dafny.Helpers.ToStringLiteral(this._text));
    s.append(")");
    return s.toString();
  }
}
