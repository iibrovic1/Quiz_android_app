package etf.ri.rma.rma26p19593.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import etf.ri.rma.rma26p19593.data.models.*
import androidx.compose.foundation.clickable


//funkcija koja spaja KvizBody i KvizHeader u Card tjst jedan Kviz
@Composable
fun KvizItem(
    kviz: Kviz,
    status: StatusKviz,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
){

    Card(
        modifier = modifier
            .padding(8.dp)
            .clickable {
                onClick()
            }
            .testTag("kviz_item_${kviz.naziv}")
    ) {

        Column {
            KvizHeader(kviz.nazivPredmeta ?: "", status)
            KvizBody(kviz, status)
        }
    }
}