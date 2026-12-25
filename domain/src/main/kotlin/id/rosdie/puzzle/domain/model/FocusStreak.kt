package id.rosdie.puzzle.domain.model

/** Rangkaian fokus: gerakan benar berturut-turut. */
object FocusStreak {

    /** Rangkaian benar terakhir. True berarti gerakan benar. */
    fun currentStreak(results: List<Boolean>): Int {
        var count = 0
        for (result in results.asReversed()) {
            if (!result) break
            count++
        }
        return count
    }

    /** Rangkaian benar terpanjang. */
    fun bestStreak(results: List<Boolean>): Int {
        var best = 0
        var run = 0
        for (result in results) {
            run = if (result) run + 1 else 0
            if (run > best) best = run
        }
        return best
    }

    /** Bonus poin dari rangkaian sekarang. */
    fun streakBonus(results: List<Boolean>): Int =
        currentStreak(results) * 10
}
