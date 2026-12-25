package id.rosdie.puzzle.domain.model

/** Keseimbangan papan: ubin benar kiri lawan kanan. */
object BoardBalance {

    /** Ubin benar pada separuh kiri papan. */
    fun leftCorrect(board: List<Int>, size: Int): Int {
        if (size <= 0) return 0
        var count = 0
        for (index in board.indices) {
            if (index % size < size / 2 && board[index] == index + 1) count++
        }
        return count
    }

    /** Ubin benar pada separuh kanan papan. */
    fun rightCorrect(board: List<Int>, size: Int): Int {
        if (size <= 0) return 0
        var count = 0
        for (index in board.indices) {
            if (index % size >= size - size / 2 && board[index] == index + 1) count++
        }
        return count
    }

    /** Selisih kiri kurang kanan. */
    fun balance(board: List<Int>, size: Int): Int =
        leftCorrect(board, size) - rightCorrect(board, size)

    /** Benar bila dua sisi seimbang, selisih paling banyak 1. */
    fun isBalanced(board: List<Int>, size: Int): Boolean =
        kotlin.math.abs(balance(board, size)) <= 1
}
