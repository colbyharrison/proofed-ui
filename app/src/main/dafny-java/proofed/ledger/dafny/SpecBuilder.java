// Class SpecBuilder
// Dafny class SpecBuilder compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public class SpecBuilder {
  public SpecBuilder() {
    this.elements = dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Screen.Element>> empty(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Screen.Element>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Screen.Element._typeDescriptor()));
    this.nextId = java.math.BigInteger.ZERO;
  }
  public dafny.DafnySequence<? extends dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Screen.Element>> elements;
  public java.math.BigInteger nextId;
  public void __ctor()
  {
    (this).elements = dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Screen.Element>> empty(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Screen.Element>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Screen.Element._typeDescriptor()));
    (this).nextId = java.math.BigInteger.ONE;
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> Fresh(dafny.DafnySequence<? extends dafny.CodePoint> prefix)
  {
    dafny.DafnySequence<? extends dafny.CodePoint> id = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
    if(true) {
      id = dafny.DafnySequence.<dafny.CodePoint>concatenate(prefix, Format.__default.NatToString(this.nextId));
      (this).nextId = (this.nextId).add(java.math.BigInteger.ONE);
    }
    return id;
  }
  public void Add(dafny.DafnySequence<? extends dafny.CodePoint> id, Screen.Element el)
  {
    (this).elements = dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Screen.Element>>concatenate(this.elements, dafny.DafnySequence.<dafny.Tuple2<dafny.DafnySequence<? extends dafny.CodePoint>, Screen.Element>> of(dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Screen.Element>_typeDescriptor(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), Screen.Element._typeDescriptor()), dafny.Tuple2.<dafny.DafnySequence<? extends dafny.CodePoint>, Screen.Element>create(id, el)));
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> AddFresh(dafny.DafnySequence<? extends dafny.CodePoint> prefix, Screen.Element el)
  {
    dafny.DafnySequence<? extends dafny.CodePoint> id = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
    if(true) {
      dafny.DafnySequence<? extends dafny.CodePoint> _out0;
      _out0 = (this).Fresh(prefix);
      id = _out0;
      (this).Add(id, el);
    }
    return id;
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> AddButton(dafny.DafnySequence<? extends dafny.CodePoint> caption, boolean enabled, java.math.BigInteger tapId, dafny.DafnySequence<? extends dafny.CodePoint> variant)
  {
    dafny.DafnySequence<? extends dafny.CodePoint> id = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
    if(true) {
      Screen.Element _0_el;
      _0_el = Screen.__default.ButtonEl(caption, enabled, tapId, variant);
      dafny.DafnySequence<? extends dafny.CodePoint> _out0;
      _out0 = (this).AddFresh(dafny.DafnySequence.asUnicodeString("btn"), _0_el);
      id = _out0;
    }
    return id;
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> AddText(dafny.DafnySequence<? extends dafny.CodePoint> text, dafny.DafnySequence<? extends dafny.CodePoint> variant)
  {
    dafny.DafnySequence<? extends dafny.CodePoint> id = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
    if(true) {
      dafny.DafnySequence<? extends dafny.CodePoint> _out0;
      _out0 = (this).AddFresh(dafny.DafnySequence.asUnicodeString("txt"), Screen.__default.TextEl(text, variant));
      id = _out0;
    }
    return id;
  }
  public dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> AddTexts(dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> lines, dafny.DafnySequence<? extends dafny.CodePoint> variant)
  {
    dafny.DafnySequence<? extends dafny.DafnySequence<? extends dafny.CodePoint>> ids = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR));
    if(true) {
      ids = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> empty(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR));
      java.math.BigInteger _0_i = java.math.BigInteger.ZERO;
      _0_i = java.math.BigInteger.ZERO;
      while ((_0_i).compareTo(java.math.BigInteger.valueOf((lines).length())) < 0) {
        dafny.DafnySequence<? extends dafny.CodePoint> _1_id;
        dafny.DafnySequence<? extends dafny.CodePoint> _out0;
        _out0 = (this).AddText(((dafny.DafnySequence<? extends dafny.CodePoint>)(java.lang.Object)((lines).select(dafny.Helpers.toInt((_0_i))))), variant);
        _1_id = _out0;
        ids = dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>>concatenate(ids, dafny.DafnySequence.<dafny.DafnySequence<? extends dafny.CodePoint>> of(dafny.DafnySequence.<dafny.CodePoint>_typeDescriptor(dafny.TypeDescriptor.UNICODE_CHAR), _1_id));
        _0_i = (_0_i).add(java.math.BigInteger.ONE);
      }
    }
    return ids;
  }
  @Override
  public java.lang.String toString() {
    return "BankApp.SpecBuilder";
  }
}
