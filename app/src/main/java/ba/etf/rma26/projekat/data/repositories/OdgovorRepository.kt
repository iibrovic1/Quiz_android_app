package ba.etf.rma26.projekat.data.repositories

import ba.etf.rma26.projekat.data.models.Odgovor
import ba.etf.rma26.projekat.data.models.OdgovorRequest
import ba.etf.rma26.projekat.data.network.RetrofitInstance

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