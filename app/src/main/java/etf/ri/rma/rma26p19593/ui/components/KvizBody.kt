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
import etf.ri.rma.rma26p19593.data.models.Kviz
import etf.ri.rma.rma26p19593.data.models.StatusKviz

@Composable
fun KvizBody(
    kviz: Kviz,
    status: StatusKviz
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF5F5F5))
            .padding(12.dp)
    ) {

        Text(text = kviz.naziv)

        Text(
            text = kviz.datumPocetka.substring(0, 10)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("${kviz.trajanje} min")
            Text("")
        }
    }
}