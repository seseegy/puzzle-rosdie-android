package id.rosdie.puzzle.domain.model

/** Cincin kemajuan: persen ubin benar menjadi sudut cincin. */
object ProgressRing {

    /** Sudut cincin dalam derajat, 0 sampai 360. */
    fun sweepDegrees(correct: Int, total: Int): Int {
        if (total <= 0) return 0
        return correct.coerceIn(0, total) * 360 / total
    }

    /** Jumlah segmen penuh dari 12 segmen cincin. */
    fun filledSegments(correct: Int, total: Int): Int {
        if (total <= 0) return 0
        return correct.coerceIn(0, total) * 12 / total
    }

    /** Benar bila cincin penuh. */
    fun isFull(correct: Int, total: Int): Boolean =
        total > 0 && correct >= total
}
