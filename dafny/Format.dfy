// Verified decimal formatting. The UI never turns numbers into text.

module Format {

  function DigitChar(d: int): char
    requires 0 <= d < 10
  {
    (('0' as int) + d) as char
  }

  function NatToString(n: int): string
    requires n >= 0
    decreases n
  {
    if n < 10 then [DigitChar(n)]
    else NatToString(n / 10) + [DigitChar(n % 10)]
  }

  lemma NatToStringNonEmpty(n: int)
    requires n >= 0
    ensures |NatToString(n)| > 0
    decreases n
  {
    if n >= 10 {
      NatToStringNonEmpty(n / 10);
    }
  }
}
