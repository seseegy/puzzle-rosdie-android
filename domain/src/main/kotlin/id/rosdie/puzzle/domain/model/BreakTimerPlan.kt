package id.rosdie.puzzle.domain.model

/** Pengatur waktu istirahat: saran dari lama main. */
object BreakTimerPlan {
    fun breakMinutes(playMinutes: Int): Int = when { playMinutes >= 90 -> 15; playMinutes >= 45 -> 10; playMinutes >= 25 -> 5; else -> 0 }
    fun needsBreak(playMinutes: Int): Boolean = breakMinutes(playMinutes) > 0
}
