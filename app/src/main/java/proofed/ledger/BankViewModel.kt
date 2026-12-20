package proofed.ledger

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class BankViewModel(
    private val client: BankClient = BankClient(),
) : ViewModel() {
    var spec by mutableStateOf(JsonSpec("page", emptyMap()))
        private set
    var rejection by mutableStateOf<String?>(null)
        private set

    init {
        viewModelScope.launch {
            refresh { client.loadOrKeep() }
        }
    }

    fun onTap(tapId: Long) {
        viewModelScope.launch { refresh { client.tap(tapId) } }
    }

    fun onEdit(fieldId: Long, text: String) {
        viewModelScope.launch { refresh { client.edit(fieldId, text) } }
    }

    fun onSlide(sliderId: Long, value: Long) {
        viewModelScope.launch { refresh { client.slide(sliderId, value) } }
    }

    private suspend fun refresh(block: () -> JsonSpec) {
        val next = withContext(Dispatchers.IO) { block() }
        spec = next
        rejection = client.lastRejection
    }
}
