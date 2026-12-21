package id.rosdie.puzzle.domain.model

/** Pembeku rentetan: token yang menjaga rentetan harian saat satu hari terlewat. */
object StreakFreeze {
    const val MAX_TOKENS = 3

    /** Token baru setelah rentetan mencapai kelipatan 7 hari. */
    fun tokensAfterStreakDay(tokens: Int, streakDays: Int): Int {
        val earned = if (streakDays > 0 && streakDays % 7 == 0) 1 else 0
        return minOf(MAX_TOKENS, tokens + earned)
    }

    /** Hasil hari terlewat: rentetan bertahan bila ada token. */
    fun applyMissedDay(tokens: Int, streakDays: Int): Pair<Int, Int> =
        if (tokens > 0) Pair(tokens - 1, streakDays) else Pair(0, 0)

    /** Benar bila rentetan masih hidup setelah [missedDays] hari terlewat beruntun. */
    fun survives(tokens: Int, missedDays: Int): Boolean = missedDays <= tokens
}
