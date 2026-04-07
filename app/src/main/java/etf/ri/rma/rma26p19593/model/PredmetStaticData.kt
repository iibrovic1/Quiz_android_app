package etf.ri.rma.rma26p19593.model

object PredmetStaticData {

    private var upisaniPredmeti = mutableListOf(
        Predmet("RMA", 3)
    )

    private val sviPredmeti = listOf(
        Predmet("RMA", 3),
        Predmet("DM", 2),
        Predmet("IM", 1)
    )

    fun getAll() = sviPredmeti

    fun getUpisani() = upisaniPredmeti

    fun upisiKorisnika(predmet: Predmet) {
        if (!upisaniPredmeti.contains(predmet)) {
            upisaniPredmeti.add(predmet)
        }
    }
}