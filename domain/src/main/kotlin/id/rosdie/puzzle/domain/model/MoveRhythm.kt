package id.rosdie.puzzle.domain.model

/** Irama langkah: jeda yang rata berarti irama yang baik. */
object MoveRhythm {

    /** Rata-rata jeda dalam milidetik. */
    fun averageGapMs(gaps: List<Int>): Int =
        if (gaps.isEmpty()) 0 else gaps.sum() / gaps.size

    /** Selisih jeda terbesar dan terkecil. */
    fun spreadMs(gaps: List<Int>): Int =
        if (gaps.isEmpty()) 0 else (gaps.maxOrNull() ?: 0) - (gaps.minOrNull() ?: 0)

    /** Nilai irama: STEADY, MIXED, atau BURSTY. */
    fun grade(gaps: List<Int>): String = when {
        gaps.size < 3 -> "MIXED"
        spreadMs(gaps) <= 400 -> "STEADY"
        spreadMs(gaps) <= 1200 -> "MIXED"
        else -> "BURSTY"
    }
}
