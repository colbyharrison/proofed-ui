package proofed.ledger

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.BeforeClass
import org.junit.Test
import java.net.HttpURLConnection
import java.net.URL

class BankClientTest {
    @org.junit.Before
    fun resetServer() {
        val connection = URL("http://127.0.0.1:8765/reset").openConnection() as HttpURLConnection
        connection.connectTimeout = 2000
        connection.readTimeout = 2000
        assertEquals(200, connection.responseCode)
        connection.inputStream.close()
    }

    @Test
    fun homeScreenComesFromTheMockServer() {
        val client = client()
        val screen = client.load()
        assertEquals("page", screen.root)
        assertTrue(screen.allText().contains("Proofed Bank"))
        assertTrue(screen.allText().any { it.startsWith("Day 0") })
        assertTrue(screen.elements.values.any { it.pressTapId == NOTICE })
        assertTrue(screen.elements.values.any { it.props.optString("label") == "New account" })
        assertTrue(screenTypes(screen).all { it in PRIMITIVES })
    }

    @Test
    fun noticeComponentIsOnlyMockJson() {
        val client = client()
        client.load()
        val screen = client.tap(NOTICE)
        assertTrue(screen.allText().any { it.contains("Notice component exists only in the mock server JSON") })
        assertTrue(screen.elements.values.any { it.changeSliderId == NOTICE_SLIDER })
        val noticeSlider = screen.elements.values.first { it.changeSliderId == NOTICE_SLIDER }
        assertEquals("Slider", noticeSlider.type)
        assertEquals(7L, noticeSlider.props.optLong("value"))
    }

    @Test
    fun sliderFromMockServerCanMoveInsideTheBankRule() {
        val client = client()
        client.load()
        client.tap(DEALS)
        val moved = client.slide(BONUS_SLIDER, 30)
        assertEquals(null, client.lastRejection)
        val movedSlider = moved.elements.values.first { it.changeSliderId == BONUS_SLIDER }
        assertEquals("Slider", movedSlider.type)
        assertEquals(30L, movedSlider.props.optLong("value"))
    }

    @Test
    fun dafnyRejectsASliderValueThatBreaksTheBankRule() {
        val client = client()
        client.load()
        val deals = client.tap(DEALS)
        val slider = deals.elements.values.first { it.changeSliderId == BONUS_SLIDER }
        assertEquals("Slider", slider.type)
        assertEquals(100L, slider.props.optLong("max"))
        val after = client.slide(BONUS_SLIDER, 80)
        assertNotNull(client.lastRejection)
        assertTrue(client.lastRejection!!.contains("bank rule"))
        assertEquals(0L, after.elements.values.first { it.changeSliderId == BONUS_SLIDER }.props.optLong("value"))
        assertTrue(screenTypes(after).all { it in PRIMITIVES })
    }

    @Test
    fun dafnyRejectsABadPayload() {
        val client = client()
        client.load()
        client.tap(NOTICE)
        val after = client.tap(BROKEN)
        assertNotNull(client.lastRejection)
        assertTrue(client.lastRejection!!.contains("bad child id") || client.lastRejection!!.contains("root"))
        assertTrue(after.allText().any { it.contains("Notice") })
    }

    @Test
    fun dafnyRejectsDisabledUndo() {
        val client = client()
        client.load()
        val after = client.tap(UNDO)
        assertNotNull(client.lastRejection)
        assertTrue(client.lastRejection!!.contains("disabled") || client.lastRejection!!.contains("Undo"))
        assertTrue(after.allText().contains("Proofed Bank"))
    }

    @Test
    fun openDepositAndWithdrawFollowVerifiedRules() {
        val client = client()
        open(client, "Cash", "100")
        client.edit(AMOUNT, "40")
        var screen = client.tap(DEPOSIT)
        assertTrue(screen.allText().any { it.contains("Balance 40") })

        client.edit(AMOUNT, "15")
        screen = client.tap(WITHDRAW)
        assertTrue(screen.allText().any { it.contains("Balance 25") })
    }

    @Test
    fun withdrawThatBreaksAvailableFundsIsRejected() {
        val client = client()
        open(client, "Cash", "100")
        client.edit(AMOUNT, "10")
        client.tap(DEPOSIT)
        client.edit(AMOUNT, "11")
        val screen = client.tap(WITHDRAW)
        assertNotNull(client.lastRejection)
        assertTrue(client.lastRejection!!.contains("available-funds"))
        assertTrue(screen.allText().any { it.contains("Balance 10") })
    }

    private fun client(): BankClient = BankClient("http://127.0.0.1:8765")

    private fun screenTypes(screen: JsonSpec): Set<String> =
        screen.elements.values.map { it.type }.toSet()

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
        const val DEPOSIT = 7L
        const val WITHDRAW = 8L
        const val DEALS = 14L
        const val NOTICE = 22L
        const val BROKEN = 90L
        const val NAME = 1L
        const val LIMIT = 2L
        const val AMOUNT = 3L
        const val BONUS_SLIDER = 1L
        const val NOTICE_SLIDER = 3L
        val PRIMITIVES = setOf("Stack", "Overlay", "Text", "Image", "Button", "List", "Field", "Slider")

        @JvmStatic
        @BeforeClass
        fun requireMockServer() {
            val connection = URL("http://127.0.0.1:8765/health").openConnection() as HttpURLConnection
            connection.connectTimeout = 2000
            connection.readTimeout = 2000
            assertEquals(200, connection.responseCode)
        }
    }
}
