package ba.etf.rma26.projekat.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import ba.etf.rma26.projekat.data.models.StatusKviz
import ba.etf.rma26.projekat.ui.components.KvizList
import ba.etf.rma26.projekat.ui.components.StatusIcon
import ba.etf.rma26.projekat.viewmodel.KlasaViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KvizoviScreen(navController: NavController, viewModel: KlasaViewModel) {

    var showHelp by remember { mutableStateOf(false) }

    if (showHelp) {
        AlertDialog(
            onDismissRequest = { showHelp = false },
            title = { Text("Legenda statusa kviza") },
            text = {
                Column {
                    val stavke = listOf(
                        StatusKviz.ZELENA to "Aktivan kviz — može se rješavati",
                        StatusKviz.PLAVA  to "Urađen kviz",
                        StatusKviz.ZUTA   to "Budući kviz — još nije počeo",
                        StatusKviz.CRVENA to "Prošli kviz — nije urađen"
                    )
                    stavke.forEach { (status, opis) ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(vertical = 4.dp)
                        ) {
                            StatusIcon(status)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(opis)
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showHelp = false }) {
                    Text("Zatvori")
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(viewModel.selectedFilter) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Text(text = "←", fontSize = 28.sp)
                    }
                },
                actions = {
                    IconButton(onClick = { showHelp = true }) {
                        Text(text = "?", fontSize = 20.sp)
                    }
                }
            )
        }
    ) { padding ->

        Column(modifier = Modifier.padding(padding)) {
            KvizList(
                kvizovi = viewModel.kvizovi,
                viewModel = viewModel,
                onKvizClick = {
                    navController.navigate("pitanja/${it.id}")
                }
            )
        }
    }
}