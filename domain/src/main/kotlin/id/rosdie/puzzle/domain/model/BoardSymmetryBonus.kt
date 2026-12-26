package id.rosdie.puzzle.domain.model

/** Bonus simetri: ubin benar seimbang kiri dan kanan. */
object BoardSymmetryBonus {
    fun leftHome(board: List<Int>, size: Int): Int =
        board.indices.count { it % size < size / 2 && board[it] == it + 1 }
    fun rightHome(board: List<Int>, size: Int): Int =
        board.indices.count { it % size >= size - size / 2 && board[it] == it + 1 }
    fun isBalanced(board: List<Int>, size: Int): Boolean =
        size > 0 && kotlin.math.abs(leftHome(board, size) - rightHome(board, size)) <= 1
    fun bonus(board: List<Int>, size: Int): Int = if (isBalanced(board, size)) 60 else 0
}
