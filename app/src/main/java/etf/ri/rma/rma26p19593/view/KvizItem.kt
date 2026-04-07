package etf.ri.rma.rma26p19593.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

import etf.ri.rma.rma26p19593.model.*
import etf.ri.rma.rma26p19593.model.KvizStaticData.getReferentDate
import java.time.LocalDateTime

@Composable
fun KvizItem(kviz: Kviz) {

    val referentnoVrijemeDate = KvizStaticData.getReferentDate()
    val status = kviz.getStatus(referentnoVrijemeDate)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .testTag("kviz_item_${kviz.naziv}")
    ) {
        Row(modifier = Modifier.padding(16.dp)) {

            StatusIcon(status)

            Spacer(modifier = Modifier.width(12.dp))

            Column {

                Text(text = kviz.naziv)

                Text(text = kviz.nazivPredmeta)

                val datumText = when (status) {
                    StatusKviz.PLAVA -> kviz.datumRada.toString()
                    StatusKviz.ZUTA -> kviz.datumPocetak.toString()
                    StatusKviz.ZELENA,
                    StatusKviz.CRVENA -> kviz.datumKraj.toString()
                }

                Text(text = datumText)
            }
        }
    }
}