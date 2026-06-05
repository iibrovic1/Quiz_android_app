package ba.etf.rma26.projekat.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import ba.etf.rma26.projekat.ui.components.KvizList
import ba.etf.rma26.projekat.viewmodel.KlasaViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KvizoviScreen(navController: NavController, viewModel: KlasaViewModel) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(viewModel.selectedFilter) },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Text(
                            text = "←",
                            fontSize = 28.sp
                        )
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
                    navController.navigate(
                        "pitanja/${it.id}"
                    )
                }
            )
        }
    }
}