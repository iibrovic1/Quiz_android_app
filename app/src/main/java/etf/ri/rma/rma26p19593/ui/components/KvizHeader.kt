package etf.ri.rma.rma26p19593.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import etf.ri.rma.rma26p19593.data.models.StatusKviz

@Composable
fun KvizHeader(predmet: String, status: StatusKviz) {

    Box(
        modifier = Modifier
            .fillMaxWidth()   //header zauzima max sirinu, a samo potrebnu duzinu, sa paddingom i svime
            .background(Color(0xFFB0BEC5)) //malo tamnija boja headera
            .padding(12.dp)
    ) {

        Text(text = predmet)


        Box(modifier = Modifier.align(Alignment.TopEnd)) {
            StatusIcon(status)
        }
    }
}