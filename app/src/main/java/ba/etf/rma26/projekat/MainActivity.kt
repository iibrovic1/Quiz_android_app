package ba.etf.rma26.projekat

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.lifecycleScope
import ba.etf.rma26.projekat.data.repositories.AccountRepository
import ba.etf.rma26.projekat.navigation.AppNavigation
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    lifecycleScope.launch {
        if (AccountRepository.getHash().isBlank()) {
            AccountRepository.postaviHash("demo")
        }
    }

    setContent {
        AppNavigation()
    }
}
}