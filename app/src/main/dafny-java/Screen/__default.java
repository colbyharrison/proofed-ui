// Class __default
// Dafny class __default compiled into Java
package Screen;

@SuppressWarnings({"unchecked", "deprecation"})
public class __default {
  public __default() {
  }
  public static dafny.DafnySequence<? extends ScreenButton> CardButtons(dafny.DafnySequence<? extends Card> cards) {
    dafny.DafnySequence<? extends ScreenButton> _0___accumulator = dafny.DafnySequence.<ScreenButton> empty(ScreenButton._typeDescriptor());
    TAIL_CALL_START: while (true) {
      if ((java.math.BigInteger.valueOf((cards).length())).signum() == 0) {
        return dafny.DafnySequence.<ScreenButton>concatenate(_0___accumulator, dafny.DafnySequence.<ScreenButton> empty(ScreenButton._typeDescriptor()));
      } else {
        _0___accumulator = dafny.DafnySequence.<ScreenButton>concatenate(_0___accumulator, (((Card)(java.lang.Object)((cards).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_buttons());
        dafny.DafnySequence<? extends Card> _in0 = (cards).drop(java.math.BigInteger.ONE);
        cards = _in0;
        continue TAIL_CALL_START;
      }
    }
  }
  public static dafny.DafnySequence<? extends ScreenButton> SectionButtons(Section section) {
    return dafny.DafnySequence.<ScreenButton>concatenate(dafny.DafnySequence.<ScreenButton>concatenate((section).dtor_buttons(), __default.CardButtons((section).dtor_cards())), __default.VideoButtons((section).dtor_video()));
  }
  public static dafny.DafnySequence<? extends ScreenButton> VideoButtons(dafny.DafnySequence<? extends VideoRegion> video) {
    if ((java.math.BigInteger.valueOf((video).length())).signum() == 0) {
      return dafny.DafnySequence.<ScreenButton> empty(ScreenButton._typeDescriptor());
    } else if ((((VideoRegion)(java.lang.Object)((video).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_playing()) {
      return dafny.DafnySequence.<ScreenButton> of(ScreenButton._typeDescriptor(), ScreenButton.create(dafny.DafnySequence.asUnicodeString("Pause"), true, (((VideoRegion)(java.lang.Object)((video).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_pauseTapId()));
    } else {
      return dafny.DafnySequence.<ScreenButton> of(ScreenButton._typeDescriptor(), ScreenButton.create(dafny.DafnySequence.asUnicodeString("Play"), true, (((VideoRegion)(java.lang.Object)((video).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_playTapId()));
    }
  }
  public static dafny.DafnySequence<? extends ScreenButton> SectionsButtons(dafny.DafnySequence<? extends Section> sections) {
    dafny.DafnySequence<? extends ScreenButton> _0___accumulator = dafny.DafnySequence.<ScreenButton> empty(ScreenButton._typeDescriptor());
    TAIL_CALL_START: while (true) {
      if ((java.math.BigInteger.valueOf((sections).length())).signum() == 0) {
        return dafny.DafnySequence.<ScreenButton>concatenate(_0___accumulator, dafny.DafnySequence.<ScreenButton> empty(ScreenButton._typeDescriptor()));
      } else {
        _0___accumulator = dafny.DafnySequence.<ScreenButton>concatenate(_0___accumulator, __default.SectionButtons(((Section)(java.lang.Object)((sections).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))));
        dafny.DafnySequence<? extends Section> _in0 = (sections).drop(java.math.BigInteger.ONE);
        sections = _in0;
        continue TAIL_CALL_START;
      }
    }
  }
  public static dafny.DafnySequence<? extends ScreenButton> NavButtons(dafny.DafnySequence<? extends NavItem> nav) {
    dafny.DafnySequence<? extends ScreenButton> _0___accumulator = dafny.DafnySequence.<ScreenButton> empty(ScreenButton._typeDescriptor());
    TAIL_CALL_START: while (true) {
      if ((java.math.BigInteger.valueOf((nav).length())).signum() == 0) {
        return dafny.DafnySequence.<ScreenButton>concatenate(_0___accumulator, dafny.DafnySequence.<ScreenButton> empty(ScreenButton._typeDescriptor()));
      } else {
        _0___accumulator = dafny.DafnySequence.<ScreenButton>concatenate(_0___accumulator, dafny.DafnySequence.<ScreenButton> of(ScreenButton._typeDescriptor(), ScreenButton.create((((NavItem)(java.lang.Object)((nav).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_caption(), (((NavItem)(java.lang.Object)((nav).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_enabled(), (((NavItem)(java.lang.Object)((nav).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_tapId())));
        dafny.DafnySequence<? extends NavItem> _in0 = (nav).drop(java.math.BigInteger.ONE);
        nav = _in0;
        continue TAIL_CALL_START;
      }
    }
  }
  public static dafny.DafnySequence<? extends ScreenButton> OverlayButtons(dafny.DafnySequence<? extends Overlay> overlay) {
    if ((java.math.BigInteger.valueOf((overlay).length())).signum() == 0) {
      return dafny.DafnySequence.<ScreenButton> empty(ScreenButton._typeDescriptor());
    } else {
      return (((Overlay)(java.lang.Object)((overlay).select(dafny.Helpers.toInt((java.math.BigInteger.ZERO)))))).dtor_buttons();
    }
  }
  public static dafny.DafnySequence<? extends ScreenButton> AllButtons(ScreenDesc desc) {
    return dafny.DafnySequence.<ScreenButton>concatenate(dafny.DafnySequence.<ScreenButton>concatenate(__default.NavButtons((desc).dtor_nav()), __default.SectionsButtons((desc).dtor_sections())), __default.OverlayButtons((desc).dtor_overlay()));
  }
  @Override
  public java.lang.String toString() {
    return "Screen._default";
  }
}
