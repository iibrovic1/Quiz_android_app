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


//funkcija koja spaja KvizBody i KvizHeader u Card tjst jedan Kviz
@Composable
fun KvizItem(
    kviz: Kviz,
    status: StatusKviz,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier
            .padding(8.dp)
            .testTag("kviz_item_${kviz.naziv.replace(" ", "")}")
    ) {

        Column {
            KvizHeader(kviz.nazivPredmeta, status)
            KvizBody(kviz, status)
        }
    }
}