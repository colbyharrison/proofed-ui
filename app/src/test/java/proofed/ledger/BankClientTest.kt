package proofed.ledger

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BankClientTest {
    @Test
    fun homeScreenDescribesTitleLinesAndButtons() {
        val screen = BankClient().screen()
        assertEquals("Proofed Bank", screen.title)
        assertTrue(screen.lines.any { it.startsWith("Day 0") })
        assertTrue(screen.lines.contains("No accounts yet."))
        assertEquals(
            listOf("New account", "Journal", "Undo", "Next day"),
            screen.buttons.map { it.caption },
        )
        assertFalse(screen.buttons.first { it.tapId == UNDO }.enabled)
        assertTrue(screen.fields.isEmpty())
    }

    @Test
    fun openDepositAndWithdrawFollowVerifiedRules() {
        val client = BankClient()
        open(client, "Cash", "100")
        client.edit(AMOUNT, "40")
        var screen = client.tap(DEPOSIT)
        assertTrue(screen.lines.contains("Balance 40"))
        assertTrue(screen.lines.any { it.contains("Total 40") })

        client.edit(AMOUNT, "15")
        screen = client.tap(WITHDRAW)
        assertTrue(screen.lines.contains("Balance 25"))
        assertTrue(screen.lines.any { it.contains("Total 25") })
    }

    @Test
    fun withdrawFailsAndLeavesStateUnchangedWhenFundsAreShort() {
        val client = BankClient()
        open(client, "Cash", "100")
        client.edit(AMOUNT, "10")
        client.tap(DEPOSIT)
        client.edit(AMOUNT, "11")
        val screen = client.tap(WITHDRAW)
        assertTrue(screen.lines.contains("Balance 10"))
        assertTrue(screen.lines.contains("Not enough available funds."))
    }

    @Test
    fun transferConservesTotalAndUndoRestoresPreviousState() {
        val client = BankClient()
        open(client, "Cash", "100")
        client.edit(AMOUNT, "30")
        client.tap(DEPOSIT)
        client.tap(BACK)
        open(client, "Savings", "100")
        client.tap(BACK)
        var screen = client.tap(SELECT_BASE + 1)
        client.edit(AMOUNT, "12")
        client.edit(TARGET, "2")
        screen = client.tap(TRANSFER)
        assertTrue(screen.lines.contains("Balance 18"))
        assertTrue(screen.lines.any { it.contains("Total 30") })

        screen = client.tap(UNDO)
        assertTrue(screen.lines.contains("Balance 30"))
        assertTrue(screen.lines.any { it.contains("Total 30") })
    }

    @Test
    fun holdReducesAvailableFundsUntilReleased() {
        val client = BankClient()
        open(client, "Cash", "100")
        client.edit(AMOUNT, "20")
        client.tap(DEPOSIT)
        client.edit(AMOUNT, "7")
        var screen = client.tap(PLACE_HOLD)
        assertTrue(screen.lines.contains("Balance 20"))
        assertTrue(screen.lines.contains("Available 13"))
        assertTrue(screen.lines.any { it.startsWith("Hold #") })

        val holdLine = screen.lines.first { it.startsWith("Hold #") }
        val holdId = holdLine.removePrefix("Hold #").substringBefore(":")
        client.edit(HOLD, holdId)
        screen = client.tap(RELEASE)
        assertTrue(screen.lines.contains("Available 20"))
        assertTrue(screen.lines.none { it.startsWith("Hold #") })
    }

    @Test
    fun amountsMustBePositiveWholeNumbers() {
        val client = BankClient()
        open(client, "Cash", "50")
        client.edit(AMOUNT, "0")
        var screen = client.tap(DEPOSIT)
        assertTrue(screen.lines.contains("Balance 0"))
        assertTrue(screen.lines.contains("Amounts and limits must be positive whole numbers."))

        client.edit(AMOUNT, "abc")
        screen = client.tap(DEPOSIT)
        assertTrue(screen.lines.contains("Balance 0"))
        assertTrue(screen.lines.contains("Amounts and limits must be positive whole numbers."))
    }

    @Test
    fun disabledUndoTapLeavesTheScreenUnchanged() {
        val client = BankClient()
        val before = client.screen()
        val after = client.tap(UNDO)
        assertEquals(before, after)
    }

    private fun open(client: BankClient, name: String, limit: String) {
        client.tap(NEW_ACCOUNT)
        client.edit(NAME, name)
        client.edit(LIMIT, limit)
        client.tap(SUBMIT_OPEN)
    }

    companion object {
        const val NEW_ACCOUNT = 1L
        const val UNDO = 3L
        const val SUBMIT_OPEN = 5L
        const val BACK = 6L
        const val DEPOSIT = 7L
        const val WITHDRAW = 8L
        const val PLACE_HOLD = 9L
        const val TRANSFER = 10L
        const val RELEASE = 12L
        const val NAME = 1L
        const val LIMIT = 2L
        const val AMOUNT = 3L
        const val TARGET = 4L
        const val HOLD = 5L
        const val SELECT_BASE = 1000L
    }
}
