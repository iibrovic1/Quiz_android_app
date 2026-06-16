package ba.etf.rma26.projekat.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import ba.etf.rma26.projekat.data.models.Kviz
import ba.etf.rma26.projekat.data.models.StatusKviz

@Composable
fun KvizCard(kviz: Kviz, status: StatusKviz) {

    Column {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFB0BEC5))
                .padding(12.dp)
        ) {
            Text(text = kviz.nazivPredmeta ?: "")
            Box(modifier = Modifier.align(Alignment.TopEnd)) {
                StatusIcon(status)
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFF5F5F5))
                .padding(12.dp)
        ) {
            Text(text = kviz.naziv)
            Text(text = kviz.datumPocetka.substring(0, 10))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("${kviz.trajanje} min")
            }
        }
    }
}
