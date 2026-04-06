package etf.ri.rma.rma26p19593.view

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import etf.ri.rma.rma26p19593.model.Kviz
import androidx.compose.foundation.lazy.items
@Composable
fun KvizList(kvizovi: List<Kviz>) {

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("listaKvizova")
    ) {
        items(kvizovi) { kviz ->
            KvizItem(kviz)
        }
    }
}