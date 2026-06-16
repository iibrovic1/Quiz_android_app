package ba.etf.rma26.projekat.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ba.etf.rma26.projekat.data.models.Grupa
import ba.etf.rma26.projekat.data.models.Kviz
import ba.etf.rma26.projekat.data.models.Predmet
import ba.etf.rma26.projekat.data.repositories.AccountRepository
import ba.etf.rma26.projekat.data.repositories.KvizRepository
import ba.etf.rma26.projekat.data.repositories.PredmetIGrupaRepository
import kotlinx.coroutines.launch
import ba.etf.rma26.projekat.data.models.StatusKviz
import ba.etf.rma26.projekat.data.models.Pitanje
import ba.etf.rma26.projekat.data.repositories.PitanjeKvizRepository
import ba.etf.rma26.projekat.data.models.KvizTaken
import ba.etf.rma26.projekat.data.repositories.TakeKvizRepository
import ba.etf.rma26.projekat.data.repositories.OdgovorRepository
import java.time.LocalDate


class KlasaViewModel : ViewModel() {

    var pocetiKvizovi by mutableStateOf<List<KvizTaken>>(emptyList())

    var trenutniKvizTaken by mutableStateOf<KvizTaken?>(null)

    var pitanja by mutableStateOf<List<Pitanje>>(emptyList())

    var rezultat by mutableStateOf<Int?>(null)

    var upisRezultat by mutableStateOf<Boolean?>(null)

    var selectedFilter by mutableStateOf("Svi moji kvizovi")

    var kvizovi by mutableStateOf<List<Kviz>>(emptyList())

    var predmeti by mutableStateOf<List<Predmet>>(emptyList())

    var grupe by mutableStateOf<List<Grupa>>(emptyList())

    var selectedGodina by mutableStateOf("")

    var selectedPredmet by mutableStateOf<Predmet?>(null)

    var selectedGrupa by mutableStateOf<Grupa?>(null)

    init {

        
        viewModelScope.launch {

            AccountRepository.hashFlow.collect { hash ->

                if (hash.isNotBlank()) {

                    predmeti =
                        PredmetIGrupaRepository.getPredmeti()

                    loadKvizovi()
                }
            }
        }
    }

    fun zapocniKviz(idKviza: Int) {

        viewModelScope.launch {

            trenutniKvizTaken =
                TakeKvizRepository
                    .zapocniKviz(idKviza)
        }
    }
    fun setFilter(filter: String) {
        selectedFilter = filter
        loadKvizovi()
    }

    fun loadKvizovi() {

        viewModelScope.launch {

            try {

                val sviKvizovi =
                    KvizRepository.getAll()

                val upisaniKvizovi =
                    KvizRepository.getUpisani()

                kvizovi = when (selectedFilter) {

                    "Svi kvizovi" ->
                        sviKvizovi

                    "Svi moji kvizovi" ->
                        upisaniKvizovi

                    "Urađeni kvizovi" ->
                        upisaniKvizovi.filter {
                            getStatus(it) == StatusKviz.URADJEN
                        }

                    "Budući kvizovi" ->
                        upisaniKvizovi.filter {
                            getStatus(it) == StatusKviz.BUDUCI
                        }

                    "Prošli kvizovi (neurađeni)" ->
                        upisaniKvizovi.filter {
                            getStatus(it) == StatusKviz.PROPUSTEN
                        }

                    else ->
                        upisaniKvizovi
                }.sortedBy {
                    it.datumPocetka
                }

            } catch (e: Exception) {
                kvizovi = emptyList()
            }
        }
    }

    fun ucitajGrupeZaPredmet() {

        val predmet = selectedPredmet ?: return

        viewModelScope.launch {

            try {

                grupe =
                    PredmetIGrupaRepository
                        .getGrupeZaPredmet(predmet.id)

            } catch (e: Exception) {
                grupe = emptyList()
            }
        }
    }

    fun upisi() {

        val grupa = selectedGrupa ?: return

        viewModelScope.launch {

            try {

                val uspjeh = PredmetIGrupaRepository
                    .upisiUGrupu(grupa.id)

                upisRezultat = uspjeh

                if (uspjeh) {
                    loadKvizovi()
                    selectedPredmet = null
                    selectedGrupa = null
                }

            } catch (_: Exception) {
                upisRezultat = false
            }
        }
    }

    fun resetUpisRezultat() {
        upisRezultat = null
    }

    fun getStatus(kviz: Kviz): StatusKviz {

        val danas = LocalDate.now()

        val pocetak =
            LocalDate.parse(
                kviz.datumPocetka.substringBefore("T")
            )

        val kraj =
            LocalDate.parse(
                kviz.datumKraj.substringBefore("T")
            )

        val kvizTaken =
            trenutniKvizTaken?.idKviza == kviz.id

        return when {

            kvizTaken ->
                StatusKviz.URADJEN

            danas.isBefore(pocetak) ->
                StatusKviz.BUDUCI

            danas.isAfter(kraj) ->
                StatusKviz.PROPUSTEN

            else ->
                StatusKviz.AKTIVAN
        }
    }

    fun ucitajPitanja(idKviza: Int) {

        viewModelScope.launch {

            pitanja =
                PitanjeKvizRepository
                    .getPitanja(idKviza)
        }
    }

    fun posaljiOdgovor(
        idPitanje: Int,
        odgovor: Int
    ) {

        val kvizTaken = trenutniKvizTaken ?: return

        viewModelScope.launch {

            rezultat =
                OdgovorRepository
                    .postaviOdgovorKviz(
                        kvizTaken.id,
                        idPitanje,
                        odgovor
                    )
        }
    }
}