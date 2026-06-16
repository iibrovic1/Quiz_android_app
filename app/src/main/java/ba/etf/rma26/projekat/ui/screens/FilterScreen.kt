package ba.etf.rma26.projekat.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import ba.etf.rma26.projekat.R
import ba.etf.rma26.projekat.ui.components.FilterDropdown
import ba.etf.rma26.projekat.ui.components.UpisNaPredmet
import ba.etf.rma26.projekat.viewmodel.KlasaViewModel

@Composable
fun FilterScreen(navController: NavController, viewModel: KlasaViewModel) {

    Column(modifier = Modifier.padding(16.dp)) {

        UpisNaPredmet(viewModel)

        Spacer(modifier = Modifier.height(16.dp))

        Text(stringResource(R.string.filteri))

        FilterDropdown(
            selected = viewModel.selectedFilter,
            onSelectedChange = {
                viewModel.setFilter(it)
            }
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = stringResource(R.string.pronadjeno_kvizova, viewModel.kvizovi.size),
            modifier = Modifier.testTag("brojKvizova")
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                navController.navigate("kvizovi")
            },
            modifier = Modifier.testTag("prikaziKvizoveDugme")
        ) {
            Text(stringResource(R.string.prikazi_kvizove))
        }
    }
}