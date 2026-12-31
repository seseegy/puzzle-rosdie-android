package id.rosdie.puzzle.domain.model

/** Laju target tahun: selesai per hari yang perlu. */
object GoalPaceYearPlan {
    fun neededPerDay(goal: Int, done: Int, daysLeft: Int): Int =
        if (daysLeft <= 0) 0 else ((goal - done).coerceAtLeast(0) + daysLeft - 1) / daysLeft
    fun onPace(goal: Int, done: Int, dayOfYear: Int): Boolean =
        goal > 0 && done * 365 >= goal * dayOfYear.coerceIn(0, 365)
}
