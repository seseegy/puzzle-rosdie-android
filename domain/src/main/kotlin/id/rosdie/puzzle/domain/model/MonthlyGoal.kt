package id.rosdie.puzzle.domain.model

/** Target bulanan: kemajuan, sisa, dan laju harian yang perlu. */
object MonthlyGoal {

    /** Persen target tercapai, 0..100. */
    fun percent(solved: Int, target: Int): Int {
        if (target <= 0) return 100
        return (solved.coerceAtLeast(0) * 100 / target).coerceIn(0, 100)
    }

    /** Sisa puzzle untuk mencapai target. */
    fun remaining(solved: Int, target: Int): Int =
        (target - solved).coerceAtLeast(0)

    /** Puzzle per hari yang perlu pada sisa hari bulan ini. */
    fun perDayNeeded(solved: Int, target: Int, daysLeft: Int): Double {
        val left = remaining(solved, target)
        if (left == 0) return 0.0
        if (daysLeft <= 0) return left.toDouble()
        return left.toDouble() / daysLeft
    }

    /** Benar bila laju saat ini cukup untuk mencapai target. */
    fun onTrack(solved: Int, target: Int, dayOfMonth: Int, daysInMonth: Int): Boolean {
        if (target <= 0 || daysInMonth <= 0) return true
        val expected = target.toDouble() * dayOfMonth.coerceIn(0, daysInMonth) / daysInMonth
        return solved >= expected
    }

    /** Target saran bulan depan dari hasil bulan ini. */
    fun suggestedNext(solvedThisMonth: Int): Int = when {
        solvedThisMonth < 10 -> 15
        solvedThisMonth < 30 -> solvedThisMonth + 10
        else -> solvedThisMonth + 20
    }
}
