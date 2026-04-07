package etf.ri.rma.rma26p19593.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import etf.ri.rma.rma26p19593.viewmodel.KlasaViewModel
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import etf.ri.rma.rma26p19593.model.*


@Composable
fun KvizScreen(viewModel: KlasaViewModel) {
    Column(modifier = Modifier.fillMaxSize()) {
        // Dio za Zadatak 2
        UpisNaPredmet(onUpis = { viewModel.loadKvizovi() })

        HorizontalDivider()

        // Dio za Zadatak 1
        FilterDropdown(
            selected = viewModel.selectedFilter,
            onSelectedChange = { viewModel.setFilter(it) }
        )

        KvizList(kvizovi = viewModel.kvizovi)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpisNaPredmet(onUpis: () -> Unit) {
    // 1. Odabir godine (1-5) - rememberSaveable prema postavci [cite: 66]
    var selectedGodina by rememberSaveable { mutableStateOf("") }
    var expandedGodina by remember { mutableStateOf(false) }

    // 2. Odabir predmeta (samo oni na koje korisnik nije upisan za tu godinu)
    var selectedPredmet by remember { mutableStateOf<Predmet?>(null) }
    var expandedPredmet by remember { mutableStateOf(false) }

    // 3. Odabir grupe (dostupne za odabrani predmet) [cite: 68]
    var selectedGrupa by remember { mutableStateOf<Grupa?>(null) }
    var expandedGrupa by remember { mutableStateOf(false) }

    val godine = listOf("1", "2", "3", "4", "5")

    // Filtriranje predmeta: Svi predmeti za odabranu godinu na koje korisnik NIJE upisan
    val upisaniNazivi = PredmetStaticData.getUpisani().map { it.naziv }
    val dostupniPredmeti = PredmetStaticData.getAll().filter {
        it.godina.toString() == selectedGodina && it.naziv !in upisaniNazivi
    }

    // Dobavljanje grupa za selektovani predmet
    val dostupneGrupe = selectedPredmet?.let {
        GrupaStaticData.getGrupaFromPredmet(it.naziv)
    } ?: emptyList()

    Column(modifier = Modifier.padding(16.dp).fillMaxWidth()) {

        // --- Dropdown za Godinu ---
        ExposedDropdownMenuBox(
            expanded = expandedGodina,
            onExpandedChange = { expandedGodina = !expandedGodina }
        ) {
            TextField(
                value = selectedGodina,
                onValueChange = {},
                readOnly = true,
                label = { Text("Odabir godina") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expandedGodina) },
                modifier = Modifier.menuAnchor().fillMaxWidth().testTag("odabirGodina")
            )
            ExposedDropdownMenu(expanded = expandedGodina, onDismissRequest = { expandedGodina = false }) {
                godine.forEach { g ->
                    DropdownMenuItem(
                        text = { Text(g) },
                        onClick = {
                            selectedGodina = g
                            selectedPredmet = null // Resetuj niže nivoe
                            selectedGrupa = null
                            expandedGodina = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // --- Dropdown za Predmet ---
        ExposedDropdownMenuBox(
            expanded = expandedPredmet,
            onExpandedChange = { if (selectedGodina.isNotEmpty()) expandedPredmet = !expandedPredmet }
        ) {
            TextField(
                value = selectedPredmet?.naziv ?: "",
                onValueChange = {},
                readOnly = true,
                label = { Text("Odabir predmet") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expandedPredmet) },
                modifier = Modifier.menuAnchor().fillMaxWidth().testTag("odabirPredmet")
            )
            ExposedDropdownMenu(expanded = expandedPredmet, onDismissRequest = { expandedPredmet = false }) {
                dostupniPredmeti.forEach { p ->
                    DropdownMenuItem(
                        text = { Text(p.naziv) },
                        onClick = {
                            selectedPredmet = p
                            selectedGrupa = null
                            expandedPredmet = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // --- Dropdown za Grupu ---
        ExposedDropdownMenuBox(
            expanded = expandedGrupa,
            onExpandedChange = { if (selectedPredmet != null) expandedGrupa = !expandedGrupa }
        ) {
            TextField(
                value = selectedGrupa?.naziv ?: "",
                onValueChange = {},
                readOnly = true,
                label = { Text("Odabir grupa") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expandedGrupa) },
                modifier = Modifier.menuAnchor().fillMaxWidth().testTag("odabirGrupa")
            )
            ExposedDropdownMenu(expanded = expandedGrupa, onDismissRequest = { expandedGrupa = false }) {
                dostupneGrupe.forEach { gr ->
                    DropdownMenuItem(
                        text = { Text(gr.naziv) },
                        onClick = {
                            selectedGrupa = gr
                            expandedGrupa = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- Dugme za upis ---
        Button(
            onClick = {
                selectedPredmet?.let {
                    PredmetStaticData.upisiKorisnika(it)
                    onUpis() // Osvježi listu u ViewModelu [cite: 70]
                    // Opcionalno: Resetuj polja nakon upisa
                    selectedPredmet = null
                    selectedGrupa = null
                }
            },
            // Dugme je omogućeno tek kada su sve tri vrijednosti odabrane [cite: 69]
            enabled = selectedGodina.isNotEmpty() && selectedPredmet != null && selectedGrupa != null,
            modifier = Modifier.fillMaxWidth().testTag("dodajPredmetDugme")
        ) {
            Text("Upiši me")
        }
    }
}