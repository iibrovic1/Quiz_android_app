package etf.ri.rma.rma26p19593

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import etf.ri.rma.rma26p19593.view.KvizScreen
import etf.ri.rma.rma26p19593.viewmodel.KlasaViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Kreiranje instance ViewModela
            val viewModel = remember { KlasaViewModel() }

            // Početno učitavanje kvizova kada se aplikacija pokrene
            LaunchedEffect(Unit) {
                viewModel.loadKvizovi()
            }

            MaterialTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    // Poziv glavnog ekrana koji ste definisali u KvizScreen.kt
                    KvizScreen(viewModel = viewModel)
                }
            }
        }
    }
}