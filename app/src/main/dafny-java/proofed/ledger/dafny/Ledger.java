// Class Ledger
// Dafny class Ledger compiled into Java
package proofed.ledger.dafny;

@SuppressWarnings({"unchecked", "deprecation"})
public class Ledger {
  public Ledger() {
    this.balance = java.math.BigInteger.ZERO;
    this.history = dafny.DafnySequence.<java.math.BigInteger> empty(dafny.TypeDescriptor.BIG_INTEGER);
  }
  public java.math.BigInteger balance;
  public dafny.DafnySequence<? extends java.math.BigInteger> history;
  public void __ctor()
  {
    (this).balance = java.math.BigInteger.ZERO;
    (this).history = dafny.DafnySequence.<java.math.BigInteger> empty(dafny.TypeDescriptor.BIG_INTEGER);
  }
  public java.math.BigInteger GetBalance() {
    return this.balance;
  }
  public boolean CanUndo() {
    return (java.math.BigInteger.valueOf((this.history).length())).signum() == 1;
  }
  public void Deposit(java.math.BigInteger amount)
  {
    (this).history = dafny.DafnySequence.<java.math.BigInteger>concatenate(this.history, dafny.DafnySequence.<java.math.BigInteger> of(dafny.TypeDescriptor.BIG_INTEGER, this.balance));
    (this).balance = (this.balance).add(amount);
  }
  public boolean Withdraw(java.math.BigInteger amount)
  {
    boolean ok = false;
    if(true) {
      if ((amount).compareTo(this.balance) > 0) {
        ok = false;
      } else {
        (this).history = dafny.DafnySequence.<java.math.BigInteger>concatenate(this.history, dafny.DafnySequence.<java.math.BigInteger> of(dafny.TypeDescriptor.BIG_INTEGER, this.balance));
        (this).balance = (this.balance).subtract(amount);
        ok = true;
      }
    }
    return ok;
  }
  public boolean Undo()
  {
    boolean undone = false;
    if(true) {
      if ((java.math.BigInteger.valueOf((this.history).length())).signum() == 0) {
        undone = false;
      } else {
        (this).balance = ((java.math.BigInteger)(java.lang.Object)((this.history).select(dafny.Helpers.toInt(((java.math.BigInteger.valueOf((this.history).length())).subtract(java.math.BigInteger.ONE))))));
        (this).history = (this.history).take((java.math.BigInteger.valueOf((this.history).length())).subtract(java.math.BigInteger.ONE));
        undone = true;
      }
    }
    return undone;
  }
  @Override
  public java.lang.String toString() {
    return "LedgerCore.Ledger";
  }
}
