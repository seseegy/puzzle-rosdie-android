package id.rosdie.puzzle.domain.model

/** Rencana ulang papan: saran saat pemain buntu. */
object BoardResetPlan {

    /** Saran tindakan dari keadaan permainan. */
    fun suggest(moves: Int, correct: Int, total: Int, undos: Int): String = when {
        total > 0 && correct * 2 >= total -> "KEEP_GOING"
        moves > 300 -> "RESTART_SMALLER"
        undos > 20 -> "USE_HINT"
        moves > 150 -> "TAKE_BREAK"
        else -> "KEEP_GOING"
    }

    /** Benar bila mulai ulang masuk akal. */
    fun shouldRestart(moves: Int, correct: Int, total: Int): Boolean =
        moves > 300 && correct * 4 < total

    /** Ukuran papan saran setelah mulai ulang. */
    fun smallerSize(size: Int): Int = (size - 1).coerceAtLeast(2)
}
