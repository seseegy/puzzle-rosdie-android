package id.rosdie.puzzle.domain.model

/** Kurva pengalaman: tiap level butuh poin lebih banyak dari level sebelumnya. */
object ExperienceCurve {

    /** Total XP untuk mencapai [level], level mulai 1. */
    fun xpForLevel(level: Int): Int {
        val safe = level.coerceAtLeast(1)
        return 100 * (safe - 1) * safe / 2
    }

    /** Level dari total XP. */
    fun levelForXp(xp: Int): Int {
        var level = 1
        while (xpForLevel(level + 1) <= xp) {
            level++
        }
        return level
    }

    /** XP tersisa untuk naik level. */
    fun xpToNext(xp: Int): Int =
        xpForLevel(levelForXp(xp) + 1) - xp.coerceAtLeast(0)

    /** Persen kemajuan di dalam level saat ini. */
    fun progressPercent(xp: Int): Int {
        val level = levelForXp(xp)
        val start = xpForLevel(level)
        val span = xpForLevel(level + 1) - start
        if (span <= 0) return 0
        return (xp.coerceAtLeast(0) - start) * 100 / span
    }
}
