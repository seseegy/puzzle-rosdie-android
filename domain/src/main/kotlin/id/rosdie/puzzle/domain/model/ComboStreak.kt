package id.rosdie.puzzle.domain.model

/** Kombo: gerakan beruntun yang menaikkan jumlah tile benar memberi pengali skor. */
object ComboStreak {

    /** Pengali untuk rentetan [streak] gerakan bagus beruntun. */
    fun multiplier(streak: Int): Int = when {
        streak <= 0 -> 1
        streak < 3 -> 1
        streak < 5 -> 2
        streak < 8 -> 3
        else -> 5
    }

    /** Rentetan baru setelah satu gerakan. [gainedHome] benar bila gerakan menambah tile benar. */
    fun nextStreak(current: Int, gainedHome: Boolean): Int =
        if (gainedHome) current + 1 else 0

    /** Skor gerakan dengan pengali kombo. */
    fun moveScore(basePoints: Int, streak: Int): Int = basePoints * multiplier(streak)

    /** Rentetan terpanjang dari urutan hasil gerakan. */
    fun longestStreak(results: List<Boolean>): Int {
        var best = 0
        var run = 0
        for (r in results) {
            run = if (r) run + 1 else 0
            if (run > best) best = run
        }
        return best
    }
}
