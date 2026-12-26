package id.rosdie.puzzle.domain.model

/** Deretan angka: urutan naik terpanjang di papan. */
object SequentialRun {
    fun longest(board: List<Int>): Int {
        if (board.isEmpty()) return 0
        var best = 1; var cur = 1
        for (i in 1 until board.size) {
            if (board[i] == board[i - 1] + 1 && board[i - 1] > 0) cur++ else cur = 1
            if (cur > best) best = cur
        }
        return best
    }
    fun points(board: List<Int>): Int = longest(board) * 10
    fun isLong(board: List<Int>): Boolean = longest(board) >= 5
}
