package id.rosdie.puzzle.domain.model

/** Target waktu main: persen target harian dan sisa menit. */
object PlayTimeGoal {

    const val DEFAULT_GOAL_MINUTES = 15

    /** Persen target tercapai, 0 sampai 100. */
    fun percent(minutes: Int, goal: Int = DEFAULT_GOAL_MINUTES): Int {
        if (goal <= 0) return 100
        return (minutes.coerceAtLeast(0) * 100 / goal).coerceAtMost(100)
    }

    /** Sisa menit untuk mencapai target. */
    fun remaining(minutes: Int, goal: Int = DEFAULT_GOAL_MINUTES): Int =
        (goal - minutes).coerceAtLeast(0)

    /** Benar bila target hari ini tercapai. */
    fun isMet(minutes: Int, goal: Int = DEFAULT_GOAL_MINUTES): Boolean =
        minutes >= goal
}
