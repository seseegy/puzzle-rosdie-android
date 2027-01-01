package id.rosdie.puzzle.domain.model

/** Pengatur waktu fokus: sisa dan persen sesi. */
object FocusTimerPlan {
    fun remainingSeconds(elapsedSeconds: Int, totalSeconds: Int): Int =
        (totalSeconds - elapsedSeconds).coerceAtLeast(0)
    fun percent(elapsedSeconds: Int, totalSeconds: Int): Int =
        if (totalSeconds <= 0) 100 else (elapsedSeconds.coerceAtLeast(0) * 100 / totalSeconds).coerceAtMost(100)
    fun isDone(elapsedSeconds: Int, totalSeconds: Int): Boolean = remainingSeconds(elapsedSeconds, totalSeconds) == 0
}
