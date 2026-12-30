package id.rosdie.puzzle.domain.model

/** Rencana jeda: hitung mundur sebelum lanjut main. */
object PausePlan {
    fun resumeCountdown(pauseSeconds: Int): Int = when {
        pauseSeconds < 10 -> 0; pauseSeconds < 60 -> 3; else -> 5
    }
    fun canPause(moves: Int, finished: Boolean): Boolean = moves > 0 && !finished
    fun label(pauseSeconds: Int): String = if (resumeCountdown(pauseSeconds) == 0) "READY" else "COUNT"
}
