package proofed.ledger

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BankViewModel(
    private val client: BankClient = BankClient(),
) : ViewModel() {
    var view by mutableStateOf(client.view())
        private set

    fun onEvent(event: BankEvent) {
        view = client.send(event)
    }
}
