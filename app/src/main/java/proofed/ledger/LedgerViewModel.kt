package proofed.ledger

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

data class LedgerUiState(
    val balance: String,
    val amountText: String,
    val canUndo: Boolean,
    val status: String,
)

sealed class LedgerEvent {
    data class AmountChanged(val value: String) : LedgerEvent()
    data object Deposit : LedgerEvent()
    data object Withdraw : LedgerEvent()
    data object Undo : LedgerEvent()
}

class LedgerViewModel(
    private val client: LedgerClient = LedgerClient(),
) : ViewModel() {
    var uiState by mutableStateOf(stateFrom(client.snapshot(), amountText = "", status = ""))
        private set

    fun onEvent(event: LedgerEvent) {
        when (event) {
            is LedgerEvent.AmountChanged -> {
                uiState = uiState.copy(amountText = event.value)
            }
            LedgerEvent.Deposit -> apply(client.deposit(uiState.amountText), success = "Deposit applied.")
            LedgerEvent.Withdraw -> apply(client.withdraw(uiState.amountText), success = "Withdraw applied.")
            LedgerEvent.Undo -> apply(client.undo(), success = "Undo applied.")
        }
    }

    private fun apply(result: LedgerResult, success: String) {
        uiState = when (result) {
            is LedgerResult.Applied -> stateFrom(result.snapshot, uiState.amountText, success)
            is LedgerResult.Rejected -> uiState.copy(
                balance = client.snapshot().balance,
                canUndo = client.snapshot().canUndo,
                status = result.message,
            )
        }
    }

    private fun stateFrom(snapshot: LedgerSnapshot, amountText: String, status: String) = LedgerUiState(
        balance = snapshot.balance,
        amountText = amountText,
        canUndo = snapshot.canUndo,
        status = status,
    )
}
