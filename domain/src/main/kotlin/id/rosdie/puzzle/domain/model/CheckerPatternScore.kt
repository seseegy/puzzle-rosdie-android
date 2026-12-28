package id.rosdie.puzzle.domain.model

/** Skor pola catur: ubin rumah pada kotak genap. */
object CheckerPatternScore {
    fun evenHome(board: List<Int>, size: Int): Int {
        if (size <= 0) return 0
        return board.indices.count { i ->
            val row = i / size; val col = i % size
            (row + col) % 2 == 0 && board[i] != 0 && board[i] == i + 1
        }
    }
    fun points(board: List<Int>, size: Int): Int = evenHome(board, size) * 15
    fun label(board: List<Int>, size: Int): String = when {
        evenHome(board, size) >= 5 -> "FULL"; evenHome(board, size) >= 3 -> "HALF"; else -> "START"
    }
}
