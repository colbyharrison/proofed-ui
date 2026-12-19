// Class JournalCard
// Dafny class JournalCard compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public class JournalCard {
  public dafny.DafnySequence<? extends dafny.CodePoint> _kind;
  public java.math.BigInteger _accountId;
  public java.math.BigInteger _otherId;
  public java.math.BigInteger _amount;
  public java.math.BigInteger _day;
  public JournalCard (dafny.DafnySequence<? extends dafny.CodePoint> kind, java.math.BigInteger accountId, java.math.BigInteger otherId, java.math.BigInteger amount, java.math.BigInteger day) {
    this._kind = kind;
    this._accountId = accountId;
    this._otherId = otherId;
    this._amount = amount;
    this._day = day;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    JournalCard o = (JournalCard)other;
    return true && java.util.Objects.equals(this._kind, o._kind) && java.util.Objects.equals(this._accountId, o._accountId) && java.util.Objects.equals(this._otherId, o._otherId) && java.util.Objects.equals(this._amount, o._amount) && java.util.Objects.equals(this._day, o._day);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._kind);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._accountId);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._otherId);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._amount);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._day);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("BankApp.JournalCard.JournalCard");
    s.append("(");
    s.append(dafny.Helpers.ToStringLiteral(this._kind));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._accountId));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._otherId));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._amount));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._day));
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<JournalCard> _TYPE = dafny.TypeDescriptor.<JournalCard>referenceWithInitializer(JournalCard.class, () -> JournalCard.Default());
  public static dafny.TypeDescriptor<JournalCard> _typeDescriptor() {
    return (dafny.TypeDescriptor<JournalCard>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final JournalCard theDefault = JournalCard.create(dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO);
  public static JournalCard Default() {
    return theDefault;
  }
  public static JournalCard create(dafny.DafnySequence<? extends dafny.CodePoint> kind, java.math.BigInteger accountId, java.math.BigInteger otherId, java.math.BigInteger amount, java.math.BigInteger day) {
    return new JournalCard(kind, accountId, otherId, amount, day);
  }
  public static JournalCard create_JournalCard(dafny.DafnySequence<? extends dafny.CodePoint> kind, java.math.BigInteger accountId, java.math.BigInteger otherId, java.math.BigInteger amount, java.math.BigInteger day) {
    return create(kind, accountId, otherId, amount, day);
  }
  public boolean is_JournalCard() { return true; }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_kind() {
    return this._kind;
  }
  public java.math.BigInteger dtor_accountId() {
    return this._accountId;
  }
  public java.math.BigInteger dtor_otherId() {
    return this._otherId;
  }
  public java.math.BigInteger dtor_amount() {
    return this._amount;
  }
  public java.math.BigInteger dtor_day() {
    return this._day;
  }
}
