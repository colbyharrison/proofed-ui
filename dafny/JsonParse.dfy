// Parse JSON text into JsonVal.
// The mock server and the network are unproved; this parser is the
// verified boundary that turns received text into a value the checker
// can inspect.

include "Json.dfy"

module JsonParse {
  import opened Json

  predicate IsDigit(c: char)
  {
    '0' <= c <= '9'
  }

  predicate IsHex(c: char)
  {
    IsDigit(c) || ('a' <= c <= 'f') || ('A' <= c <= 'F')
  }

  function HexValue(c: char): int
    requires IsHex(c)
  {
    if IsDigit(c) then DigitValue(c)
    else if 'a' <= c <= 'f' then 10 + (c as int - 'a' as int)
    else 10 + (c as int - 'A' as int)
  }

  function HexChar(a: char, b: char, c: char, d: char): char
    requires IsHex(a) && IsHex(b) && IsHex(c) && IsHex(d)
  {
    var n := ((HexValue(a) * 16 + HexValue(b)) * 16 + HexValue(c)) * 16 + HexValue(d);
    if 0 <= n < 55296 || 57343 < n < 65536 then n as char else '?'
  }

  function DigitValue(c: char): int
    requires IsDigit(c)
  {
    c as int - '0' as int
  }

  predicate IsWs(c: char)
  {
    c == ' ' || c == '\n' || c == '\r' || c == '\t'
  }

  function SkipWs(s: string, i: int): int
    requires 0 <= i <= |s|
    ensures 0 <= SkipWs(s, i) <= |s|
    ensures SkipWs(s, i) >= i
    decreases |s| - i
  {
    if i < |s| && IsWs(s[i]) then SkipWs(s, i + 1) else i
  }

  function ParseNatDigits(s: string, i: int, acc: int): (int, int)
    requires 0 <= i <= |s|
    requires acc >= 0
    ensures 0 <= ParseNatDigits(s, i, acc).1 <= |s|
    ensures ParseNatDigits(s, i, acc).1 >= i
    ensures ParseNatDigits(s, i, acc).0 >= 0
    decreases |s| - i
  {
    if i < |s| && IsDigit(s[i]) then
      ParseNatDigits(s, i + 1, acc * 10 + DigitValue(s[i]))
    else
      (acc, i)
  }

  function ParseStringChars(s: string, i: int, acc: string): (bool, string, int)
    requires 0 <= i <= |s|
    ensures ParseStringChars(s, i, acc).0 ==>
      0 <= ParseStringChars(s, i, acc).2 <= |s| &&
      ParseStringChars(s, i, acc).2 > i
    decreases |s| - i
  {
    if i >= |s| then
      (false, acc, i)
    else if s[i] == '"' then
      (true, acc, i + 1)
    else if s[i] == '\\' then
      if i + 1 >= |s| then
        (false, acc, i)
      else
        var c := s[i + 1];
        var decoded :=
          if c == '"' then '"'
          else if c == '\\' then '\\'
          else if c == '/' then '/'
          else if c == 'n' then '\n'
          else if c == 'r' then '\r'
          else if c == 't' then '\t'
          else c;
        if c == '"' || c == '\\' || c == '/' || c == 'n' || c == 'r' || c == 't' then
          ParseStringChars(s, i + 2, acc + [decoded])
        else if c == 'u' && i + 5 < |s| && IsHex(s[i + 2]) && IsHex(s[i + 3]) && IsHex(s[i + 4]) && IsHex(s[i + 5]) then
          ParseStringChars(s, i + 6, acc + [HexChar(s[i + 2], s[i + 3], s[i + 4], s[i + 5])])
        else
          (false, acc, i)
    else
      ParseStringChars(s, i + 1, acc + [s[i]])
  }

  function ParseString(s: string, i: int): (bool, string, int)
    requires 0 <= i <= |s|
    ensures ParseString(s, i).0 ==>
      0 <= ParseString(s, i).2 <= |s| && ParseString(s, i).2 > i
  {
    if i < |s| && s[i] == '"' then
      ParseStringChars(s, i + 1, "")
    else
      (false, "", i)
  }

  function StartsWith(s: string, i: int, lit: string): bool
    requires 0 <= i <= |s|
  {
    i + |lit| <= |s| && s[i..i + |lit|] == lit
  }

