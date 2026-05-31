package etf.ri.rma.rma26p19593.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag

import androidx.compose.foundation.lazy.items

import etf.ri.rma.rma26p19593.viewmodel.KlasaViewModel
import etf.ri.rma.rma26p19593.data.models.Kviz


//Lista Kvizova (KvizItem-a)
@Composable
fun KvizList(
    kvizovi: List<Kviz>,
    viewModel: KlasaViewModel,
    onKvizClick: (Kviz) -> Unit
){

    val rows = kvizovi.chunked(2) //chunked metoda dijeli listu na listu listi od 2 elementa (kviza)

    //lazycolumn redova

    LazyColumn(
        modifier = Modifier.testTag("listaKvizova")
    ) {
        items(rows) { rowItems ->

            Row(modifier = Modifier.fillMaxWidth()) {

                rowItems.forEach { kviz ->
                    KvizItem(
                        kviz = kviz,
                        status = viewModel.getStatus(kviz),
                        onClick = {
                            onKvizClick(kviz)
                        },
                        modifier = Modifier.weight(1f)
                    )
                } //za svaki kviz u redu od 2 ili 1 kviz napravi kvizItem

                if (rowItems.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                } //ako je samo jedan kviz u redu, nek bude prazno (Spacer) na mjestu drugog
            }
        }
    }
}