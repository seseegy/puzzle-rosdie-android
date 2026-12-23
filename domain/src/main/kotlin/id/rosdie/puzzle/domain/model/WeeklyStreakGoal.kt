package id.rosdie.puzzle.domain.model

/** Target mingguan: main lima hari dalam satu minggu. */
object WeeklyStreakGoal {

    const val GOAL_DAYS = 5

    /** Persen target minggu ini, 0 sampai 100. */
    fun percent(playedThisWeek: Int): Int =
        playedThisWeek.coerceIn(0, GOAL_DAYS) * 100 / GOAL_DAYS

    /** Hari lagi untuk mencapai target. */
    fun remaining(playedThisWeek: Int): Int =
        (GOAL_DAYS - playedThisWeek).coerceAtLeast(0)

    /** Benar bila target minggu ini tercapai. */
    fun isMet(playedThisWeek: Int): Boolean = playedThisWeek >= GOAL_DAYS

    /** Label keadaan target. */
    fun label(playedThisWeek: Int): String = when {
        isMet(playedThisWeek) -> "met"
        playedThisWeek <= 0 -> "start"
        playedThisWeek >= GOAL_DAYS - 1 -> "almost"
        else -> "going"
    }
}
