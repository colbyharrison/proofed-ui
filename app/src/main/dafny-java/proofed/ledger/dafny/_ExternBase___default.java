// Class _ExternBase___default
// Dafny class __default compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public abstract class _ExternBase___default {
  public _ExternBase___default() {
  }
  public static boolean KnownCommand(java.math.BigInteger tapId) {
    return ((java.math.BigInteger.ONE).compareTo(tapId) <= 0) && ((tapId).compareTo(java.math.BigInteger.valueOf(21L)) <= 0);
  }
  public static boolean KnownField(java.math.BigInteger fieldId) {
    return ((java.math.BigInteger.ONE).compareTo(fieldId) <= 0) && ((fieldId).compareTo(java.math.BigInteger.valueOf(5L)) <= 0);
  }
  public static boolean KnownSlider(java.math.BigInteger sliderId) {
    return (java.util.Objects.equals(sliderId, __default.BonusSliderId())) || (java.util.Objects.equals(sliderId, __default.TermSliderId()));
  }
  public static java.math.BigInteger BonusSliderId()
  {
    return java.math.BigInteger.ONE;
  }
  public static java.math.BigInteger TermSliderId()
  {
    return java.math.BigInteger.valueOf(2L);
  }
  public static java.math.BigInteger DealHighYield()
  {
    return java.math.BigInteger.ONE;
  }
  public static java.math.BigInteger DealTravel()
  {
    return java.math.BigInteger.valueOf(2L);
  }
  public static java.math.BigInteger DealTerm()
  {
    return java.math.BigInteger.valueOf(3L);
  }
  public static java.math.BigInteger DealWelcome()
  {
    return java.math.BigInteger.valueOf(4L);
  }
  public static java.math.BigInteger DealLoyalty()
  {
    return java.math.BigInteger.valueOf(5L);
  }
  public static java.math.BigInteger ShowHomeId()
  {
    return java.math.BigInteger.valueOf(6L);
  }
  public static java.math.BigInteger ShowDealsId()
  {
    return java.math.BigInteger.valueOf(14L);
  }
  public static java.math.BigInteger ShowJournalId()
  {
    return java.math.BigInteger.valueOf(2L);
  }
  public static java.math.BigInteger ShowBoundsId()
  {
    return java.math.BigInteger.valueOf(15L);
  }
  public static java.math.BigInteger ShowHelpId()
  {
    return java.math.BigInteger.valueOf(21L);
  }
  public static java.math.BigInteger SelectAccountBase()
  {
    return java.math.BigInteger.valueOf(1000L);
  }
  public static java.math.BigInteger SelectDealBase()
  {
    return java.math.BigInteger.valueOf(2000L);
  }
  public static java.math.BigInteger ApplyDealBase()
  {
    return java.math.BigInteger.valueOf(3000L);
  }
  public static java.math.BigInteger WatchDealBase()
  {
    return java.math.BigInteger.valueOf(4000L);
  }
  public static java.math.BigInteger PauseVideoId()
  {
    return java.math.BigInteger.valueOf(19L);
  }
  public static java.math.BigInteger PlayVideoId()
  {
    return java.math.BigInteger.valueOf(18L);
  }
  public static java.math.BigInteger ShowNewAccountId()
  {
    return java.math.BigInteger.ONE;
  }
  public static java.math.BigInteger NextDayId()
  {
    return java.math.BigInteger.valueOf(4L);
  }
  public static java.math.BigInteger SubmitOpenAccountId()
  {
    return java.math.BigInteger.valueOf(5L);
  }
  public static java.math.BigInteger DepositId()
  {
    return java.math.BigInteger.valueOf(7L);
  }
  public static java.math.BigInteger WithdrawId()
  {
    return java.math.BigInteger.valueOf(8L);
  }
  public static java.math.BigInteger UndoId()
  {
    return java.math.BigInteger.valueOf(3L);
  }
  public static java.math.BigInteger NameFieldId()
  {
    return java.math.BigInteger.ONE;
  }
  public static java.math.BigInteger LimitFieldId()
  {
    return java.math.BigInteger.valueOf(2L);
  }
  public static java.math.BigInteger AmountFieldId()
  {
    return java.math.BigInteger.valueOf(3L);
  }
  public static java.math.BigInteger TargetFieldId()
  {
    return java.math.BigInteger.valueOf(4L);
  }
  public static java.math.BigInteger HoldFieldId()
  {
    return java.math.BigInteger.valueOf(5L);
  }
  public static java.math.BigInteger PlaceHoldId()
  {
    return java.math.BigInteger.valueOf(9L);
  }
  public static java.math.BigInteger TransferId()
  {
    return java.math.BigInteger.valueOf(10L);
  }
  public static java.math.BigInteger CaptureHoldId()
  {
    return java.math.BigInteger.valueOf(11L);
  }
  public static java.math.BigInteger ReleaseHoldId()
  {
    return java.math.BigInteger.valueOf(12L);
  }
  public static java.math.BigInteger CloseAccountId()
  {
    return java.math.BigInteger.valueOf(13L);
  }
  public static java.math.BigInteger OpenBoundsSheetId()
  {
    return java.math.BigInteger.valueOf(20L);
  }
  public static java.math.BigInteger ConfirmApplyId()
  {
    return java.math.BigInteger.valueOf(16L);
  }
  public static java.math.BigInteger CancelSheetId()
  {
    return java.math.BigInteger.valueOf(17L);
  }
  @Override
  public java.lang.String toString() {
    return "BankApp._default";
  }
}
