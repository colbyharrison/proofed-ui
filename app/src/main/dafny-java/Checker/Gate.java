// Class Gate
// Dafny class Gate compiled into Java
package Checker;

@SuppressWarnings({"unchecked", "deprecation"})
public class Gate {
  public Gate() {
    this.app = null;
    this.screen = Screen.Default();
    this.json = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
    this.ready = false;
  }
  public proofed.ledger.dafny.App app;
  public Screen screen;
  public dafny.DafnySequence<? extends dafny.CodePoint> json;
  public boolean ready;
  public void __ctor()
  {
    proofed.ledger.dafny.App _nw0 = new proofed.ledger.dafny.App();
    _nw0.__ctor();
    (this).app = _nw0;
    (this).screen = Screen.create(dafny.DafnySequence.asUnicodeString(""), dafny.DafnySequence.<Node> empty(Node._typeDescriptor()));
    (this).json = dafny.DafnySequence.asUnicodeString("");
    (this).ready = false;
  }
  public CheckResult AcceptScreen(dafny.DafnySequence<? extends dafny.CodePoint> received)
  {
    CheckResult result = CheckResult.Default();
    if(true) {
      CheckResult _0_checked;
      _0_checked = __default.CheckScreenJson(received);
      if (!((_0_checked).dtor_ok())) {
        result = _0_checked;
        return result;
      }
      dafny.Tuple2<Boolean, Screen> _1_parsed;
      _1_parsed = __default.ParseScreen(received);
      (this).screen = (_1_parsed).dtor__1();
      (this).json = received;
      (this).ready = true;
      result = __default.Accept();
    }
    return result;
  }
  public CheckResult Check(Event event)
  {
    CheckResult result = CheckResult.Default();
    if(true) {
      result = __default.CheckEvent(this.screen, event, this.app);
    }
    return result;
  }
  public void Apply(Event event)
  {
    Event _source0 = event;
    if (_source0.is_Tap()) {
      java.math.BigInteger _0___mcc_h0 = ((Checker.Event_Tap)_source0)._tapId;
      java.math.BigInteger _1_tapId = _0___mcc_h0;
      (this.app).Tap(_1_tapId);
    } else if (_source0.is_Edit()) {
      java.math.BigInteger _2___mcc_h1 = ((Checker.Event_Edit)_source0)._fieldId;
      dafny.DafnySequence<? extends dafny.CodePoint> _3___mcc_h2 = ((Checker.Event_Edit)_source0)._text;
      dafny.DafnySequence<? extends dafny.CodePoint> _4_text = _3___mcc_h2;
      java.math.BigInteger _5_fieldId = _2___mcc_h1;
      (this.app).Edit(_5_fieldId, _4_text);
    } else {
      java.math.BigInteger _6___mcc_h3 = ((Checker.Event_Slide)_source0)._sliderId;
      java.math.BigInteger _7___mcc_h4 = ((Checker.Event_Slide)_source0)._value;
      java.math.BigInteger _8_value = _7___mcc_h4;
      java.math.BigInteger _9_sliderId = _6___mcc_h3;
      (this.app).SetSlider(_9_sliderId, _8_value);
    }
    dafny.DafnySequence<? extends dafny.CodePoint> _out0;
    _out0 = (this.app).GetScreenJson();
    (this).json = _out0;
  }
  public CheckResult Run(Event event)
  {
    CheckResult result = CheckResult.Default();
    if(true) {
      CheckResult _out0;
      _out0 = (this).Check(event);
      result = _out0;
      if ((result).dtor_ok()) {
        (this).Apply(event);
      }
    }
    return result;
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> ScreenJson()
  {
    dafny.DafnySequence<? extends dafny.CodePoint> current = dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR);
    if(true) {
      current = this.json;
    }
    return current;
  }
  @Override
  public java.lang.String toString() {
    return "Checker.Gate";
  }
}
