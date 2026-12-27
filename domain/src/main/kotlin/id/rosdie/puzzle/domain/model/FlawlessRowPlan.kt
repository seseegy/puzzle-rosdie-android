package id.rosdie.puzzle.domain.model

/** Baris tanpa salah: baris bersih yang selesai. */
object FlawlessRowPlan {
    fun flawlessRows(board: List<Int>, size: Int, mistakeRows: Set<Int>): Int {
        if (size <= 0) return 0
        return (0 until size).count { row ->
            row !in mistakeRows && (0 until size).all { col ->
                val i = row * size + col; i < board.size && (board[i] == i + 1 || board[i] == 0)
            }
        }
    }
    fun points(board: List<Int>, size: Int, mistakeRows: Set<Int>): Int =
        flawlessRows(board, size, mistakeRows) * 120
    fun isFlawless(board: List<Int>, size: Int, mistakeRows: Set<Int>): Boolean =
        size > 0 && flawlessRows(board, size, mistakeRows) == size
}
