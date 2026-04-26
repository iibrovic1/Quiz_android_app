package etf.ri.rma.rma26p19593.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import etf.ri.rma.rma26p19593.data.GrupaStaticData
import etf.ri.rma.rma26p19593.data.PredmetStaticData
import etf.ri.rma.rma26p19593.viewmodel.KlasaViewModel

@Composable
fun UpisNaPredmet(viewModel: KlasaViewModel) {

    val godine = listOf("1", "2", "3", "4", "5")

    val dostupniPredmeti = PredmetStaticData.getAll().filter {
        it.godina.toString() == viewModel.selectedGodina &&
                it !in PredmetStaticData.getUpisani()
    }

    val dostupneGrupe = viewModel.selectedPredmet?.let {
        GrupaStaticData.getGrupaFromPredmet(it.naziv)
    } ?: emptyList()

    Column(modifier = Modifier.padding(16.dp)) {

        //u Dropdown.kt je implementirano kao ExposedDropdownMenuBox
        //da ne ponavljam velik kod svaki put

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
            onClick = { viewModel.upisi() },
            enabled = viewModel.selectedGodina.isNotEmpty()
                    && viewModel.selectedPredmet != null
                    && viewModel.selectedGrupa != null,
            modifier = Modifier.testTag("dodajPredmetDugme")
        ) {
            Text("Upiši me")
        }
    }
}