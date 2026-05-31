package etf.ri.rma.rma26p19593.data.repositories

import etf.ri.rma.rma26p19593.data.models.KvizTaken
import etf.ri.rma.rma26p19593.data.network.RetrofitInstance

object TakeKvizRepository {

    suspend fun zapocniKviz(idKviza: Int): KvizTaken? {

        val hash = AccountRepository.getHash()

        return try {
            RetrofitInstance.api.zapocniKviz(hash, idKviza)
        } catch (e: Exception) {
            null
        }
    }

    suspend fun getPocetiKvizovi(): List<KvizTaken>? {

        val hash = AccountRepository.getHash()

        return RetrofitInstance.api.getPocetiKvizovi(hash)
    }
}