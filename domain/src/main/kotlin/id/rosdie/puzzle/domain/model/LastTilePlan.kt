package id.rosdie.puzzle.domain.model

/** Ubin terakhir: ubin salah yang tersisa. */
object LastTilePlan {
    fun remaining(board: List<Int>): Int =
        board.indices.count { board[it] != 0 && board[it] != it + 1 }
    fun isLastTile(board: List<Int>): Boolean = remaining(board) == 1
    fun label(board: List<Int>): String = when {
        remaining(board) == 0 -> "SOLVED"; remaining(board) == 1 -> "FINAL"
        remaining(board) <= 3 -> "NEAR"; else -> "OPEN"
    }
}
