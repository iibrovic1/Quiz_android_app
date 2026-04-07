package etf.ri.rma.rma26p19593.model

object PredmetStaticData {
    private var upisaniPredmeti = mutableListOf(Predmet("RMA", 3))
    private val sviPredmeti = listOf(
        Predmet("RMA", 3), Predmet("TP", 1), Predmet("OR", 1), Predmet("LD", 2)
    )
    fun getAll() = sviPredmeti
    fun getUpisani() = upisaniPredmeti
    fun upisiKorisnika(predmet: Predmet) { if (!upisaniPredmeti.contains(predmet)) upisaniPredmeti.add(predmet) }
}