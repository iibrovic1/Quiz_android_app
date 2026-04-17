package etf.ri.rma.rma26p19593.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import etf.ri.rma.rma26p19593.data.Kviz
import etf.ri.rma.rma26p19593.data.StatusKviz
import java.time.format.DateTimeFormatter

@Composable
fun KvizBody(kviz: Kviz, status: StatusKviz) {

    val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy") //formatiran datum radi izgleda


    //na osnovu statusa Kviza, koji se datum Kviza pokazuje
    val datum = when (status) {
        StatusKviz.PLAVA -> kviz.datumRada?.format(formatter)   //formatirani datumi
        StatusKviz.ZUTA -> kviz.datumPocetak.format(formatter)
        StatusKviz.ZELENA,
        StatusKviz.CRVENA -> kviz.datumKraj.format(formatter)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF5F5F5))
            .padding(12.dp)
    ) {

        Text(text = kviz.naziv)

        Text(text = datum ?: "")

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("${kviz.trajanje} min")
            Text(kviz.osvojeniBodovi?.toString() ?: "")   //ako nije null da prikaze broj bodova
        }
    }
}