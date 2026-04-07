package etf.ri.rma.rma26p19593.model
import java.time.LocalDateTime
import java.util.*;

object KvizStaticData {
    private val sviKvizovi = listOf(
        // Upisani predmet - svi statusi
        Kviz("Spirala 1", "RMA", LocalDateTime.now().minusDays(10), LocalDateTime.now().plusDays(5), LocalDateTime.now().minusDays(2), 60, "Grupa 1", 10f), // PLAVA
        Kviz("Spirala 2", "RMA", LocalDateTime.now().minusDays(1), LocalDateTime.now().plusDays(1), null, 60, "Grupa 1", null), // ZELENA
        Kviz("Spirala 3", "RMA", LocalDateTime.now().plusDays(10), LocalDateTime.now().plusDays(15), null, 60, "Grupa 1", null), // ZUTA
        Kviz("Prošli Kviz", "RMA", LocalDateTime.now().minusDays(20), LocalDateTime.now().minusDays(15), null, 60, "Grupa 1", null), // CRVENA
        // Neupisani predmeti
        Kviz("Uvodni Kviz", "TP", LocalDateTime.now().minusDays(5), LocalDateTime.now().plusDays(5), null, 45, "Grupa 2", null)
    )

    fun getReferentDate(): Date = Date() // Trenutno vrijeme sistema
    fun getAll(): List<Kviz> = sviKvizovi
    fun getUpisani(): List<Kviz> {
        val upisaniNazivi = PredmetStaticData.getUpisani().map { it.naziv }
        return sviKvizovi.filter { it.nazivPredmeta in upisaniNazivi }
    }
    fun getDone(): List<Kviz> = getUpisani().filter { it.datumRada != null }
    fun getFuture(): List<Kviz> = getUpisani().filter { it.getStatus(getReferentDate()) == StatusKviz.ZUTA }
    fun getNotTaken(): List<Kviz> = getUpisani().filter { it.getStatus(getReferentDate()) == StatusKviz.CRVENA }
}