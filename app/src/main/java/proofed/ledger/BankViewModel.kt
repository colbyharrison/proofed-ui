package proofed.ledger

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BankViewModel(
    private val client: BankClient = BankClient(),
) : ViewModel() {
    var screen by mutableStateOf(client.screen())
        private set

    fun onTap(tapId: Long) {
        screen = client.tap(tapId)
    }

    fun onEdit(fieldId: Long, text: String) {
        screen = client.edit(fieldId, text)
    }

    fun onSlide(sliderId: Long, value: Long) {
        screen = client.slide(sliderId, value)
    }
}
