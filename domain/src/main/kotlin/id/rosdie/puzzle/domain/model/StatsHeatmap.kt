package id.rosdie.puzzle.domain.model

/**
 * Peta panas aktivitas 30 hari: intensitas tiap hari dari jumlah permainan hari itu.
 * Level 0 = tidak bermain, level 4 = hari tersibuk dalam rentang.
 */
object StatsHeatmap {
    const val MAX_LEVEL = 4

    /** Level intensitas 0..4 untuk tiap hari, urutan sama dengan masukan. */
    fun levels(gamesPerDay: List<Int>): List<Int> {
        val max = gamesPerDay.maxOrNull() ?: 0
        if (max <= 0) return gamesPerDay.map { 0 }
        return gamesPerDay.map { games ->
            when {
                games <= 0 -> 0
                games >= max -> MAX_LEVEL
                else -> (1 + games * 3 / max).coerceIn(1, MAX_LEVEL - 1)
            }
        }
    }

    /** Jumlah hari dengan minimal satu permainan. */
    fun activeDays(gamesPerDay: List<Int>): Int = gamesPerDay.count { it > 0 }

    /** Total permainan dalam rentang. */
    fun totalGames(gamesPerDay: List<Int>): Int = gamesPerDay.sum()

    /** Jumlah permainan terbanyak dalam satu hari. */
    fun bestDayGames(gamesPerDay: List<Int>): Int = gamesPerDay.maxOrNull() ?: 0

    /** Rentetan hari aktif berurutan yang berakhir di hari terakhir rentang. */
    fun trailingActiveRun(gamesPerDay: List<Int>): Int {
        var run = 0
        for (i in gamesPerDay.lastIndex downTo 0) {
            if (gamesPerDay[i] > 0) run++ else break
        }
        return run
    }
}
