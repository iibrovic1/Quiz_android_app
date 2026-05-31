package etf.ri.rma.rma26p19593.data.repositories

import etf.ri.rma.rma26p19593.data.models.Odgovor
import etf.ri.rma.rma26p19593.data.models.OdgovorRequest
import etf.ri.rma.rma26p19593.data.network.RetrofitInstance

object OdgovorRepository {

    suspend fun getOdgovoriKviz(idKviza: Int): List<Odgovor> {

        val hash = AccountRepository.getHash()

        return RetrofitInstance.api.getOdgovori(
            hash,
            idKviza
        )
    }

    suspend fun postaviOdgovorKviz(
        idKvizTaken: Int,
        idPitanje: Int,
        odgovor: Int
    ): Int {

        val hash = AccountRepository.getHash()

        return RetrofitInstance.api.postaviOdgovor(
            hash,
            idKvizTaken,
            OdgovorRequest(
                idPitanje,
                odgovor
            )
        )
    }
}