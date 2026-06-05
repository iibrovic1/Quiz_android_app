package ba.etf.rma26.projekat.data.repositories

import ba.etf.rma26.projekat.data.models.Kviz
import ba.etf.rma26.projekat.data.network.RetrofitInstance

object KvizRepository {

    suspend fun getAll(): List<Kviz> {
        return RetrofitInstance.api.getKvizovi()
    }

    suspend fun getById(id:Int): Kviz? {
        return try {
            RetrofitInstance.api.getKvizById(id)
        } catch (e: Exception) {
            null
        }
    }

    suspend fun getUpisani(): List<Kviz> {
        val hash = AccountRepository.getHash()
        return RetrofitInstance.api.getUpisaniKvizovi(hash)
    }
}