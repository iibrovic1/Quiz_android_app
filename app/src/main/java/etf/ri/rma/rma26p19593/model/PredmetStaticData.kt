package etf.ri.rma.rma26p19593.model

object PredmetStaticData {

    private var upisaniPredmeti = mutableListOf(
        Predmet("RMA", 2)
    )

    private val sviPredmeti = listOf(
        Predmet("RMA", 2),
        Predmet("DM", 2),
        Predmet("IM", 1),
        Predmet("RPR", 2)
    )

    fun getAll() = sviPredmeti

    fun getUpisani() = upisaniPredmeti

    fun upisiKorisnika(predmet: Predmet) {
        if (!upisaniPredmeti.contains(predmet)) {
            upisaniPredmeti.add(predmet)
        }
    }
}