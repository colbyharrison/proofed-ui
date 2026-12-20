package proofed.ledger

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val viewModel: BankViewModel = viewModel()
                JsonRenderScreen(
                    spec = viewModel.spec,
                    rejection = viewModel.rejection,
                    onTap = viewModel::onTap,
                    onEdit = viewModel::onEdit,
                    onSlide = viewModel::onSlide,
                )
            }
        }
    }
}
