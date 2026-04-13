package etf.ri.rma.rma26p19593.model
import java.time.LocalDateTime
import java.time.ZoneId
import java.util.*;

object KvizStaticData {

    //trenutno vrijeme
    private val referentnoVrijeme = LocalDateTime.of(2025, 5, 1, 12, 0)

    fun getReferentDate(): LocalDateTime {
        return referentnoVrijeme
    }


    private val sviKvizovi = listOf(

     // RMA (UPISAN)

        Kviz("Spirala1", "RMA",
            referentnoVrijeme.minusDays(10),
            referentnoVrijeme.plusDays(5),
            referentnoVrijeme.minusDays(2),
            60, "Grupa 1", 10f), // PLAVA

        Kviz("Spirala2", "RMA",
            referentnoVrijeme.minusDays(1),
            referentnoVrijeme.plusDays(1),
            null,
            60, "Grupa 1", null), // ZELENA

        Kviz("Spirala3", "RMA",
            referentnoVrijeme.plusDays(5),
            referentnoVrijeme.plusDays(10),
            null,
            60, "Grupa 2", null), // ZUTA

        Kviz("Završni", "RMA",
            referentnoVrijeme.minusDays(10),
            referentnoVrijeme.minusDays(5),
            null,
            60, "Grupa 2", null), // CRVENA


        // DM (NEUPISAN)

        Kviz("DM-Kviz1", "DM",
            referentnoVrijeme.plusDays(2),
            referentnoVrijeme.plusDays(6),
            null,
            45, "Grupa 1", null),

        Kviz("DM-Kviz2", "DM",
            referentnoVrijeme.plusDays(3),
            referentnoVrijeme.plusDays(7),
            null,
            45, "Grupa 2", null),



        //IM (NEUPISAN)


        Kviz("IM-Kviz1", "IM",
            referentnoVrijeme.plusDays(1),
            referentnoVrijeme.plusDays(4),
            null,
            30, "Grupa 1", null),

        Kviz("IM-Kviz2", "IM",
            referentnoVrijeme.plusDays(6),
            referentnoVrijeme.plusDays(9),
            null,
            30, "Grupa 2", null),


        // RPR (NEUPISAN)

        Kviz("RPR-Kviz1", "RPR",
            referentnoVrijeme.plusDays(1),
            referentnoVrijeme.plusDays(4),
            null,
            30, "Grupa 1", null),

        Kviz("RPR-Kviz2", "RPR",
            referentnoVrijeme.minusDays(6),
            referentnoVrijeme.minusDays(5),
            null,
            30, "Grupa 2", null)

        )

    fun getAll(): List<Kviz> = sviKvizovi

    fun getUpisani(): List<Kviz> {
        val upisaneGrupe = GrupaStaticData.getUpisane()

        return sviKvizovi.filter { kviz ->
            upisaneGrupe.any {
                it.naziv == kviz.nazivGrupe &&
                        it.nazivPredmeta == kviz.nazivPredmeta
            }
        }
    }

    fun getDone(): List<Kviz> = getUpisani().filter { it.datumRada != null }

    fun getFuture(): List<Kviz> =
        getUpisani().filter { it.getStatus(getReferentDate()) == StatusKviz.ZUTA }

    fun getNotTaken(): List<Kviz> =
        getUpisani().filter { it.getStatus(getReferentDate()) == StatusKviz.CRVENA }
}