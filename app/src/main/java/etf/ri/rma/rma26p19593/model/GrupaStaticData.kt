package etf.ri.rma.rma26p19593.model

//podaci o svim grupama po predmetu
object GrupaStaticData {

    private val sveGrupe = listOf(
        // RMA
        Grupa("Grupa 1", "RMA"),
        Grupa("Grupa 2", "RMA"),

        // DM
        Grupa("Grupa 1", "DM"),
        Grupa("Grupa 2", "DM"),


        // IM
        Grupa("Grupa 1", "IM"),
        Grupa("Grupa 2", "IM"),

        //RPR
        Grupa("Grupa 1", "RPR"),
        Grupa("Grupa 2", "RPR"),
    )


    //gdje je upisan na pocetku
    private val upisaneGrupe = mutableListOf(
        Grupa("Grupa 1", "RMA"),
        Grupa("Grupa 2", "RMA")
    )
    fun getUpisane(): List<Grupa> = upisaneGrupe
    fun upisi(grupa: Grupa) {
        if (!upisaneGrupe.contains(grupa)) {
            upisaneGrupe.add(grupa)
        }
    }
    fun getGrupaFromPredmet(nazivPredmeta: String): List<Grupa> {
        return sveGrupe.filter { it.nazivPredmeta == nazivPredmeta }
    }
}