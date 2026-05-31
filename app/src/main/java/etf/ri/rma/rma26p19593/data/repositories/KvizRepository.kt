package etf.ri.rma.rma26p19593.data.repositories

import etf.ri.rma.rma26p19593.data.models.Kviz
import etf.ri.rma.rma26p19593.data.network.RetrofitInstance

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