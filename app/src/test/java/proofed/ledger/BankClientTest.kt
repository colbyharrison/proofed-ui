package proofed.ledger

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BankClientTest {
    @Test
    fun homeScreenDescribesTitleNavAndAccountSection() {
        val screen = BankClient().screen()
        assertEquals("Proofed Bank", screen.title)
        assertTrue(screen.header.any { it.startsWith("Day 0") })
        assertTrue(screen.allLines().contains("No accounts yet."))
        assertEquals(listOf("Accounts", "Deals", "Activity", "Bounds"), screen.nav.map { it.caption })
        assertTrue(screen.allButtons().any { it.caption == "New account" && it.enabled })
        assertFalse(screen.allButtons().first { it.tapId == UNDO }.enabled)
        assertTrue(screen.overlay.isEmpty())
    }

    @Test
    fun openDepositAndWithdrawFollowVerifiedRules() {
        val client = BankClient()
        open(client, "Cash", "100")
        client.edit(AMOUNT, "40")
        var screen = client.tap(DEPOSIT)
        assertTrue(screen.allLines().contains("Balance 40"))
        assertTrue(screen.header.any { it.contains("Total 40") })

        client.edit(AMOUNT, "15")
        screen = client.tap(WITHDRAW)
        assertTrue(screen.allLines().contains("Balance 25"))
        assertTrue(screen.header.any { it.contains("Total 25") })
    }

    @Test
    fun withdrawFailsAndLeavesStateUnchangedWhenFundsAreShort() {
        val client = BankClient()
        open(client, "Cash", "100")
        client.edit(AMOUNT, "10")
        client.tap(DEPOSIT)
        client.edit(AMOUNT, "11")
        val screen = client.tap(WITHDRAW)
        assertTrue(screen.allLines().contains("Balance 10"))
        assertTrue(screen.header.contains("Not enough available funds."))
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
        assertTrue(screen.allLines().contains("Balance 18"))
        assertTrue(screen.header.any { it.contains("Total 30") })

        screen = client.tap(UNDO)
        assertTrue(screen.allLines().contains("Balance 30"))
        assertTrue(screen.header.any { it.contains("Total 30") })
    }

    @Test
    fun holdReducesAvailableFundsUntilReleased() {
        val client = BankClient()
        open(client, "Cash", "100")
        client.edit(AMOUNT, "20")
        client.tap(DEPOSIT)
        client.edit(AMOUNT, "7")
        var screen = client.tap(PLACE_HOLD)
        assertTrue(screen.allLines().contains("Balance 20"))
        assertTrue(screen.allLines().contains("Available 13"))
        assertTrue(screen.allLines().any { it.startsWith("Hold #") })

        val holdLine = screen.allLines().first { it.startsWith("Hold #") }
        val holdId = holdLine.removePrefix("Hold #").substringBefore(":")
        client.edit(HOLD, holdId)
        screen = client.tap(RELEASE)
        assertTrue(screen.allLines().contains("Available 20"))
        assertTrue(screen.allLines().none { it.startsWith("Hold #") })
    }

    @Test
    fun amountsMustBePositiveWholeNumbers() {
        val client = BankClient()
        open(client, "Cash", "50")
        client.edit(AMOUNT, "0")
        var screen = client.tap(DEPOSIT)
        assertTrue(screen.allLines().contains("Balance 0"))
        assertTrue(screen.header.contains("Amounts and limits must be positive whole numbers."))

        client.edit(AMOUNT, "abc")
        screen = client.tap(DEPOSIT)
        assertTrue(screen.allLines().contains("Balance 0"))
        assertTrue(screen.header.contains("Amounts and limits must be positive whole numbers."))
    }

    @Test
    fun disabledUndoTapLeavesTheScreenUnchanged() {
        val client = BankClient()
        val before = client.screen()
        val after = client.tap(UNDO)
        assertEquals(before, after)
    }

    @Test
    fun dealsListingsChangeShapeAndFollowTheBonusSlider() {
        val client = BankClient()
        var screen = client.tap(DEALS)
        val titles = screen.allCards().map { it.title }
        assertTrue(titles.contains("High-yield boost"))
        assertTrue(titles.contains("Travel card"))
        assertTrue(titles.contains("Term deposit"))
        assertTrue(titles.contains("Welcome credit"))
        assertFalse(titles.contains("Loyalty top-up"))
        assertTrue(screen.allCards().any { it.badges.size >= 2 })
        assertTrue(screen.allCards().any { it.progress.isNotEmpty() })
        assertTrue(screen.allCards().any { card -> card.buttons.any { it.caption == "Watch" } })
        assertTrue(screen.sections.any { it.title == "Eligibility" })

        screen = client.slide(BONUS_SLIDER, 30)
        assertEquals(30L, screen.allSliders().first { it.sliderId == BONUS_SLIDER }.value)
        val filtered = screen.allCards().map { it.title }
        assertTrue(filtered.contains("Travel card"))
        assertTrue(filtered.contains("Loyalty top-up").not())
        assertFalse(filtered.contains("High-yield boost"))
        assertFalse(filtered.contains("Welcome credit"))
    }

    @Test
    fun dealDetailOwnsSliderOverlayAndVideoRegion() {
        val client = BankClient()
        open(client, "Cash", "100")
        client.tap(BACK)
        client.edit(AMOUNT, "60")
        client.tap(SELECT_BASE + 1)
        client.tap(DEPOSIT)
        client.tap(DEALS)

        var screen = client.tap(SELECT_DEAL + 3)
        assertTrue(screen.crumbs.contains("Term deposit"))
        assertEquals(12L, screen.allSliders().first { it.sliderId == TERM_SLIDER }.value)
        screen = client.slide(TERM_SLIDER, 24)
        assertEquals(24L, screen.allSliders().first { it.sliderId == TERM_SLIDER }.value)

        client.tap(DEALS)
        screen = client.tap(SELECT_DEAL + 2)
        assertTrue(screen.sections.any { it.video.isNotEmpty() })
        assertFalse(screen.sections.flatMap { it.video }.first().playing)
        screen = client.tap(PLAY)
        assertTrue(screen.sections.flatMap { it.video }.first().playing)

        screen = client.tap(APPLY_DEAL + 2)
        assertEquals(1, screen.overlay.size)
        assertEquals("Confirm application", screen.overlay.first().title)
        screen = client.tap(CONFIRM_APPLY)
        assertTrue(screen.overlay.isEmpty())
        assertTrue(screen.allLines().any { it.contains("already applied") })
        assertTrue(screen.sections.any { it.title == "Application" })
    }

    @Test
    fun boundsScreenDescribesVideoSliderAndOverlay() {
        val client = BankClient()
        var screen = client.tap(BOUNDS)
        assertTrue(screen.crumbs.contains("Bounds"))
        assertTrue(screen.sections.any { it.video.isNotEmpty() })
        assertTrue(screen.allSliders().isNotEmpty())
        screen = client.tap(OPEN_BOUNDS_SHEET)
        assertEquals("Overlay sample", screen.overlay.first().title)
        screen = client.tap(CANCEL_SHEET)
        assertTrue(screen.overlay.isEmpty())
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
        const val DEALS = 14L
        const val BOUNDS = 15L
        const val CONFIRM_APPLY = 16L
        const val CANCEL_SHEET = 17L
        const val PLAY = 18L
        const val OPEN_BOUNDS_SHEET = 20L
        const val NAME = 1L
        const val LIMIT = 2L
        const val AMOUNT = 3L
        const val TARGET = 4L
        const val HOLD = 5L
        const val BONUS_SLIDER = 1L
        const val TERM_SLIDER = 2L
        const val SELECT_BASE = 1000L
        const val SELECT_DEAL = 2000L
        const val APPLY_DEAL = 3000L
    }
}
