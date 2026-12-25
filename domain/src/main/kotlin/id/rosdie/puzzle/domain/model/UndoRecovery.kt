package id.rosdie.puzzle.domain.model

/** Pulih dari urung: kemajuan setelah urung terakhir. */
object UndoRecovery {

    /** Ubin benar yang naik sejak urung terakhir. */
    fun gained(correctAtUndo: Int, correctNow: Int): Int =
        (correctNow - correctAtUndo).coerceAtLeast(0)

    /** Benar bila sudah pulih, naik minimal 3 ubin. */
    fun isRecovered(correctAtUndo: Int, correctNow: Int): Boolean =
        gained(correctAtUndo, correctNow) >= 3

    /** Poin pulih: 15 per ubin naik. */
    fun points(correctAtUndo: Int, correctNow: Int): Int =
        gained(correctAtUndo, correctNow) * 15

    /** Saran setelah urung. */
    fun advice(undos: Int, correctAtUndo: Int, correctNow: Int): String = when {
        isRecovered(correctAtUndo, correctNow) -> "RECOVERED"
        undos >= 10 -> "PLAN_FIRST"
        else -> "KEEP_GOING"
    }
}
