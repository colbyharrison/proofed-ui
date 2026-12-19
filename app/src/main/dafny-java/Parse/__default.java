// Class __default
// Dafny class __default compiled into Java
package Parse;

@SuppressWarnings({"unchecked", "deprecation"})
public class __default {
  public __default() {
  }
  public static boolean IsDigit(int c) {
    return (('0') <= (c)) && ((c) <= ('9'));
  }
  public static boolean AllDigits(dafny.DafnySequence<? extends dafny.CodePoint> s) {
    return ((java.util.function.Function<dafny.DafnySequence<? extends dafny.CodePoint>, Boolean>)(_0_s) -> {return dafny.Helpers.Quantifier(dafny.Helpers.IntegerRange(java.math.BigInteger.ZERO, java.math.BigInteger.valueOf((_0_s).length())), true, ((_forall_var_0_boxed0) -> {
      java.math.BigInteger _forall_var_0 = ((java.math.BigInteger)(java.lang.Object)(_forall_var_0_boxed0));
      java.math.BigInteger _1_i = (java.math.BigInteger)_forall_var_0;
      return !(((_1_i).signum() != -1) && ((_1_i).compareTo(java.math.BigInteger.valueOf((_0_s).length())) < 0)) || (__default.IsDigit(((dafny.CodePoint)((_0_s).select(dafny.Helpers.toInt((_1_i))))).value()));
    }));}).apply(s);
  }
  public static java.math.BigInteger DigitValue(int c) {
    return (java.math.BigInteger.valueOf(c)).subtract(java.math.BigInteger.valueOf('0'));
  }
  public static java.math.BigInteger ParseNat(dafny.DafnySequence<? extends dafny.CodePoint> s) {
    if ((java.math.BigInteger.valueOf((s).length())).signum() == 0) {
      return java.math.BigInteger.ZERO;
    } else {
      return ((__default.ParseNat((s).take((java.math.BigInteger.valueOf((s).length())).subtract(java.math.BigInteger.ONE)))).multiply(java.math.BigInteger.valueOf(10L))).add(__default.DigitValue(((dafny.CodePoint)((s).select(dafny.Helpers.toInt(((java.math.BigInteger.valueOf((s).length())).subtract(java.math.BigInteger.ONE)))))).value()));
    }
  }
  public static dafny.Tuple2 ParsePositive(dafny.DafnySequence<? extends dafny.CodePoint> s)
  {
    boolean ok = false;
    java.math.BigInteger n = java.math.BigInteger.ZERO;
    if ((java.math.BigInteger.valueOf((s).length())).signum() == 0) {
      boolean _rhs0 = false;
      java.math.BigInteger _rhs1 = java.math.BigInteger.ZERO;
      ok = _rhs0;
      n = _rhs1;
      return new dafny.Tuple2<>(ok, n);
    }
    n = java.math.BigInteger.ZERO;
    java.math.BigInteger _0_i = java.math.BigInteger.ZERO;
    _0_i = java.math.BigInteger.ZERO;
    while ((_0_i).compareTo(java.math.BigInteger.valueOf((s).length())) < 0) {
      if (!(__default.IsDigit(((dafny.CodePoint)((s).select(dafny.Helpers.toInt((_0_i))))).value()))) {
        boolean _rhs2 = false;
        java.math.BigInteger _rhs3 = java.math.BigInteger.ZERO;
        ok = _rhs2;
        n = _rhs3;
        return new dafny.Tuple2<>(ok, n);
      }
      n = ((n).multiply(java.math.BigInteger.valueOf(10L))).add(__default.DigitValue(((dafny.CodePoint)((s).select(dafny.Helpers.toInt((_0_i))))).value()));
      _0_i = (_0_i).add(java.math.BigInteger.ONE);
    }
    if ((n).signum() != 1) {
      boolean _rhs4 = false;
      java.math.BigInteger _rhs5 = java.math.BigInteger.ZERO;
      ok = _rhs4;
      n = _rhs5;
      return new dafny.Tuple2<>(ok, n);
    }
    boolean _rhs6 = true;
    java.math.BigInteger _rhs7 = n;
    ok = _rhs6;
    n = _rhs7;
    return new dafny.Tuple2<>(ok, n);
  }
  public static boolean NonEmpty(dafny.DafnySequence<? extends dafny.CodePoint> s)
  {
    boolean ok = false;
    if(true) {
      ok = (java.math.BigInteger.valueOf((s).length())).signum() == 1;
    }
    return ok;
  }
  @Override
  public java.lang.String toString() {
    return "Parse._default";
  }
}
