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
          
            val viewModel = remember { KlasaViewModel() }


            LaunchedEffect(Unit) {
                viewModel.loadKvizovi()
            }

            MaterialTheme {
                Surface(color = MaterialTheme.colorScheme.background) {

                    KvizScreen(viewModel = viewModel)
                }
            }
        }
    }
}