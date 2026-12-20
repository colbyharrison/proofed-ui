// JSON values and a verified serializer.
// The screen producer emits json-render specs through this module.

include "Format.dfy"

module Json {
  import opened Format

  datatype JsonVal =
    | JNull
    | JBool(b: bool)
    | JInt(n: int)
    | JStr(s: string)
    | JArr(items: seq<JsonVal>)
    | JObj(fields: seq<(string, JsonVal)>)

  function EscapeChar(c: char): string
  {
    if c == '"' then "\\\""
    else if c == '\\' then "\\\\"
    else if c == '\n' then "\\n"
    else if c == '\r' then "\\r"
    else if c == '\t' then "\\t"
    else [c]
  }

  function Escape(s: string): string
    decreases |s|
  {
    if |s| == 0 then ""
    else EscapeChar(s[0]) + Escape(s[1..])
  }

  function Quote(s: string): string
  {
    "\"" + Escape(s) + "\""
  }

  function IntToJson(n: int): string
  {
    if n < 0 then "-" + NatToString(-n) else NatToString(n)
  }

  function Serialize(v: JsonVal): string
    decreases v, 0
  {
    match v
    case JNull => "null"
    case JBool(b) => if b then "true" else "false"
    case JInt(n) => IntToJson(n)
    case JStr(s) => Quote(s)
    case JArr(items) => "[" + SerializeSeq(items) + "]"
    case JObj(fields) => "{" + SerializeFields(fields) + "}"
  }

  function SerializeSeq(items: seq<JsonVal>): string
    decreases items, 2
  {
    if |items| == 0 then ""
    else if |items| == 1 then Serialize(items[0])
    else Serialize(items[0]) + "," + SerializeSeq(items[1..])
  }

  function SerializeField(field: (string, JsonVal)): string
    decreases field, 1
  {
    Quote(field.0) + ":" + Serialize(field.1)
  }

  function SerializeFields(fields: seq<(string, JsonVal)>): string
    decreases fields, 2
  {
    if |fields| == 0 then ""
    else if |fields| == 1 then SerializeField(fields[0])
    else SerializeField(fields[0]) + "," + SerializeFields(fields[1..])
  }

  function StringsJson(values: seq<string>): JsonVal
    decreases |values|
  {
    if |values| == 0 then JArr([])
    else
      var rest := StringsJson(values[1..]);
      JArr([JStr(values[0])] + rest.items)
  }

  lemma SerializeObjectBraces(fields: seq<(string, JsonVal)>)
    ensures |Serialize(JObj(fields))| >= 2
    ensures Serialize(JObj(fields))[0] == '{'
    ensures Serialize(JObj(fields))[|Serialize(JObj(fields))| - 1] == '}'
  {
  }

  lemma QuoteNonEmpty(s: string)
    ensures |Quote(s)| >= 2
  {
  }
}
