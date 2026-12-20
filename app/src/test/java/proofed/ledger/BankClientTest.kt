package proofed.ledger

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BankClientTest {
    @Test
    fun homeScreenJsonHasTitleNavAndAccountCard() {
        val client = BankClient()
        val json = client.screenJson()
        assertTrue(json.startsWith("{"))
        assertTrue(json.contains("\"root\""))
        assertTrue(json.contains("\"type\":\"Heading\"") || json.contains("\"type\": \"Heading\""))
        val screen = client.screen()
        assertEquals("page", screen.root)
        assertTrue(screen.allText().contains("Proofed Bank"))
        assertTrue(screen.allText().any { it.startsWith("Day 0") })
        assertTrue(screen.allText().contains("No accounts yet."))
        assertEquals("Accounts", screen.allButtons().first { it.tapId == BACK }.caption)
        assertEquals("Deals", screen.allButtons().first { it.tapId == DEALS }.caption)
        assertEquals("Activity", screen.allButtons().first { it.tapId == JOURNAL }.caption)
        assertEquals("Bounds", screen.allButtons().first { it.tapId == BOUNDS }.caption)
        assertEquals("Help", screen.allButtons().first { it.tapId == HELP }.caption)
        assertTrue(screen.allButtons().any { it.caption == "New account" && it.enabled })
        assertFalse(screen.allButtons().first { it.tapId == UNDO }.enabled)
        assertFalse(screen.hasType("Drawer"))
        assertTrue(screen.hasType("Grid"))
        assertTrue(screen.hasType("Card"))
    }

    @Test
    fun openDepositAndWithdrawFollowVerifiedRules() {
        val client = BankClient()
        open(client, "Cash", "100")
        client.edit(AMOUNT, "40")
        var screen = client.tap(DEPOSIT)
        assertTrue(screen.allText().contains("Balance 40"))
        assertTrue(screen.allText().any { it.contains("Total 40") })

        client.edit(AMOUNT, "15")
        screen = client.tap(WITHDRAW)
        assertTrue(screen.allText().contains("Balance 25"))
        assertTrue(screen.allText().any { it.contains("Total 25") })
    }

    @Test
    fun withdrawFailsAndLeavesStateUnchangedWhenFundsAreShort() {
        val client = BankClient()
        open(client, "Cash", "100")
        client.edit(AMOUNT, "10")
        client.tap(DEPOSIT)
        client.edit(AMOUNT, "11")
        val screen = client.tap(WITHDRAW)
        assertTrue(screen.allText().contains("Balance 10"))
        assertTrue(screen.allText().contains("Not enough available funds."))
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
        assertTrue(screen.allText().contains("Balance 18"))
        assertTrue(screen.allText().any { it.contains("Total 30") })

        screen = client.tap(UNDO)
        assertTrue(screen.allText().contains("Balance 30"))
        assertTrue(screen.allText().any { it.contains("Total 30") })
    }

    @Test
    fun holdReducesAvailableFundsUntilReleased() {
        val client = BankClient()
        open(client, "Cash", "100")
        client.edit(AMOUNT, "20")
        client.tap(DEPOSIT)
        client.edit(AMOUNT, "7")
        var screen = client.tap(PLACE_HOLD)
        assertTrue(screen.allText().contains("Balance 20"))
        assertTrue(screen.allText().contains("Available 13"))
        assertTrue(screen.allText().any { it.startsWith("Hold #") })

        val holdLine = screen.allText().first { it.startsWith("Hold #") }
        val holdId = holdLine.removePrefix("Hold #").substringBefore(":")
        client.edit(HOLD, holdId)
        screen = client.tap(RELEASE)
        assertTrue(screen.allText().contains("Available 20"))
        assertTrue(screen.allText().none { it.startsWith("Hold #") })
    }

    @Test
    fun amountsMustBePositiveWholeNumbers() {
        val client = BankClient()
        open(client, "Cash", "50")
        client.edit(AMOUNT, "0")
        var screen = client.tap(DEPOSIT)
        assertTrue(screen.allText().contains("Balance 0"))
        assertTrue(screen.allText().contains("Amounts and limits must be positive whole numbers."))

        client.edit(AMOUNT, "abc")
        screen = client.tap(DEPOSIT)
        assertTrue(screen.allText().contains("Balance 0"))
        assertTrue(screen.allText().contains("Amounts and limits must be positive whole numbers."))
    }

    @Test
    fun disabledUndoTapLeavesTheScreenUnchanged() {
        val client = BankClient()
        val before = client.screenJson()
        val after = client.tap(UNDO)
        assertEquals(before, client.screenJson())
        assertTrue(after.allText().contains("Proofed Bank"))
    }

    @Test
    fun dealsListingsChangeShapeAndFollowTheBonusSlider() {
        val client = BankClient()
        var screen = client.tap(DEALS)
        val titles = screen.cardTitles()
        assertTrue(titles.contains("High-yield boost"))
        assertTrue(titles.contains("Travel card"))
        assertTrue(titles.contains("Term deposit"))
        assertTrue(titles.contains("Welcome credit"))
        assertFalse(titles.contains("Loyalty top-up"))
        assertTrue(screen.badgeCount() >= 2)
        assertTrue(screen.hasType("Progress"))
        assertTrue(screen.allButtons().any { it.caption == "Watch" })
        assertTrue(screen.cardTitles().contains("Eligibility"))

        screen = client.slide(BONUS_SLIDER, 30)
        assertEquals(30L, screen.allSliders().first { it.sliderId == BONUS_SLIDER }.value)
        val filtered = screen.cardTitles()
        assertTrue(filtered.contains("Travel card"))
        assertFalse(filtered.contains("Loyalty top-up"))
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
        assertTrue(screen.allText().any { it.contains("Term deposit") })
        assertEquals(12L, screen.allSliders().first { it.sliderId == TERM_SLIDER }.value)
        screen = client.slide(TERM_SLIDER, 24)
        assertEquals(24L, screen.allSliders().first { it.sliderId == TERM_SLIDER }.value)

        client.tap(DEALS)
        screen = client.tap(SELECT_DEAL + 2)
        assertTrue(screen.hasType("Video"))
        assertFalse(screen.videoPlaying())
        screen = client.tap(PLAY)
        assertTrue(screen.videoPlaying())

        screen = client.tap(APPLY_DEAL + 2)
        assertTrue(screen.hasType("Drawer"))
        assertEquals("Confirm application", screen.drawerTitle())
        screen = client.tap(CONFIRM_APPLY)
        assertFalse(screen.hasType("Drawer"))
        assertTrue(screen.allText().any { it.contains("already applied") })
        assertTrue(screen.cardTitles().contains("Application"))
    }

    @Test
    fun boundsScreenDescribesVideoSliderAndOverlay() {
        val client = BankClient()
        var screen = client.tap(BOUNDS)
        assertTrue(screen.allText().any { it.contains("Bounds") })
        assertTrue(screen.hasType("Video"))
        assertTrue(screen.allSliders().isNotEmpty())
        screen = client.tap(OPEN_BOUNDS_SHEET)
        assertEquals("Overlay sample", screen.drawerTitle())
        screen = client.tap(CANCEL_SHEET)
        assertFalse(screen.hasType("Drawer"))
    }

    @Test
    fun helpScreenIsANewJsonLayoutWithNoClientChange() {
        val client = BankClient()
        val screen = client.tap(HELP)
        assertTrue(screen.allText().any { it.contains("Help") })
        assertTrue(screen.hasType("Alert"))
        assertTrue(screen.hasType("Separator"))
        assertTrue(screen.hasType("Grid"))
        assertTrue(screen.cardTitles().containsAll(listOf("Accounts", "Deals", "Proofs")))
        assertTrue(screen.allText().any { it.contains("Compose client did not change") })
        val allowed = setOf(
            "Stack", "Grid", "Card", "Heading", "Text", "Badge", "Progress",
            "Button", "Input", "Slider", "Drawer", "Separator", "Alert", "Video",
        )
        assertTrue(screen.types().all { it in allowed })
    }

    @Test
    fun rendererCatalogCoversHomeJsonWithoutClientScreenClasses() {
        val screen = BankClient().screen()
        val allowed = setOf(
            "Stack", "Grid", "Card", "Heading", "Text", "Badge", "Progress",
            "Button", "Input", "Slider", "Drawer", "Separator", "Alert", "Video",
        )
        assertTrue(screen.types().all { it in allowed })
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
        const val JOURNAL = 2L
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
        const val HELP = 21L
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

private fun JsonSpec.cardTitles(): List<String> =
    elements.values.filter { it.type == "Card" }.map { it.props.optString("title") }

private fun JsonSpec.badgeCount(): Int =
    elements.values.count { it.type == "Badge" }

private fun JsonSpec.videoPlaying(): Boolean =
    elements.values.first { it.type == "Video" }.props.optBoolean("playing")

private fun JsonSpec.drawerTitle(): String =
    elements.values.first { it.type == "Drawer" }.props.optString("title")
