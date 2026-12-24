package id.rosdie.puzzle.domain.model

/** Acara akhir pekan: bonus poin dobel pada akhir pekan. */
object WeekendEvent {

    /** Hari dalam seminggu dari [epochDay]: 0 Senin sampai 6 Minggu. */
    fun dayOfWeek(epochDay: Long): Int =
        (((epochDay + 3) % 7) + 7).toInt() % 7

    /** Benar bila hari itu Sabtu atau Minggu. */
    fun isWeekend(epochDay: Long): Boolean = dayOfWeek(epochDay) >= 5

    /** Poin akhir dengan bonus akhir pekan. */
    fun points(base: Int, epochDay: Long): Int =
        if (isWeekend(epochDay)) base * 2 else base
}
