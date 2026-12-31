package id.rosdie.puzzle.domain.model

/** Misi Januari: kemajuan target bulan pertama. */
object JanuaryQuestPlan {
    fun target(): Int = 31
    fun percent(solves: Int): Int = (solves.coerceAtLeast(0) * 100 / target()).coerceAtMost(100)
    fun perDayLeft(solves: Int, daysLeft: Int): Int =
        if (daysLeft <= 0) 0 else ((target() - solves).coerceAtLeast(0) + daysLeft - 1) / daysLeft
}
