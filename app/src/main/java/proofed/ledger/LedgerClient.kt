package proofed.ledger

import proofed.ledger.dafny.Ledger
import java.math.BigInteger

/**
 * Thin boundary around the verified Dafny ledger.
 *
 * This class checks inputs, then forwards the call. Ledger rules live in
 * [dafny/Ledger.dfy], not here and not in the Compose UI.
 */
class LedgerClient {
    private val core: Ledger = Ledger().also { it.__ctor() }

    fun snapshot(): LedgerSnapshot = LedgerSnapshot(
        balance = core.GetBalance().toString(),
        canUndo = core.CanUndo(),
    )

    fun deposit(rawAmount: String): LedgerResult {
        val amount = parsePositiveAmount(rawAmount) ?: return LedgerResult.Rejected(inputError(rawAmount))
        core.Deposit(amount)
        return LedgerResult.Applied(snapshot())
    }

    fun withdraw(rawAmount: String): LedgerResult {
        val amount = parsePositiveAmount(rawAmount) ?: return LedgerResult.Rejected(inputError(rawAmount))
        val ok = core.Withdraw(amount)
        return if (ok) {
            LedgerResult.Applied(snapshot())
        } else {
            LedgerResult.Rejected("Withdraw failed: amount exceeds the balance.")
        }
    }

    fun undo(): LedgerResult {
        val undone = core.Undo()
        return if (undone) {
            LedgerResult.Applied(snapshot())
        } else {
            LedgerResult.Rejected("Nothing to undo.")
        }
    }

    private fun parsePositiveAmount(rawAmount: String): BigInteger? {
        val trimmed = rawAmount.trim()
        if (trimmed.isEmpty()) return null
        val value = try {
            BigInteger(trimmed)
        } catch (_: NumberFormatException) {
            return null
        }
        return if (value > BigInteger.ZERO) value else null
    }

    private fun inputError(rawAmount: String): String {
        val trimmed = rawAmount.trim()
        if (trimmed.isEmpty()) return "Enter a positive amount."
        return try {
            val value = BigInteger(trimmed)
            if (value <= BigInteger.ZERO) "Amounts must be positive." else "Enter a whole number."
        } catch (_: NumberFormatException) {
            "Enter a whole number."
        }
    }
}

data class LedgerSnapshot(
    val balance: String,
    val canUndo: Boolean,
)

sealed class LedgerResult {
    data class Applied(val snapshot: LedgerSnapshot) : LedgerResult()
    data class Rejected(val message: String) : LedgerResult()
}
