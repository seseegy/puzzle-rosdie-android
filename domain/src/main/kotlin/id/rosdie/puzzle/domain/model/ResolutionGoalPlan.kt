package id.rosdie.puzzle.domain.model

/** Target resolusi: target bulanan dan kemajuan tahun. */
object ResolutionGoalPlan {
    fun monthlyTarget(level: Int): Int = 5 + level.coerceAtLeast(0) * 5
    fun yearlyTarget(level: Int): Int = monthlyTarget(level) * 12
    fun percent(level: Int, solvesThisYear: Int): Int =
        (solvesThisYear.coerceAtLeast(0) * 100 / yearlyTarget(level)).coerceAtMost(100)
}
