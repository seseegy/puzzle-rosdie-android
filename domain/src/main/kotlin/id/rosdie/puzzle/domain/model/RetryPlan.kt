package id.rosdie.puzzle.domain.model

/** Rencana coba lagi: jeda naik tiap percobaan. */
object RetryPlan {
    fun delaySeconds(attempt: Int): Int = when {
        attempt <= 0 -> 0; attempt == 1 -> 5; attempt == 2 -> 15; attempt == 3 -> 30; else -> 60
    }
    fun canRetry(attempt: Int): Boolean = attempt < 5
    fun label(attempt: Int): String = if (canRetry(attempt)) "RETRY" else "REST"
}
