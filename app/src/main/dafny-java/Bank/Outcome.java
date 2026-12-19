// Class Outcome
// Dafny class Outcome compiled into Java
package Bank;

@SuppressWarnings({"unchecked", "deprecation"})
public abstract class Outcome {
  public Outcome() {
  }
  private static final dafny.TypeDescriptor<Outcome> _TYPE = dafny.TypeDescriptor.<Outcome>referenceWithInitializer(Outcome.class, () -> Outcome.Default());
  public static dafny.TypeDescriptor<Outcome> _typeDescriptor() {
    return (dafny.TypeDescriptor<Outcome>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final Outcome theDefault = Outcome.create_Success();
  public static Outcome Default() {
    return theDefault;
  }
  public static Outcome create_Success() {
    return new Outcome_Success();
  }
  public static Outcome create_UnknownAccount() {
    return new Outcome_UnknownAccount();
  }
  public static Outcome create_AccountClosed() {
    return new Outcome_AccountClosed();
  }
  public static Outcome create_BadAmount() {
    return new Outcome_BadAmount();
  }
  public static Outcome create_EmptyName() {
    return new Outcome_EmptyName();
  }
  public static Outcome create_InsufficientFunds() {
    return new Outcome_InsufficientFunds();
  }
  public static Outcome create_DailyLimitExceeded() {
    return new Outcome_DailyLimitExceeded();
  }
  public static Outcome create_SameAccount() {
    return new Outcome_SameAccount();
  }
  public static Outcome create_UnknownHold() {
    return new Outcome_UnknownHold();
  }
  public static Outcome create_BalanceNotZero() {
    return new Outcome_BalanceNotZero();
  }
  public static Outcome create_HoldsRemain() {
    return new Outcome_HoldsRemain();
  }
  public static Outcome create_NothingToUndo() {
    return new Outcome_NothingToUndo();
  }
  public boolean is_Success() { return this instanceof Outcome_Success; }
  public boolean is_UnknownAccount() { return this instanceof Outcome_UnknownAccount; }
  public boolean is_AccountClosed() { return this instanceof Outcome_AccountClosed; }
  public boolean is_BadAmount() { return this instanceof Outcome_BadAmount; }
  public boolean is_EmptyName() { return this instanceof Outcome_EmptyName; }
  public boolean is_InsufficientFunds() { return this instanceof Outcome_InsufficientFunds; }
  public boolean is_DailyLimitExceeded() { return this instanceof Outcome_DailyLimitExceeded; }
  public boolean is_SameAccount() { return this instanceof Outcome_SameAccount; }
  public boolean is_UnknownHold() { return this instanceof Outcome_UnknownHold; }
  public boolean is_BalanceNotZero() { return this instanceof Outcome_BalanceNotZero; }
  public boolean is_HoldsRemain() { return this instanceof Outcome_HoldsRemain; }
  public boolean is_NothingToUndo() { return this instanceof Outcome_NothingToUndo; }
  public static java.util.ArrayList<Outcome> AllSingletonConstructors() {
    java.util.ArrayList<Outcome> singleton_iterator = new java.util.ArrayList<>();
    singleton_iterator.add(new Outcome_Success());
    singleton_iterator.add(new Outcome_UnknownAccount());
    singleton_iterator.add(new Outcome_AccountClosed());
    singleton_iterator.add(new Outcome_BadAmount());
    singleton_iterator.add(new Outcome_EmptyName());
    singleton_iterator.add(new Outcome_InsufficientFunds());
    singleton_iterator.add(new Outcome_DailyLimitExceeded());
    singleton_iterator.add(new Outcome_SameAccount());
    singleton_iterator.add(new Outcome_UnknownHold());
    singleton_iterator.add(new Outcome_BalanceNotZero());
    singleton_iterator.add(new Outcome_HoldsRemain());
    singleton_iterator.add(new Outcome_NothingToUndo());
    return singleton_iterator;
  }
}
