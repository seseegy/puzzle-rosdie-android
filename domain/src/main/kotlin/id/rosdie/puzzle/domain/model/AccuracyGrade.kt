package id.rosdie.puzzle.domain.model

/** Nilai ketepatan: persen langkah benar menjadi nilai S sampai D. */
object AccuracyGrade {

    /** Persen langkah benar, 0 sampai 100. */
    fun percent(correct: Int, total: Int): Int {
        if (total <= 0) return 0
        return correct.coerceIn(0, total) * 100 / total
    }

    /** Nilai huruf untuk ketepatan ini. */
    fun grade(correct: Int, total: Int): String = when {
        percent(correct, total) >= 95 -> "S"
        percent(correct, total) >= 85 -> "A"
        percent(correct, total) >= 70 -> "B"
        percent(correct, total) >= 50 -> "C"
        else -> "D"
    }

    /** Benar bila semua langkah benar. */
    fun isPerfect(correct: Int, total: Int): Boolean =
        total > 0 && correct >= total

    /** Salah terbanyak yang masih menjaga nilai A. */
    fun maxMistakesForA(total: Int): Int {
        if (total <= 0) return 0
        return total - (total * 85 + 99) / 100
    }
}
