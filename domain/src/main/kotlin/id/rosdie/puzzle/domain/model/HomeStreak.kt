package id.rosdie.puzzle.domain.model

/** Deret rumah: ubin benar berurutan dari awal papan. */
object HomeStreak {
    fun streak(board: List<Int>): Int {
        var count = 0
        for (i in board.indices) { if (board[i] == i + 1) count++ else break }
        return count
    }
    fun points(board: List<Int>): Int = streak(board) * 15
    fun label(board: List<Int>): String = when {
        streak(board) >= 8 -> "LONG"; streak(board) >= 4 -> "GOOD"; streak(board) >= 1 -> "START"; else -> "NONE"
    }
}
