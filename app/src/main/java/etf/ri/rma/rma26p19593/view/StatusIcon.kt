package etf.ri.rma.rma26p19593.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import etf.ri.rma.rma26p19593.model.StatusKviz
import etf.ri.rma.rma26p19593.R

@Composable
fun StatusIcon(status: StatusKviz) {

    //par, funkcija na osnovu primljenog statusa dodjeljuje par id-description
    val (iconRes, description) = when (status) {
        StatusKviz.PLAVA -> Pair(R.drawable.plava, "Plava")
        StatusKviz.ZELENA -> Pair(R.drawable.zelena, "Zelena")
        StatusKviz.ZUTA -> Pair(R.drawable.zuta, "Žuta")
        StatusKviz.CRVENA -> Pair(R.drawable.crvena, "Crvena")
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