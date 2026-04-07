package etf.ri.rma.rma26p19593.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import etf.ri.rma.rma26p19593.model.Kviz
import etf.ri.rma.rma26p19593.model.KvizStaticData

class KlasaViewModel : ViewModel() {

    var selectedFilter by mutableStateOf("Svi moji kvizovi")
    var kvizovi by mutableStateOf(listOf<Kviz>())

    fun setFilter(filter: String) {
        selectedFilter = filter
        loadKvizovi()
    }

    fun loadKvizovi() {
        kvizovi = when(selectedFilter) {
            "Svi moji kvizovi" -> KvizStaticData.getUpisani()
            "Svi kvizovi" -> KvizStaticData.getAll()
            "Urađeni kvizovi" -> KvizStaticData.getDone()
            "Budući kvizovi" -> KvizStaticData.getFuture()
            "Prošli kvizovi" -> KvizStaticData.getNotTaken()
            else -> emptyList()
        }.sortedBy { it.datumPocetak }
    }
}