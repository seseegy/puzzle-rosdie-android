package id.rosdie.puzzle.domain.model

/** Hampir selesai: sisa ubin salah yang sedikit. */
object NearSolveAlert {
    fun wrongTiles(board: List<Int>): Int = board.indices.count { board[it] != 0 && board[it] != it + 1 }
    fun isNear(board: List<Int>): Boolean = wrongTiles(board) in 1..4
    fun label(board: List<Int>): String = when {
        wrongTiles(board) == 0 -> "SOLVED"; isNear(board) -> "ALMOST"; else -> "PLAYING"
    }
}
