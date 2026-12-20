package id.rosdie.puzzle.domain.model

/**
 * Tantangan Mingguan: satu papan bersama untuk semua pemain dalam satu minggu
 * (Senin sampai Minggu). Seed dan ukuran papan diturunkan dari kunci minggu,
 * dan rekor pribadi minggu berjalan disimpan di Pengaturan.
 */
object WeeklyChallenge {
    private const val WEEK_SALT = 0x5745454BL

    /** Kunci minggu: epoch day hari Senin pada minggu yang memuat [todayKey]. */
    fun weekKey(todayKey: Int): Int {
        val epochDay = DailyArchive.daysFromCivil(todayKey / 10_000, todayKey / 100 % 100, todayKey % 100)
        val mondayFirst = Math.floorMod(epochDay + 3, 7)
        return epochDay - mondayFirst
    }

    /** Seed papan untuk minggu [weekKey]. */
    fun seedForWeek(weekKey: Int): Long =
        (weekKey.toLong() xor WEEK_SALT) * -7046029254386353131L

    /** Ukuran papan minggu ini: berputar 4, 5, 3 tiap minggu. */
    fun sizeForWeek(weekKey: Int): Int = when (Math.floorMod(weekKey / 7, 3)) {
        0 -> 4
        1 -> 5
        else -> 3
    }

    /** Benar bila [bestWeekKey] adalah minggu yang memuat [todayKey]. */
    fun isCurrentWeek(bestWeekKey: Int, todayKey: Int): Boolean = bestWeekKey == weekKey(todayKey)

    /** Rekor langkah baru: hasil pertama selalu menjadi rekor. */
    fun improvedBest(currentBest: Int, moves: Int): Int =
        if (currentBest <= 0) moves else minOf(currentBest, moves)
}
