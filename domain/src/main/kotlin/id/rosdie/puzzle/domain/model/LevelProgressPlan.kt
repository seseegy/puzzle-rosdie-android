package id.rosdie.puzzle.domain.model

/** Kemajuan level: XP per level naik tetap. */
object LevelProgressPlan {
    fun xpForLevel(level: Int): Int = level.coerceAtLeast(1) * 100
    fun levelForXp(xp: Int): Int = (xp.coerceAtLeast(0) / 100 + 1)
    fun percentInLevel(xp: Int): Int = xp.coerceAtLeast(0) % 100
    fun xpToNext(xp: Int): Int = 100 - percentInLevel(xp)
}
