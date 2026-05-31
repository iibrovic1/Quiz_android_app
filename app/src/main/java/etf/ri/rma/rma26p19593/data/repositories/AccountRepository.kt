package etf.ri.rma.rma26p19593.data.repositories

object AccountRepository {

    private var hash = ""

    suspend fun postaviHash(acHash:String): Boolean {

        if(acHash.isBlank()) return false

        hash = acHash
        return true
    }

    suspend fun getHash(): String {
        return hash
    }
}