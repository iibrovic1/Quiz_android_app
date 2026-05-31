package etf.ri.rma.rma26p19593.data.models

data class Kviz(
    val id: Int,
    val naziv: String,
    val idPredmeta: Int,
    val idGrupe: Int,
    val datumPocetka: String,
    val datumKraj: String,
    val trajanje: Int,
    val nazivPredmeta: String?,
    val nazivGrupe: String?
)
