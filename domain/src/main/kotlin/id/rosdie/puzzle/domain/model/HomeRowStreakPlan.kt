package id.rosdie.puzzle.domain.model

/** Rentetan baris rumah: baris utuh berurutan dari atas. */
object HomeRowStreakPlan {
    fun topStreak(rowHome: List<Boolean>): Int {
        var count = 0
        for (home in rowHome) { if (home) count++ else break }
        return count
    }
    fun points(rowHome: List<Boolean>): Int = topStreak(rowHome) * 50
    fun label(rowHome: List<Boolean>): String = when {
        topStreak(rowHome) >= 3 -> "STRONG"; topStreak(rowHome) >= 1 -> "START"; else -> "NONE"
    }
}
