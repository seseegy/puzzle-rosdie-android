package id.rosdie.puzzle.domain.model

/** Kurva kesulitan: ukuran papan saran dari jumlah kemenangan. */
object DifficultyCurve {

    /** Ukuran papan saran untuk [wins] kemenangan. */
    fun suggestedSize(wins: Int): Int = when {
        wins >= 100 -> 6
        wins >= 50 -> 5
        wins >= 15 -> 4
        wins >= 3 -> 3
        else -> 2
    }

    /** Kemenangan kurang untuk ukuran berikutnya, 0 bila sudah terbesar. */
    fun winsToNextSize(wins: Int): Int {
        val steps = listOf(3, 15, 50, 100)
        val next = steps.firstOrNull { it > wins } ?: return 0
        return next - wins
    }

    /** Benar bila pemain siap untuk papan [size]. */
    fun isReady(wins: Int, size: Int): Boolean = suggestedSize(wins) >= size
}
