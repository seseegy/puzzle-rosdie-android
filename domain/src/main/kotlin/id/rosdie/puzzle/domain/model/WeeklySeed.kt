package id.rosdie.puzzle.domain.model

/** Benih mingguan: benih tetap dari nomor tahun dan minggu. */
object WeeklySeed {

    /** Benih dari tahun dan minggu, selalu positif. */
    fun seed(year: Int, week: Int): Int {
        val raw = year * 100 + week.coerceIn(1, 53)
        return (raw * 7919) % 100000
    }

    /** Kode benih 5 digit untuk dibagikan. */
    fun code(year: Int, week: Int): String =
        seed(year, week).toString().padStart(5, '0')

    /** Benar bila dua tanggal di minggu yang sama. */
    fun sameWeek(yearA: Int, weekA: Int, yearB: Int, weekB: Int): Boolean =
        yearA == yearB && weekA == weekB
}
