package etf.ri.rma.rma26p19593

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import etf.ri.rma.rma26p19593.navigation.AppNavigation
import etf.ri.rma.rma26p19593.viewmodel.KlasaViewModel
import androidx.compose.runtime.LaunchedEffect
import etf.ri.rma.rma26p19593.data.repositories.AccountRepository
import etf.ri.rma.rma26p19593.data.repositories.KvizRepository

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            LaunchedEffect(Unit) {

                AccountRepository.postaviHash("demo")

                val kvizovi = KvizRepository.getAll()

                println("BROJ KVIZOVA = ${kvizovi.size}")
            }

            AppNavigation()
        }
    }
}