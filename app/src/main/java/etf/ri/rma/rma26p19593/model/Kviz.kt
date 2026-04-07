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
    fun getStatus(referentnoVrijeme: Date): StatusKviz {

       //morala pretvorit u localdatetime jer je u postavci definisano da
        //getReferentDate() vraca Date, a ovako mi lakse poredit sa isBefore, isAfter koji su za localDate

        //predstavlja to trenutno vrijeme
        val ref = java.time.LocalDateTime.ofInstant(referentnoVrijeme.toInstant(), java.time.ZoneId.systemDefault())

        return when {
            datumRada != null -> StatusKviz.PLAVA
            ref.isBefore(datumPocetak) -> StatusKviz.ZUTA
            ref.isAfter(datumKraj) -> StatusKviz.CRVENA
            else -> StatusKviz.ZELENA
        }
    }
}