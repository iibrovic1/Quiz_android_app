package etf.ri.rma.rma26p19593.model


object GrupaStaticData {
    fun getGrupaFromPredmet(nazivPredmeta: String): List<Grupa> {

        return listOf(
            Grupa("Grupa 1", nazivPredmeta),
            Grupa("Grupa 2", nazivPredmeta),
            Grupa("Grupa 3", nazivPredmeta)
        )
    }
}