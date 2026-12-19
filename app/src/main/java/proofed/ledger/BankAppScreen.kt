package proofed.ledger

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun BankAppScreen(
    screen: ScreenUi,
    onTap: (Long) -> Unit,
    onEdit: (Long, String) -> Unit,
) {
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(screen.title, style = MaterialTheme.typography.headlineMedium)
            screen.lines.forEach { line ->
                Text(line, style = MaterialTheme.typography.bodyLarge)
            }
            screen.fields.forEach { field ->
                OutlinedTextField(
                    value = field.value,
                    onValueChange = { onEdit(field.fieldId, it) },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(field.caption) },
                    singleLine = true,
                )
            }
            screen.buttons.forEach { button ->
                Button(
                    onClick = { onTap(button.tapId) },
                    enabled = button.enabled,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(button.caption)
                }
            }
        }
    }
}
