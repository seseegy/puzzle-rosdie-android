package id.rosdie.puzzle.domain.model

/** Hadiah masuk: siklus tujuh hari. */
object DailyLoginPlan {
    fun rewardForDay(dayInCycle: Int): Int = when (dayInCycle) {
        1 -> 10; 2 -> 15; 3 -> 20; 4 -> 25; 5 -> 30; 6 -> 40; 7 -> 100; else -> 0
    }
    fun cycleDay(totalDays: Int): Int = if (totalDays <= 0) 0 else (totalDays - 1) % 7 + 1
    fun isBigDay(dayInCycle: Int): Boolean = dayInCycle == 7
    fun weekTotal(): Int = (1..7).sumOf { rewardForDay(it) }
}
