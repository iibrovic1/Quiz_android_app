package ba.etf.rma26.projekat.data.models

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
