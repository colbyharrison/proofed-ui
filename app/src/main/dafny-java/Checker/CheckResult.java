// Class CheckResult
// Dafny class CheckResult compiled into Java
package Checker;

@SuppressWarnings({"unchecked", "deprecation"})
public class CheckResult {
  public boolean _ok;
  public dafny.DafnySequence<? extends dafny.CodePoint> _reason;
  public CheckResult (boolean ok, dafny.DafnySequence<? extends dafny.CodePoint> reason) {
    this._ok = ok;
    this._reason = reason;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    CheckResult o = (CheckResult)other;
    return true && this._ok == o._ok && java.util.Objects.equals(this._reason, o._reason);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + Boolean.hashCode(this._ok);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._reason);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Checker.CheckResult.CheckResult");
    s.append("(");
    s.append(this._ok);
    s.append(", ");
    s.append(dafny.Helpers.ToStringLiteral(this._reason));
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<CheckResult> _TYPE = dafny.TypeDescriptor.<CheckResult>referenceWithInitializer(CheckResult.class, () -> CheckResult.Default());
  public static dafny.TypeDescriptor<CheckResult> _typeDescriptor() {
    return (dafny.TypeDescriptor<CheckResult>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final CheckResult theDefault = CheckResult.create(false, dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR));
  public static CheckResult Default() {
    return theDefault;
  }
  public static CheckResult create(boolean ok, dafny.DafnySequence<? extends dafny.CodePoint> reason) {
    return new CheckResult(ok, reason);
  }
  public static CheckResult create_CheckResult(boolean ok, dafny.DafnySequence<? extends dafny.CodePoint> reason) {
    return create(ok, reason);
  }
  public boolean is_CheckResult() { return true; }
  public boolean dtor_ok() {
    return this._ok;
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_reason() {
    return this._reason;
  }
}
