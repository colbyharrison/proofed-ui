// Class __default
// Dafny class __default compiled into Java
package Format;

@SuppressWarnings({"unchecked", "deprecation"})
public class __default {
  public __default() {
  }
  public static int DigitChar(java.math.BigInteger d) {
    return (int)dafny.Helpers.toInt(((java.math.BigInteger.valueOf('0')).add(d)));
  }
  public static dafny.DafnySequence<? extends dafny.CodePoint> NatToString(java.math.BigInteger n) {
    dafny.DafnySequence<? extends dafny.CodePoint> _0___accumulator = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
    TAIL_CALL_START: while (true) {
      if ((n).compareTo(java.math.BigInteger.valueOf(10L)) < 0) {
        return dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint> of(dafny.TypeDescriptor.UNICODE_CHAR, dafny.CodePoint.valueOf(__default.DigitChar(n))), _0___accumulator);
      } else {
        _0___accumulator = dafny.DafnySequence.<dafny.CodePoint>concatenate(dafny.DafnySequence.<dafny.CodePoint> of(dafny.TypeDescriptor.UNICODE_CHAR, dafny.CodePoint.valueOf(__default.DigitChar(dafny.DafnyEuclidean.EuclideanModulus(n, java.math.BigInteger.valueOf(10L))))), _0___accumulator);
        java.math.BigInteger _in0 = dafny.DafnyEuclidean.EuclideanDivision(n, java.math.BigInteger.valueOf(10L));
        n = _in0;
        continue TAIL_CALL_START;
      }
    }
  }
  @Override
  public java.lang.String toString() {
    return "Format._default";
  }
}
