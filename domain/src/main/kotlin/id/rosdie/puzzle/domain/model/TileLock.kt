package id.rosdie.puzzle.domain.model

/** Kunci tile: tile di posisi rumah terkunci; kotak kosong tidak bisa menukarnya. */
object TileLock {

    /** Indeks tile yang terkunci pada [board] (posisi rumah, bukan kotak kosong). */
    fun lockedIndices(board: List<Int>): Set<Int> {
        val out = mutableSetOf<Int>()
        for (i in board.indices) {
            if (i < board.size - 1 && board[i] == i + 1) out.add(i)
        }
        return out
    }

    /** Benar bila tile di [index] boleh digeser ke kotak kosong. */
    fun canMove(board: List<Int>, index: Int): Boolean =
        index in board.indices && board[index] != 0 && index !in lockedIndices(board)

    /** Benar bila semua tile terkunci, artinya papan selesai. */
    fun allLocked(board: List<Int>): Boolean =
        board.isNotEmpty() && lockedIndices(board).size == board.size - 1 && board.last() == 0
}
