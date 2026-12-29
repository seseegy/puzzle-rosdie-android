package id.rosdie.puzzle.domain.model

/** Misi pagi: selesai satu puzzle sebelum siang. */
object MorningQuestPlan {
    fun isMorning(hour: Int): Boolean = hour in 5..11
    fun reward(hour: Int, solves: Int): Int = if (isMorning(hour) && solves >= 1) 30 else 0
    fun label(hour: Int): String = if (isMorning(hour)) "OPEN" else "CLOSED"
}
