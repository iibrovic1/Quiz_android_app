package etf.ri.rma.rma26p19593.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import etf.ri.rma.rma26p19593.model.Kviz
import etf.ri.rma.rma26p19593.model.KvizStaticData
import etf.ri.rma.rma26p19593.model.PredmetStaticData
import etf.ri.rma.rma26p19593.model.StatusKviz
import etf.ri.rma.rma26p19593.model.Grupa
import etf.ri.rma.rma26p19593.model.GrupaStaticData
import etf.ri.rma.rma26p19593.model.Predmet
class KlasaViewModel : ViewModel() {

    var selectedFilter by mutableStateOf("Svi moji kvizovi")
        private set

    var kvizovi by mutableStateOf(listOf<Kviz>())
        private set

    var selectedGodina by mutableStateOf("")
    var selectedPredmet by mutableStateOf<Predmet?>(null)
    var selectedGrupa by mutableStateOf<Grupa?>(null)

    fun setFilter(filter: String) {
        selectedFilter = filter
        loadKvizovi()
    }

    fun loadKvizovi() {
        kvizovi = when (selectedFilter) {
            "Svi moji kvizovi" -> KvizStaticData.getUpisani()
            "Svi kvizovi" -> KvizStaticData.getAll()
            "Urađeni kvizovi" -> KvizStaticData.getDone()
            "Budući kvizovi" -> KvizStaticData.getFuture()
            "Prošli kvizovi (neurađeni)" -> KvizStaticData.getNotTaken()
            else -> emptyList()
        }.sortedBy { it.datumPocetak }
    }

    fun upisi() {
        val predmet = selectedPredmet
        val grupa = selectedGrupa

        if (predmet != null && grupa != null) {
            PredmetStaticData.upisiKorisnika(predmet)
            GrupaStaticData.upisi(grupa)

            loadKvizovi()

            selectedPredmet = null
            selectedGrupa = null
        }
    }

    fun getStatus(kviz: Kviz): StatusKviz {
        return kviz.getStatus(KvizStaticData.getReferentDate())
    }
}