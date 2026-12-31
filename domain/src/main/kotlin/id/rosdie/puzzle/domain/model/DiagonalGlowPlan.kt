package id.rosdie.puzzle.domain.model

/** Cahaya diagonal: terang dari ubin diagonal rumah. */
object DiagonalGlowPlan {
    fun glowPercent(diagHome: Int, size: Int): Int =
        if (size <= 0) 0 else (diagHome.coerceAtLeast(0) * 100 / size).coerceAtMost(100)
    fun isFull(diagHome: Int, size: Int): Boolean = size > 0 && diagHome >= size
}
