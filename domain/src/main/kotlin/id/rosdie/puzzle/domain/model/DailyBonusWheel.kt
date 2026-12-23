package id.rosdie.puzzle.domain.model

/** Roda bonus harian: bonus dasar berputar tujuh hari, rentetan menaikkan pengali. */
object DailyBonusWheel {

    private val table = listOf(10, 20, 30, 50, 20, 30, 100)

    /** Bonus dasar untuk hari ke-[epochDay]. */
    fun bonusForDay(epochDay: Long): Int {
        val index = (((epochDay % 7) + 7) % 7).toInt()
        return table[index]
    }

    /** Pengali dari rentetan hari bermain. */
    fun streakMultiplier(streak: Int): Int = when {
        streak >= 14 -> 3
        streak >= 7 -> 2
        else -> 1
    }

    /** Total bonus hari ini. */
    fun total(epochDay: Long, streak: Int): Int =
        bonusForDay(epochDay) * streakMultiplier(streak)

    /** Benar bila hari ini hari bonus besar. */
    fun isBigDay(epochDay: Long): Boolean = bonusForDay(epochDay) >= 100
}
