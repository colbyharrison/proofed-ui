package proofed.ledger

import dafny.CodePoint
import dafny.DafnySequence
import proofed.ledger.dafny.App
import java.math.BigInteger

/**
 * Boundary around the verified Dafny app.
 *
 * The core returns json-render JSON. This class parses that JSON and forwards
 * tap ids, field text, and slider values. It does not format money, choose a
 * page, hide controls, or decide whether an action is allowed.
 */
class BankClient {
    private val app: App = App().also { it.__ctor() }

    fun screenJson(): String = string(app.GetScreenJson())

    fun screen(): JsonSpec = JsonSpec.parse(screenJson())

    fun tap(tapId: Long): JsonSpec {
        app.Tap(BigInteger.valueOf(tapId))
        return screen()
    }

    fun edit(fieldId: Long, text: String): JsonSpec {
        app.Edit(BigInteger.valueOf(fieldId), DafnySequence.asUnicodeString(text))
        return screen()
    }

    fun slide(sliderId: Long, value: Long): JsonSpec {
        app.SetSlider(BigInteger.valueOf(sliderId), BigInteger.valueOf(value))
        return screen()
    }

    private fun string(value: DafnySequence<out CodePoint>): String = value.verbatimString()
}
