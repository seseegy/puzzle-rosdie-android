package id.rosdie.puzzle.domain.model

/** Deretan terbalik: urutan turun terpanjang. */
object ReverseRun {
    fun longest(board: List<Int>): Int {
        if (board.isEmpty()) return 0
        var best = 1; var cur = 1
        for (i in 1 until board.size) {
            if (board[i] == board[i - 1] - 1 && board[i] > 0) cur++ else cur = 1
            if (cur > best) best = cur
        }
        return best
    }
    fun warning(board: List<Int>): Boolean = longest(board) >= 4
    fun label(board: List<Int>): String = if (warning(board)) "REVERSED" else "OK"
}
