package etf.ri.rma.rma26p19593.model


object GrupaStaticData {

    //lista grupa za svaki predmet
    private val sveGrupe = listOf(
        // RMA
        Grupa("Grupa 1", "RMA"),
        Grupa("Grupa 2", "RMA"),

        // DM
        Grupa("Grupa 1", "DM"),
        Grupa("Grupa 2", "DM"),
        Grupa("Grupa 3", "DM"),

        // IM
        Grupa("Grupa 1", "IM"),
        Grupa("Grupa 2", "IM")
    )

    //funkcija koja na osnovu naziva predmeta vraca listu grupa za taj predmet
    fun getGrupaFromPredmet(nazivPredmeta: String): List<Grupa> {
        return sveGrupe.filter { it.nazivPredmeta == nazivPredmeta }
    }
}