package etf.ri.rma.rma26p19593.model

import java.time.LocalDateTime
import java.util.Date

data class Kviz(
    val naziv: String,
    val nazivPredmeta: String,
    val datumPocetak: LocalDateTime,
    val datumKraj: LocalDateTime,
    val datumRada: LocalDateTime?,  //!null ako je kviz uradjen
    val trajanje: Int, //minute
    val nazivGrupe: String,
    val osvojeniBodovi: Float?
){

    //funkcija koja vraca status kviza na osnovu vremena trenutnog
    fun getStatus(referentnoVrijeme: LocalDateTime): StatusKviz {

        return when {
            datumRada != null -> StatusKviz.PLAVA
            referentnoVrijeme.isBefore(datumPocetak) -> StatusKviz.ZUTA
            referentnoVrijeme.isAfter(datumKraj) -> StatusKviz.CRVENA
            else -> StatusKviz.ZELENA
        }
    }
}