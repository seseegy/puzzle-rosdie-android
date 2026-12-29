package id.rosdie.puzzle.domain.model

/** Misi malam: selesai satu puzzle sesudah petang. */
object EveningQuestPlan {
    fun isEvening(hour: Int): Boolean = hour in 18..23
    fun reward(hour: Int, solves: Int): Int = if (isEvening(hour) && solves >= 1) 30 else 0
    fun label(hour: Int): String = if (isEvening(hour)) "OPEN" else "CLOSED"
}
