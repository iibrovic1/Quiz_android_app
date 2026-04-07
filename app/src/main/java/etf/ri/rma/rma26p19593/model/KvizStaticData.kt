package etf.ri.rma.rma26p19593.model
import java.time.LocalDateTime
import java.time.ZoneId
import java.util.*;

object KvizStaticData {

    //trenutno vrijeme
    private val referentnoVrijeme = LocalDateTime.of(2025, 5, 1, 12, 0)

    fun getReferentDate(): Date {
        return Date.from(
            referentnoVrijeme.atZone(ZoneId.systemDefault()).toInstant()
        )
    }

    //lista -svi kvizovi u sistemu, vec upisan/neupisan pri pokretanju
    private val sviKvizovi = listOf(

     // RMA (UPISAN)

        Kviz("Spirala 1", "RMA",
            referentnoVrijeme.minusDays(10),
            referentnoVrijeme.plusDays(5),
            referentnoVrijeme.minusDays(2),
            60, "Grupa 1", 10f), // PLAVA

        Kviz("Spirala 2", "RMA",
            referentnoVrijeme.minusDays(1),
            referentnoVrijeme.plusDays(1),
            null,
            60, "Grupa 1", null), // ZELENA

        Kviz("Spirala 3", "RMA",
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

        Kviz("DM Kviz 1", "DM",
            referentnoVrijeme.plusDays(2),
            referentnoVrijeme.plusDays(6),
            null,
            45, "Grupa 1", null),

        Kviz("DM Kviz 2", "DM",
            referentnoVrijeme.plusDays(3),
            referentnoVrijeme.plusDays(7),
            null,
            45, "Grupa 2", null),



        //IM (NEUPISAN)


        Kviz("IM Kviz 1", "IM",
            referentnoVrijeme.plusDays(1),
            referentnoVrijeme.plusDays(4),
            null,
            30, "Grupa 1", null),

        Kviz("IM Kviz 2", "IM",
            referentnoVrijeme.plusDays(6),
            referentnoVrijeme.plusDays(9),
            null,
            30, "Grupa 2", null),


        // RPR (NEUPISAN)

        Kviz("RPR Kviz 1", "RPR",
            referentnoVrijeme.plusDays(1),
            referentnoVrijeme.plusDays(4),
            null,
            30, "Grupa 1", null),

        Kviz("RPR Kviz 2", "RPR",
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