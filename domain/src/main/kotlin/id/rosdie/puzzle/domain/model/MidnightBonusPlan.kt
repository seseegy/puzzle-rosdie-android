package id.rosdie.puzzle.domain.model

/** Bonus tengah malam: jam dekat pergantian hari dapat bonus. */
object MidnightBonusPlan {
    fun bonus(hour: Int): Int = when (hour) {
        0 -> 100; 23 -> 50; 1 -> 50; 22 -> 25; else -> 0
    }
    fun isMidnightWindow(hour: Int): Boolean = bonus(hour) > 0
    fun label(hour: Int): String = if (hour == 0) "MIDNIGHT" else if (isMidnightWindow(hour)) "NEAR" else "NONE"
}
