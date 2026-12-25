package id.rosdie.puzzle.domain.model

/** Skor bangkit: hadiah untuk naik dari titik terendah. */
object ComebackScore {

    /** Kenaikan ubin benar dari titik terendah ke sekarang. */
    fun recovery(lowestCorrect: Int, currentCorrect: Int): Int =
        (currentCorrect - lowestCorrect).coerceAtLeast(0)

    /** Poin bangkit: 30 per ubin yang pulih. */
    fun points(lowestCorrect: Int, currentCorrect: Int): Int =
        recovery(lowestCorrect, currentCorrect) * 30

    /** Benar bila bangkit besar, minimal 5 ubin. */
    fun isBigComeback(lowestCorrect: Int, currentCorrect: Int): Boolean =
        recovery(lowestCorrect, currentCorrect) >= 5

    /** Label bangkit untuk layar hasil. */
    fun label(lowestCorrect: Int, currentCorrect: Int): String = when {
        recovery(lowestCorrect, currentCorrect) >= 8 -> "EPIC"
        recovery(lowestCorrect, currentCorrect) >= 5 -> "BIG"
        recovery(lowestCorrect, currentCorrect) >= 2 -> "SMALL"
        else -> "NONE"
    }
}
