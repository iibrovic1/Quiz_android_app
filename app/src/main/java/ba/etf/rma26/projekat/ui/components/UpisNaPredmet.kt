package ba.etf.rma26.projekat.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import ba.etf.rma26.projekat.viewmodel.KlasaViewModel

@Composable
fun UpisNaPredmet(viewModel: KlasaViewModel) {

    val godine = listOf("1", "2", "3", "4", "5")

    val dostupniPredmeti = viewModel.predmeti.filter {
        it.godina.toString() == viewModel.selectedGodina
    }

    val dostupneGrupe = viewModel.grupe

    Column(modifier = Modifier.padding(16.dp)) {

        Dropdown(
            "Godina",
            viewModel.selectedGodina,
            godine,
            {
                viewModel.selectedGodina = it
                viewModel.selectedPredmet = null
                viewModel.selectedGrupa = null
            },
            "odabirGodina"
        )

        Dropdown(
            "Predmet",
            viewModel.selectedPredmet?.naziv ?: "",
            dostupniPredmeti.map { it.naziv },
            {
                viewModel.selectedPredmet =
                    dostupniPredmeti.find { p -> p.naziv == it }

                viewModel.selectedGrupa = null

                viewModel.ucitajGrupeZaPredmet()
            },
            "odabirPredmet"
        )

        Dropdown(
            "Grupa",
            viewModel.selectedGrupa?.naziv ?: "",
            dostupneGrupe.map { it.naziv },
            {
                viewModel.selectedGrupa =
                    dostupneGrupe.find { g -> g.naziv == it }
            },
            "odabirGrupa"
        )

        Button(
            onClick = {
                viewModel.upisi()
            },
            enabled =
                viewModel.selectedGodina.isNotEmpty() &&
                        viewModel.selectedPredmet != null &&
                        viewModel.selectedGrupa != null,
            modifier = Modifier.testTag("dodajPredmetDugme")
        ) {
            Text("Upiši me")
        }
    }

    viewModel.upisRezultat?.let { uspjeh ->
        AlertDialog(
            onDismissRequest = { viewModel.resetUpisRezultat() },
            title = {
                Text(if (uspjeh) "Upis uspješan" else "Upis neuspješan")
            },
            text = {
                Text(
                    if (uspjeh)
                        "Uspješno ste upisani u odabranu grupu."
                    else
                        "Upis nije uspio. Molimo pokušajte ponovo."
                )
            },
            confirmButton = {
                TextButton(onClick = { viewModel.resetUpisRezultat() }) {
                    Text("U redu")
                }
            }
        )
    }
}