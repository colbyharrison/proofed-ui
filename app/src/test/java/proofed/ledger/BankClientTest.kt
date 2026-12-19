package proofed.ledger

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BankClientTest {
    @Test
    fun openDepositAndWithdrawFollowVerifiedRules() {
        val client = BankClient()
        open(client, "Cash", "100")
        client.send(BankEvent.AmountChanged("40"))
        var view = client.send(BankEvent.Deposit)
        assertEquals("40", view.selected.balance)
        assertEquals("40", view.total)

        client.send(BankEvent.AmountChanged("15"))
        view = client.send(BankEvent.Withdraw)
        assertEquals("25", view.selected.balance)
        assertEquals("25", view.total)
    }

    @Test
    fun withdrawFailsAndLeavesStateUnchangedWhenFundsAreShort() {
        val client = BankClient()
        open(client, "Cash", "100")
        client.send(BankEvent.AmountChanged("10"))
        client.send(BankEvent.Deposit)
        client.send(BankEvent.AmountChanged("11"))
        val view = client.send(BankEvent.Withdraw)
        assertEquals("10", view.selected.balance)
        assertEquals("Not enough available funds.", view.message)
    }

    @Test
    fun transferConservesTotalAndUndoRestoresPreviousState() {
        val client = BankClient()
        open(client, "Cash", "100")
        client.send(BankEvent.AmountChanged("30"))
        client.send(BankEvent.Deposit)
        client.send(BankEvent.ShowHome)
        open(client, "Savings", "100")
        client.send(BankEvent.SelectAccount(1))
        client.send(BankEvent.AmountChanged("12"))
        client.send(BankEvent.TargetChanged("2"))
        var view = client.send(BankEvent.Transfer)
        assertEquals("18", view.selected.balance)
        assertEquals("30", view.total)

        view = client.send(BankEvent.Undo)
        assertEquals("30", view.selected.balance)
        assertEquals("30", view.total)
    }

    @Test
    fun holdReducesAvailableFundsUntilReleased() {
        val client = BankClient()
        open(client, "Cash", "100")
        client.send(BankEvent.AmountChanged("20"))
        client.send(BankEvent.Deposit)
        client.send(BankEvent.AmountChanged("7"))
        var view = client.send(BankEvent.PlaceHold)
        assertEquals("20", view.selected.balance)
        assertEquals("13", view.selected.available)
        assertEquals(1, view.holds.size)

        client.send(BankEvent.HoldChanged(view.holds.first().id.toString()))
        view = client.send(BankEvent.ReleaseHold)
        assertEquals("20", view.selected.available)
        assertTrue(view.holds.isEmpty())
    }

    @Test
    fun amountsMustBePositiveWholeNumbers() {
        val client = BankClient()
        open(client, "Cash", "50")
        client.send(BankEvent.AmountChanged("0"))
        var view = client.send(BankEvent.Deposit)
        assertEquals("0", view.selected.balance)
        assertEquals("Amounts and limits must be positive whole numbers.", view.message)

        client.send(BankEvent.AmountChanged("abc"))
        view = client.send(BankEvent.Deposit)
        assertEquals("0", view.selected.balance)
        assertEquals("Amounts and limits must be positive whole numbers.", view.message)
    }

    private fun open(client: BankClient, name: String, limit: String) {
        client.send(BankEvent.ShowNewAccount)
        client.send(BankEvent.NameChanged(name))
        client.send(BankEvent.LimitChanged(limit))
        client.send(BankEvent.SubmitOpenAccount)
    }
}
