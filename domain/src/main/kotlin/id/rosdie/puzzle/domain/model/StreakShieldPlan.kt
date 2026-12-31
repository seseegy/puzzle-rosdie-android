package id.rosdie.puzzle.domain.model

/** Perisai rentetan: perisai dari rentetan panjang. */
object StreakShieldPlan {
    fun shields(streakDays: Int): Int = (streakDays.coerceAtLeast(0) / 7).coerceAtMost(3)
    fun canShield(streakDays: Int, used: Int): Boolean = used < shields(streakDays)
    fun label(streakDays: Int): String = if (shields(streakDays) > 0) "SHIELDED" else "NONE"
}
