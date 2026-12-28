package id.rosdie.puzzle.domain.model

/** Deret rumah: urutan ubin rumah tanpa putus. */
object HomeRunLength {
    fun longest(board: List<Int>): Int {
        var best = 0; var cur = 0
        for (i in board.indices) {
            if (board[i] == i + 1) { cur++; if (cur > best) best = cur } else cur = 0
        }
        return best
    }
    fun points(board: List<Int>): Int = longest(board) * 20
    fun label(board: List<Int>): String = when {
        longest(board) >= 8 -> "LONG"; longest(board) >= 4 -> "MID"; else -> "SHORT"
    }
}
