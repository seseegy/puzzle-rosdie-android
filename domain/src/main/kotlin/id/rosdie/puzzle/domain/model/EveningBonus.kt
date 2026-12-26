package id.rosdie.puzzle.domain.model

/** Bonus malam: poin dari jam main malam. */
object EveningBonus {
    fun bonus(hour: Int): Int = when (hour) { in 19..21 -> 80; in 22..23 -> 40; else -> 0 }
    fun isEvening(hour: Int): Boolean = hour in 18..23
    fun label(hour: Int): String = when { hour in 19..21 -> "PRIME"; hour in 22..23 -> "LATE"; else -> "NONE" }
}
