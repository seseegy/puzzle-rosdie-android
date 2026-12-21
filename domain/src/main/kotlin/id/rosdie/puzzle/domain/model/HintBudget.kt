package id.rosdie.puzzle.domain.model

/** Anggaran petunjuk: petunjuk terbatas, baris selesai menambah petunjuk. */
object HintBudget {

    /** Petunjuk awal per ukuran grid. */
    fun initialHints(size: Int): Int = when (size) {
        2 -> 5
        3 -> 4
        4 -> 3
        5 -> 3
        6 -> 2
        else -> 3
    }

    /** Sisa petunjuk setelah memakai [used] dan menyelesaikan [rowsCompleted] baris. */
    fun remaining(size: Int, used: Int, rowsCompleted: Int): Int =
        maxOf(0, initialHints(size) - used + rowsCompleted)

    /** Benar bila pemain boleh meminta petunjuk. */
    fun canUseHint(size: Int, used: Int, rowsCompleted: Int): Boolean =
        remaining(size, used, rowsCompleted) > 0

    /** Petunjuk yang terpakai untuk satu permintaan petunjuk solver. */
    fun costFor(hintKind: String): Int = when (hintKind) {
        "next_move" -> 1
        "full_path" -> 3
        else -> 1
    }
}