  function ParseValue(s: string, i0: int, fuel: nat): (bool, JsonVal, int)
    requires 0 <= i0 <= |s|
    ensures ParseValue(s, i0, fuel).0 ==>
      0 <= ParseValue(s, i0, fuel).2 <= |s| &&
      ParseValue(s, i0, fuel).2 > i0
    decreases fuel, |s| - i0, 0
  {
    var i := SkipWs(s, i0);
    if i >= |s| || fuel == 0 then
      (false, JNull, i0)
    else if s[i] == 'n' && StartsWith(s, i, "null") then
      (true, JNull, i + 4)
    else if s[i] == 't' && StartsWith(s, i, "true") then
      (true, JBool(true), i + 4)
    else if s[i] == 'f' && StartsWith(s, i, "false") then
      (true, JBool(false), i + 5)
    else if s[i] == '"' then
      var parsed := ParseString(s, i);
      if parsed.0 then (true, JStr(parsed.1), parsed.2) else (false, JNull, i0)
    else if s[i] == '-' || IsDigit(s[i]) then
      var sign := if s[i] == '-' then -1 else 1;
      var start := if s[i] == '-' then i + 1 else i;
      if start >= |s| || !IsDigit(s[start]) then
        (false, JNull, i0)
      else
        var digits := ParseNatDigits(s, start, 0);
        if digits.1 == start then (false, JNull, i0)
        else (true, JInt(sign * digits.0), digits.1)
    else if s[i] == '[' then
      var parsed := ParseArray(s, i + 1, fuel - 1, []);
      if parsed.0 && parsed.2 > i0 then parsed else (false, JNull, i0)
    else if s[i] == '{' then
      var parsed := ParseObject(s, i + 1, fuel - 1, []);
      if parsed.0 && parsed.2 > i0 then parsed else (false, JNull, i0)
    else
      (false, JNull, i0)
  }

  function ParseArray(s: string, i0: int, fuel: nat, acc: seq<JsonVal>): (bool, JsonVal, int)
    requires 0 <= i0 <= |s|
    ensures ParseArray(s, i0, fuel, acc).0 ==>
      0 <= ParseArray(s, i0, fuel, acc).2 <= |s| &&
      ParseArray(s, i0, fuel, acc).2 > i0
    decreases fuel, |s| - i0, 1
  {
    var i := SkipWs(s, i0);
    if i >= |s| then
      (false, JNull, i0)
    else if s[i] == ']' then
      (true, JArr(acc), i + 1)
    else
      var parsed := ParseValue(s, i, fuel);
      if !parsed.0 || parsed.2 <= i then
        (false, JNull, i0)
      else
        var j := SkipWs(s, parsed.2);
        if j < |s| && s[j] == ',' then
          if j + 1 <= |s| then ParseArray(s, j + 1, fuel, acc + [parsed.1])
          else (false, JNull, i0)
        else if j < |s| && s[j] == ']' then
          (true, JArr(acc + [parsed.1]), j + 1)
        else
          (false, JNull, i0)
  }

  function ParseObject(s: string, i0: int, fuel: nat, acc: seq<(string, JsonVal)>): (bool, JsonVal, int)
    requires 0 <= i0 <= |s|
    ensures ParseObject(s, i0, fuel, acc).0 ==>
      0 <= ParseObject(s, i0, fuel, acc).2 <= |s| &&
      ParseObject(s, i0, fuel, acc).2 > i0
    decreases fuel, |s| - i0, 1
  {
    var i := SkipWs(s, i0);
    if i >= |s| then
      (false, JNull, i0)
    else if s[i] == '}' then
      (true, JObj(acc), i + 1)
    else
      var key := ParseString(s, i);
      if !key.0 then
        (false, JNull, i0)
      else
        var colon := SkipWs(s, key.2);
        if colon >= |s| || s[colon] != ':' then
          (false, JNull, i0)
        else
          var parsed := ParseValue(s, colon + 1, fuel);
          if !parsed.0 || parsed.2 <= colon + 1 then
            (false, JNull, i0)
          else
            var j := SkipWs(s, parsed.2);
            if j < |s| && s[j] == ',' && j + 1 <= |s| then
              ParseObject(s, j + 1, fuel, acc + [(key.1, parsed.1)])
            else if j < |s| && s[j] == '}' then
              (true, JObj(acc + [(key.1, parsed.1)]), j + 1)
            else
              (false, JNull, i0)
  }

  function ParseJson(s: string): (bool, JsonVal)
  {
    var parsed := ParseValue(s, 0, 64);
    if !parsed.0 then
      (false, JNull)
    else
      var j := SkipWs(s, parsed.2);
      if j == |s| then (true, parsed.1) else (false, JNull)
  }

  function Field(fields: seq<(string, JsonVal)>, key: string): JsonVal
    decreases |fields|
  {
    if |fields| == 0 then JNull
    else if fields[0].0 == key then fields[0].1
    else Field(fields[1..], key)
  }

  function HasField(fields: seq<(string, JsonVal)>, key: string): bool
    decreases |fields|
  {
    |fields| > 0 && (fields[0].0 == key || HasField(fields[1..], key))
  }
}
