package id.rosdie.puzzle.domain.model

/** Bonus rentetan: langkah produktif berurutan menaikkan pengali skor. */
object MoveStreakBonus {

    /** Pengali untuk rentetan [streak] langkah produktif. */
    fun multiplier(streak: Int): Int = when {
        streak < 3 -> 1
        streak < 6 -> 2
        streak < 10 -> 3
        else -> 5
    }

    /** Poin satu langkah produktif pada rentetan saat ini. */
    fun points(streak: Int, base: Int = 10): Int =
        if (base <= 0) 0 else base * multiplier(streak.coerceAtLeast(0))

    /** Rentetan baru setelah satu langkah. Langkah mundur memutus rentetan. */
    fun nextStreak(streak: Int, productive: Boolean): Int =
        if (productive) streak.coerceAtLeast(0) + 1 else 0

    /** Sisa langkah produktif untuk naik tingkat pengali, 0 bila sudah puncak. */
    fun toNextTier(streak: Int): Int = when {
        streak < 3 -> 3 - streak
        streak < 6 -> 6 - streak
        streak < 10 -> 10 - streak
        else -> 0
    }
}
