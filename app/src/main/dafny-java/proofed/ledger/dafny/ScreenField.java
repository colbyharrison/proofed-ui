// Class ScreenField
// Dafny class ScreenField compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public class ScreenField {
  public java.math.BigInteger _fieldId;
  public dafny.DafnySequence<? extends dafny.CodePoint> _caption;
  public dafny.DafnySequence<? extends dafny.CodePoint> _value;
  public ScreenField (java.math.BigInteger fieldId, dafny.DafnySequence<? extends dafny.CodePoint> caption, dafny.DafnySequence<? extends dafny.CodePoint> value) {
    this._fieldId = fieldId;
    this._caption = caption;
    this._value = value;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    ScreenField o = (ScreenField)other;
    return true && java.util.Objects.equals(this._fieldId, o._fieldId) && java.util.Objects.equals(this._caption, o._caption) && java.util.Objects.equals(this._value, o._value);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._fieldId);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._caption);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._value);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("BankApp.ScreenField.ScreenField");
    s.append("(");
    s.append(dafny.Helpers.toString(this._fieldId));
    s.append(", ");
    s.append(dafny.Helpers.ToStringLiteral(this._caption));
    s.append(", ");
    s.append(dafny.Helpers.ToStringLiteral(this._value));
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<ScreenField> _TYPE = dafny.TypeDescriptor.<ScreenField>referenceWithInitializer(ScreenField.class, () -> ScreenField.Default());
  public static dafny.TypeDescriptor<ScreenField> _typeDescriptor() {
    return (dafny.TypeDescriptor<ScreenField>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final ScreenField theDefault = ScreenField.create(java.math.BigInteger.ZERO, dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR));
  public static ScreenField Default() {
    return theDefault;
  }
  public static ScreenField create(java.math.BigInteger fieldId, dafny.DafnySequence<? extends dafny.CodePoint> caption, dafny.DafnySequence<? extends dafny.CodePoint> value) {
    return new ScreenField(fieldId, caption, value);
  }
  public static ScreenField create_ScreenField(java.math.BigInteger fieldId, dafny.DafnySequence<? extends dafny.CodePoint> caption, dafny.DafnySequence<? extends dafny.CodePoint> value) {
    return create(fieldId, caption, value);
  }
  public boolean is_ScreenField() { return true; }
  public java.math.BigInteger dtor_fieldId() {
    return this._fieldId;
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_caption() {
    return this._caption;
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_value() {
    return this._value;
  }
}
