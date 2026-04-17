package etf.ri.rma.rma26p19593.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import etf.ri.rma.rma26p19593.ui.components.FilterDropdown
import etf.ri.rma.rma26p19593.ui.components.UpisNaPredmet
import etf.ri.rma.rma26p19593.viewmodel.KlasaViewModel

@Composable
fun FilterScreen(navController: NavController, viewModel: KlasaViewModel) {

    Column(modifier = Modifier.padding(16.dp)) {

        UpisNaPredmet(viewModel)

        Spacer(modifier = Modifier.height(16.dp))

        Text("Filteri")

        FilterDropdown(
            selected = viewModel.selectedFilter,
            onSelectedChange = {
                viewModel.setFilter(it)
            }
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Pronađeno je ${viewModel.kvizovi.size} kvizova",
            modifier = Modifier.testTag("brojKvizova")
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                navController.navigate("kvizovi")
            },
            modifier = Modifier.testTag("prikaziKvizoveDugme")
        ) {
            Text("Prikaži kvizove")
        }
    }
}