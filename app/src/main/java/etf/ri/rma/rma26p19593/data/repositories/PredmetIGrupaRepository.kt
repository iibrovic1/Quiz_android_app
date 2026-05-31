package etf.ri.rma.rma26p19593.data.repositories

import etf.ri.rma.rma26p19593.data.models.Grupa
import etf.ri.rma.rma26p19593.data.models.Predmet
import etf.ri.rma.rma26p19593.data.network.RetrofitInstance

object PredmetIGrupaRepository {

    suspend fun getPredmeti(): List<Predmet> {
        return RetrofitInstance.api.getPredmeti()
    }

    suspend fun getGrupe(): List<Grupa> {
        return RetrofitInstance.api.getGrupe()
    }

    suspend fun getGrupeZaPredmet(idPredmeta: Int): List<Grupa> {
        return RetrofitInstance.api.getGrupeZaPredmet(idPredmeta)
    }

    suspend fun upisiUGrupu(idGrupa: Int): Boolean {
        val hash = AccountRepository.getHash()
        return RetrofitInstance.api.upisiUGrupu(hash, idGrupa)
    }

    suspend fun getUpisaneGrupe(): List<Grupa> {
        val hash = AccountRepository.getHash()
        return RetrofitInstance.api.getUpisaneGrupe(hash)
    }
}