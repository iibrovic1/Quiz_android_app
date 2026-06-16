package ba.etf.rma26.projekat.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import ba.etf.rma26.projekat.data.models.Kviz
import ba.etf.rma26.projekat.data.models.StatusKviz

@Composable
fun KvizItem(
    kviz: Kviz,
    status: StatusKviz,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .padding(8.dp)
            .clickable { onClick() }
            .testTag("kviz_item_${kviz.naziv}")
    ) {
        KvizCard(kviz, status)
    }
}