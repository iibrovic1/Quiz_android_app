package etf.ri.rma.rma26p19593.model

import java.time.LocalDateTime

data class Kviz(
    var naziv: String,
    var nazivPredmeta: String,
    var datumPocetak: LocalDateTime,
    var datumKraj: LocalDateTime,
    var datumRada: LocalDateTime?,
    var trajanje: Int,
    var nazivGrupe: String,
    var osvojeniBodovi: Float?
){



}