package proofed.ledger

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BankViewModel(
    private val client: BankClient = BankClient(),
) : ViewModel() {
    var spec by mutableStateOf(client.screen())
        private set

    fun onTap(tapId: Long) {
        spec = client.tap(tapId)
    }

    fun onEdit(fieldId: Long, text: String) {
        spec = client.edit(fieldId, text)
    }

    fun onSlide(sliderId: Long, value: Long) {
        spec = client.slide(sliderId, value)
    }
}
