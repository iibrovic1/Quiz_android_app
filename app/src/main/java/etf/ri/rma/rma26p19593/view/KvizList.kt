package etf.ri.rma.rma26p19593.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import etf.ri.rma.rma26p19593.model.Kviz
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.unit.dp

@Composable
fun KvizList(kvizovi: List<Kviz>) {

    val rows = kvizovi.chunked(2) // dijeli u parove

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("listaKvizova")
    ) {
        items(rows) { rowItems ->

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                rowItems.forEach { kviz ->
                    Box(
                        modifier = Modifier.weight(1f)
                    ) {
                        KvizItem(kviz)
                    }
                }

                // ako je neparan broj → prazno mjesto
                if (rowItems.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}