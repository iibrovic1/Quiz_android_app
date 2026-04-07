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

       //morala pretvorit u localdatetime jer je u postavci definisano da
        //getReferentDate() vraca Date, a ovako mi lakse poredit sa isBefore, isAfter
        //koji je za localDate

        val ref = java.time.LocalDateTime.ofInstant(referentnoVrijeme.toInstant(), java.time.ZoneId.systemDefault())

        return when {
            datumRada != null -> StatusKviz.PLAVA
            ref.isBefore(datumPocetak) -> StatusKviz.ZUTA
            ref.isAfter(datumKraj) -> StatusKviz.CRVENA
            else -> StatusKviz.ZELENA
        }
    }
}