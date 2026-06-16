package ba.etf.rma26.projekat.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import ba.etf.rma26.projekat.data.models.StatusKviz
import ba.etf.rma26.projekat.R

@Composable
fun StatusIcon(status: StatusKviz) {

    //par, funkcija na osnovu primljenog statusa dodjeljuje par id-description
    val (iconRes, description) = when (status) {
        StatusKviz.URADJEN   -> Pair(R.drawable.plava,  "Urađen")
        StatusKviz.AKTIVAN   -> Pair(R.drawable.zelena, "Aktivan")
        StatusKviz.BUDUCI    -> Pair(R.drawable.zuta,   "Budući")
        StatusKviz.PROPUSTEN -> Pair(R.drawable.crvena, "Propušten")
    }
//onda se na osnovu tog para kreira image odnosno indikator statusa
    Image(
        painter = painterResource(iconRes),
        contentDescription = description,
        modifier = Modifier
            .size(16.dp)
            .testTag("kviz_status_icon") //testTag
    )
}