package id.rosdie.puzzle.domain.model

/** Selisih kemajuan: ubin benar naik atau turun. */
object ProgressDelta {
    fun delta(beforeCorrect: Int, afterCorrect: Int): Int = afterCorrect - beforeCorrect
    fun label(beforeCorrect: Int, afterCorrect: Int): String = when {
        delta(beforeCorrect, afterCorrect) > 0 -> "UP"; delta(beforeCorrect, afterCorrect) < 0 -> "DOWN"; else -> "FLAT"
    }
    fun points(beforeCorrect: Int, afterCorrect: Int): Int = delta(beforeCorrect, afterCorrect).coerceAtLeast(0) * 25
}
