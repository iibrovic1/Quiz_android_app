package etf.ri.rma.rma26p19593.data.repositories

import etf.ri.rma.rma26p19593.data.models.Pitanje
import etf.ri.rma.rma26p19593.data.network.RetrofitInstance

object PitanjeKvizRepository {

    suspend fun getPitanja(idKviza: Int): List<Pitanje> {
        return RetrofitInstance.api.getPitanja(idKviza)
    }
}