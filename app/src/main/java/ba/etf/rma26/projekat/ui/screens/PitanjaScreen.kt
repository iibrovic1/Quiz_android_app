package ba.etf.rma26.projekat.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ba.etf.rma26.projekat.R
import ba.etf.rma26.projekat.viewmodel.KlasaViewModel

@Composable
fun PitanjaScreen(
    idKviza: Int,
    viewModel: KlasaViewModel
) {

    LaunchedEffect(idKviza) {

        viewModel.zapocniKviz(idKviza)

        viewModel.ucitajPitanja(idKviza)
    }

    LazyColumn {

        items(viewModel.pitanja) { pitanje ->

            var odabraniOdgovor by remember {
                mutableStateOf(-1)
            }

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = pitanje.tekstPitanja
                )

                pitanje.opcije.forEachIndexed { index, opcija ->

                    RadioButton(
                        selected = odabraniOdgovor == index,
                        onClick = {
                            odabraniOdgovor = index
                        }
                    )

                    Text(opcija)
                }

                Button(
                    onClick = {

                        if (odabraniOdgovor != -1) {

                            viewModel.posaljiOdgovor(
                                pitanje.id,
                                odabraniOdgovor
                            )
                        }
                    }
                ) {
                    Text(stringResource(R.string.posalji_odgovor))
                }
            }
        }

        item {

            viewModel.rezultat?.let {

                Text(
                    text = stringResource(R.string.rezultat, it),
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}