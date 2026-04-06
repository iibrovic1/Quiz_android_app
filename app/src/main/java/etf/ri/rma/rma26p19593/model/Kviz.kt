package etf.ri.rma.rma26p19593.model

import java.time.LocalDateTime
import java.util.Date

data class Kviz(
    val naziv: String,
    val nazivPredmeta: String,
    val datumPocetak: LocalDateTime,
    val datumKraj: LocalDateTime,
    val datumRada: LocalDateTime?,
    val trajanje: Int,
    val nazivGrupe: String,
    val osvojeniBodovi: Float?
){

    fun getStatus(referentnoVrijeme: Date): StatusKviz {
        return when {
            datumRada != null -> StatusKviz.PLAVA
            referentnoVrijeme.before(datumPocetak) -> StatusKviz.ZUTA
            referentnoVrijeme.after(datumKraj) -> StatusKviz.CRVENA
            else -> StatusKviz.ZELENA
        }
    }
}