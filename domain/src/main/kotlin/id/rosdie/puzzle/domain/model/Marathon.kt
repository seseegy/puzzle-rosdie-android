package id.rosdie.puzzle.domain.model

/**
 * Mode Maraton: papan berikutnya mulai otomatis setelah papan selesai, dengan
 * total langkah dan waktu yang terus bertambah. Seed papan berikutnya diturunkan
 * dari seed awal agar seluruh rangkaian maraton bisa diulang persis.
 */
object Marathon {

    /** Seed untuk papan ke-[boardIndex] (0 = papan pertama) dari seed awal maraton. */
    fun seedForBoard(baseSeed: Long, boardIndex: Int): Long =
        baseSeed + boardIndex.toLong() * -7046029254386353131L

    data class Totals(val boards: Int, val moves: Int, val timeMs: Long) {
        val averageMoves: Double get() = if (boards == 0) 0.0 else moves.toDouble() / boards
        val averageTimeMs: Double get() = if (boards == 0) 0.0 else timeMs.toDouble() / boards
    }

    val EMPTY = Totals(0, 0, 0L)

    /** Total baru setelah satu papan selesai dalam [moves] langkah dan [timeMs]. */
    fun addBoard(totals: Totals, moves: Int, timeMs: Long): Totals =
        Totals(totals.boards + 1, totals.moves + moves, totals.timeMs + timeMs)
}
