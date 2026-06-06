package ba.etf.rma26.projekat.data.repositories

import ba.etf.rma26.projekat.data.models.Grupa
import ba.etf.rma26.projekat.data.models.Predmet
import ba.etf.rma26.projekat.data.network.RetrofitInstance

object PredmetIGrupaRepository {

    suspend fun getPredmeti(): List<Predmet> {
        return RetrofitInstance.api.getPredmeti()
    }

    suspend fun getGrupe(): List<Grupa> {
        return RetrofitInstance.api.getGrupe()
    }

    suspend fun getGrupeZaPredmet(idPredmeta:Int): List<Grupa> {
        return try {
            RetrofitInstance.api.getGrupeZaPredmet(idPredmeta)
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun upisiUGrupu(idGrupa:Int): Boolean {
        return try {
            RetrofitInstance.api.upisiUGrupu(
                AccountRepository.getHash(),
                idGrupa
            )
            true
        } catch (e: Exception) {
            false
        }
    }
    suspend fun getUpisaneGrupe(): List<Grupa> {
        val hash = AccountRepository.getHash()
        return RetrofitInstance.api.getUpisaneGrupe(hash)
    }
}