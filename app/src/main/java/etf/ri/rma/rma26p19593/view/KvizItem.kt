package etf.ri.rma.rma26p19593.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

import etf.ri.rma.rma26p19593.model.*
import etf.ri.rma.rma26p19593.model.KvizStaticData.getReferentDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Composable
fun KvizItem(kviz: Kviz) {

    val status = kviz.getStatus(KvizStaticData.getReferentDate())

    val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy")

    val datum = when (status) {
        StatusKviz.PLAVA -> kviz.datumRada?.format(formatter)
        StatusKviz.ZUTA -> kviz.datumPocetak.format(formatter)
        StatusKviz.ZELENA,
        StatusKviz.CRVENA -> kviz.datumKraj.format(formatter)
    }

    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
            .testTag("kviz_item_${kviz.naziv}"),
        shape = RoundedCornerShape(20.dp)
    ) {

        Column {

            // HEADER
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF90A4AE))
                    .padding(12.dp)
            ) {

                Text(
                    text = kviz.nazivPredmeta,
                    style = MaterialTheme.typography.titleMedium
                )

                Box(modifier = Modifier.align(Alignment.TopEnd)) {
                    StatusIcon(status)
                }
            }

            // BODY
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFECEFF1))
                    .padding(12.dp)
            ) {

                Text(text = kviz.naziv)

                Text(text = datum ?: "")

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "${kviz.trajanje} min")

                    Text(text = kviz.osvojeniBodovi?.toString() ?: "")
                }
            }
        }
    }
}