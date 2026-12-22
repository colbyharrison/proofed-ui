// Verified parsing and text checks for the bank app.
// Amounts and ids are accepted only when every character is a decimal digit
// and the resulting value is positive.

module Parse {

  predicate IsDigit(c: char)
  {
    '0' <= c <= '9'
  }

  predicate AllDigits(s: string)
  {
    forall i :: 0 <= i < |s| ==> IsDigit(s[i])
  }

  function DigitValue(c: char): int
    requires IsDigit(c)
  {
    c as int - '0' as int
  }

  function ParseNat(s: string): int
    requires AllDigits(s)
    decreases |s|
  {
    if |s| == 0 then 0
    else ParseNat(s[..|s|-1]) * 10 + DigitValue(s[|s|-1])
  }

  lemma ParseNatNonNeg(s: string)
    requires AllDigits(s)
    ensures ParseNat(s) >= 0
    decreases |s|
  {
    if |s| != 0 {
      ParseNatNonNeg(s[..|s|-1]);
    }
  }

  method ParsePositive(s: string) returns (ok: bool, n: int)
    ensures ok ==> n > 0
    ensures ok ==> AllDigits(s) && |s| > 0 && n == ParseNat(s)
    ensures !ok ==> n == 0
    ensures |s| > 0 && AllDigits(s) && ParseNat(s) > 0 ==> ok
  {
    if |s| == 0 {
      return false, 0;
    }
    n := 0;
    var i := 0;
    while i < |s|
      invariant 0 <= i <= |s|
      invariant n >= 0
      invariant AllDigits(s[..i])
      invariant n == ParseNat(s[..i])
    {
      if !IsDigit(s[i]) {
        return false, 0;
      }
      n := n * 10 + DigitValue(s[i]);
      i := i + 1;
      assert s[..i][..i-1] == s[..i-1];
    }
    assert s[..|s|] == s;
    if n <= 0 {
      return false, 0;
    }
    return true, n;
  }

  method NonEmpty(s: string) returns (ok: bool)
    ensures ok <==> |s| > 0
  {
    ok := |s| > 0;
  }
}
