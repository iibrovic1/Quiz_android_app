package ba.etf.rma26.projekat.data.repositories

import ba.etf.rma26.projekat.data.models.KvizTaken
import ba.etf.rma26.projekat.data.network.RetrofitInstance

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
        return try {
            RetrofitInstance.api.getPocetiKvizovi(
                AccountRepository.getHash()
            )
        } catch (e: Exception) {
            emptyList()
        }
    }
}