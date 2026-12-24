package id.rosdie.puzzle.domain.model

/** Siklus ubin: kelompok ubin yang harus berputar ke rumah masing-masing. */
object TileCycleLength {

    /** Panjang siklus terpanjang pada papan. Ubin 0 diabaikan. */
    fun longestCycle(board: List<Int>): Int {
        val seen = BooleanArray(board.size)
        var best = 0
        for (start in board.indices) {
            if (seen[start] || board[start] == 0 || board[start] == start + 1) {
                seen[start] = true
                continue
            }
            var length = 0
            var current = start
            while (!seen[current] && board[current] != 0) {
                seen[current] = true
                length++
                current = board[current] - 1
                if (current < 0 || current >= board.size) break
            }
            if (length > best) best = length
        }
        return best
    }

    /** Jumlah ubin yang belum di rumah. */
    fun misplaced(board: List<Int>): Int =
        board.indices.count { board[it] != 0 && board[it] != it + 1 }

    /** Benar bila hanya satu pasangan ubin yang tertukar. */
    fun isSingleSwap(board: List<Int>): Boolean = misplaced(board) == 2
}
