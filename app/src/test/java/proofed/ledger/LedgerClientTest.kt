package proofed.ledger

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LedgerClientTest {
    @Test
    fun depositAndWithdrawChangeBalanceByExactAmount() {
        val client = LedgerClient()
        assertEquals("0", client.snapshot().balance)

        val deposited = client.deposit("25") as LedgerResult.Applied
        assertEquals("25", deposited.snapshot.balance)

        val withdrawn = client.withdraw("10") as LedgerResult.Applied
        assertEquals("15", withdrawn.snapshot.balance)
    }

    @Test
    fun withdrawFailsAndLeavesStateUnchangedWhenAmountExceedsBalance() {
        val client = LedgerClient()
        client.deposit("5")
        val before = client.snapshot()

        val result = client.withdraw("6")
        assertTrue(result is LedgerResult.Rejected)
        assertEquals(before, client.snapshot())
        assertEquals("5", client.snapshot().balance)
    }

    @Test
    fun undoRestoresPreviousState() {
        val client = LedgerClient()
        client.deposit("8")
        client.withdraw("3")
        assertEquals("5", client.snapshot().balance)

        val undone = client.undo() as LedgerResult.Applied
        assertEquals("8", undone.snapshot.balance)

        val undoneAgain = client.undo() as LedgerResult.Applied
        assertEquals("0", undoneAgain.snapshot.balance)
        assertFalse(client.snapshot().canUndo)
    }

    @Test
    fun amountsMustBePositive() {
        val client = LedgerClient()
        client.deposit("4")

        assertTrue(client.deposit("0") is LedgerResult.Rejected)
        assertTrue(client.deposit("-2") is LedgerResult.Rejected)
        assertTrue(client.withdraw("0") is LedgerResult.Rejected)
        assertEquals("4", client.snapshot().balance)
    }
}
