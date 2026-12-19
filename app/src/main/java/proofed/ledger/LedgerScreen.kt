package proofed.ledger

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun LedgerScreen(
    state: LedgerUiState,
    onEvent: (LedgerEvent) -> Unit,
) {
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text("Account ledger", style = MaterialTheme.typography.headlineMedium)
            Text("Balance", style = MaterialTheme.typography.labelLarge)
            Text(state.balance, style = MaterialTheme.typography.displaySmall)

            OutlinedTextField(
                value = state.amountText,
                onValueChange = { onEvent(LedgerEvent.AmountChanged(it)) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Amount") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Button(
                    onClick = { onEvent(LedgerEvent.Deposit) },
                    modifier = Modifier.weight(1f),
                ) {
                    Text("Deposit")
                }
                Button(
                    onClick = { onEvent(LedgerEvent.Withdraw) },
                    modifier = Modifier.weight(1f),
                ) {
                    Text("Withdraw")
                }
            }

            OutlinedButton(
                onClick = { onEvent(LedgerEvent.Undo) },
                enabled = state.canUndo,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Undo")
            }

            if (state.status.isNotEmpty()) {
                Spacer(Modifier.height(8.dp))
                Text(state.status, style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}
