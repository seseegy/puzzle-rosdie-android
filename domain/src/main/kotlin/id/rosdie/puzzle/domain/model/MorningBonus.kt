package id.rosdie.puzzle.domain.model

/** Bonus pagi: poin dari jam main. */
object MorningBonus {
    fun bonus(hour: Int): Int = when (hour) { in 5..8 -> 100; in 9..11 -> 50; else -> 0 }
    fun isMorning(hour: Int): Boolean = hour in 5..11
    fun label(hour: Int): String = when { hour in 5..8 -> "EARLY"; hour in 9..11 -> "MORNING"; else -> "NONE" }
}
