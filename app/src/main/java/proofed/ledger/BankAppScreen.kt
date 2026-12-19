package proofed.ledger

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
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
fun BankAppScreen(
    view: BankView,
    onEvent: (BankEvent) -> Unit,
) {
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text("Proofed Bank", style = MaterialTheme.typography.headlineMedium)
            Text("Day ${view.day}  ·  Total ${view.total}", style = MaterialTheme.typography.bodyLarge)
            if (view.message.isNotEmpty()) {
                Text(view.message, style = MaterialTheme.typography.bodyLarge)
            }
            when (view.screen) {
                BankScreen.Home -> HomeScreen(view, onEvent)
                BankScreen.NewAccount -> NewAccountScreen(view, onEvent)
                BankScreen.Detail -> DetailScreen(view, onEvent)
                BankScreen.Journal -> JournalScreen(view, onEvent)
            }
        }
    }
}

@Composable
private fun HomeScreen(view: BankView, onEvent: (BankEvent) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        Button(onClick = { onEvent(BankEvent.ShowNewAccount) }, modifier = Modifier.weight(1f)) {
            Text("New account")
        }
        OutlinedButton(onClick = { onEvent(BankEvent.ShowJournal) }, modifier = Modifier.weight(1f)) {
            Text("Journal")
        }
    }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        OutlinedButton(
            onClick = { onEvent(BankEvent.Undo) },
            enabled = view.canUndo,
            modifier = Modifier.weight(1f),
        ) { Text("Undo") }
        OutlinedButton(onClick = { onEvent(BankEvent.NextDay) }, modifier = Modifier.weight(1f)) {
            Text("Next day")
        }
    }
    if (view.accounts.isEmpty()) {
        Text("No accounts yet.")
    }
    view.accounts.forEach { account ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onEvent(BankEvent.SelectAccount(account.id)) }
                .padding(vertical = 8.dp),
        ) {
            Text("${account.name}  #${account.id}", style = MaterialTheme.typography.titleMedium)
            Text(
                if (account.open) {
                    "Balance ${account.balance}  ·  Available ${account.available}"
                } else {
                    "Closed"
                },
            )
        }
    }
}

@Composable
private fun NewAccountScreen(view: BankView, onEvent: (BankEvent) -> Unit) {
    OutlinedTextField(
        value = view.nameText,
        onValueChange = { onEvent(BankEvent.NameChanged(it)) },
        modifier = Modifier.fillMaxWidth(),
        label = { Text("Account name") },
        singleLine = true,
    )
    AmountField("Daily limit", view.limitText) { onEvent(BankEvent.LimitChanged(it)) }
    Button(onClick = { onEvent(BankEvent.SubmitOpenAccount) }, modifier = Modifier.fillMaxWidth()) {
        Text("Open account")
    }
    OutlinedButton(onClick = { onEvent(BankEvent.ShowHome) }, modifier = Modifier.fillMaxWidth()) {
        Text("Back")
    }
}

@Composable
private fun DetailScreen(view: BankView, onEvent: (BankEvent) -> Unit) {
    val account = view.selected
    Text("${account.name}  #${account.id}", style = MaterialTheme.typography.titleLarge)
    Text(if (account.open) "Open" else "Closed")
    Text("Balance ${account.balance}")
    Text("Available ${account.available}")
    Text("Held ${account.held}")
    Text("Daily limit ${account.dailyLimit}  ·  Withdrawn today ${account.withdrawnToday}")

    AmountField("Amount", view.amountText) { onEvent(BankEvent.AmountChanged(it)) }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        Button(onClick = { onEvent(BankEvent.Deposit) }, modifier = Modifier.weight(1f)) { Text("Deposit") }
        Button(onClick = { onEvent(BankEvent.Withdraw) }, modifier = Modifier.weight(1f)) { Text("Withdraw") }
    }
    Button(onClick = { onEvent(BankEvent.PlaceHold) }, modifier = Modifier.fillMaxWidth()) {
        Text("Place hold")
    }

    AmountField("Target account id", view.targetText) { onEvent(BankEvent.TargetChanged(it)) }
    Button(onClick = { onEvent(BankEvent.Transfer) }, modifier = Modifier.fillMaxWidth()) {
        Text("Transfer")
    }

    AmountField("Hold id", view.holdText) { onEvent(BankEvent.HoldChanged(it)) }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        OutlinedButton(onClick = { onEvent(BankEvent.CaptureHold) }, modifier = Modifier.weight(1f)) {
            Text("Capture")
        }
        OutlinedButton(onClick = { onEvent(BankEvent.ReleaseHold) }, modifier = Modifier.weight(1f)) {
            Text("Release")
        }
    }

    if (view.holds.isNotEmpty()) {
        Text("Holds", style = MaterialTheme.typography.titleMedium)
        view.holds.forEach { hold ->
            Text("Hold #${hold.id}: ${hold.amount}")
        }
    }

    OutlinedButton(onClick = { onEvent(BankEvent.CloseAccount) }, modifier = Modifier.fillMaxWidth()) {
        Text("Close account")
    }
    OutlinedButton(
        onClick = { onEvent(BankEvent.Undo) },
        enabled = view.canUndo,
        modifier = Modifier.fillMaxWidth(),
    ) { Text("Undo") }
    OutlinedButton(onClick = { onEvent(BankEvent.ShowHome) }, modifier = Modifier.fillMaxWidth()) {
        Text("Back")
    }
}

@Composable
private fun JournalScreen(view: BankView, onEvent: (BankEvent) -> Unit) {
    if (view.journal.isEmpty()) {
        Text("No journal entries.")
    }
    view.journal.forEach { entry ->
        Text("Day ${entry.day}  ${entry.kind}  acct ${entry.accountId}  other ${entry.otherId}  ${entry.amount}")
    }
    OutlinedButton(onClick = { onEvent(BankEvent.ShowHome) }, modifier = Modifier.fillMaxWidth()) {
        Text("Back")
    }
}

@Composable
private fun AmountField(label: String, value: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        label = { Text(label) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
    )
}
