package proofed.ledger

import dafny.CodePoint
import dafny.DafnySequence
import proofed.ledger.dafny.App
import proofed.ledger.dafny.ScreenButton
import proofed.ledger.dafny.ScreenDesc
import proofed.ledger.dafny.ScreenField
import java.math.BigInteger

/**
 * Boundary around the verified Dafny app.
 *
 * This class converts the screen description and forwards tap ids and field
 * text. It does not format money, choose a page, or decide whether a button
 * is allowed.
 */
class BankClient {
    private val app: App = App().also { it.__ctor() }

    fun screen(): ScreenUi = toScreen(app.GetScreen())

    fun tap(tapId: Long): ScreenUi {
        app.Tap(BigInteger.valueOf(tapId))
        return screen()
    }

    fun edit(fieldId: Long, text: String): ScreenUi {
        app.Edit(BigInteger.valueOf(fieldId), DafnySequence.asUnicodeString(text))
        return screen()
    }

    private fun toScreen(desc: ScreenDesc): ScreenUi = ScreenUi(
        title = string(desc._title),
        lines = strings(desc._lines),
        fields = items(desc._fields).map(::toField),
        buttons = items(desc._buttons).map(::toButton),
    )

    private fun toField(field: ScreenField) = FieldUi(
        fieldId = field._fieldId.toLong(),
        caption = string(field._caption),
        value = string(field._value),
    )

    private fun toButton(button: ScreenButton) = ButtonUi(
        caption = string(button._caption),
        enabled = button._enabled,
        tapId = button._tapId.toLong(),
    )

    private fun string(value: DafnySequence<out CodePoint>): String = value.verbatimString()

    private fun strings(sequence: DafnySequence<out DafnySequence<out CodePoint>>): List<String> =
        items(sequence).map(::string)

    private fun <T> items(sequence: DafnySequence<out T>): List<T> =
        (0 until sequence.length()).map { sequence.select(it) }
}

data class ScreenUi(
    val title: String,
    val lines: List<String>,
    val fields: List<FieldUi>,
    val buttons: List<ButtonUi>,
)

data class FieldUi(
    val fieldId: Long,
    val caption: String,
    val value: String,
)

data class ButtonUi(
    val caption: String,
    val enabled: Boolean,
    val tapId: Long,
)
