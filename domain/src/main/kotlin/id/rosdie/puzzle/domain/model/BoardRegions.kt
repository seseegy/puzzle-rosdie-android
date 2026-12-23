package id.rosdie.puzzle.domain.model

/** Wilayah papan: persen ubin pulang di tiap sudut papan. */
object BoardRegions {

    private fun isHomeCell(board: List<Int>, index: Int): Boolean =
        board[index] == index + 1 || (index == board.lastIndex && board[index] == 0)

    /** Persen sel pulang di sudut [quadrant]: 0 kiri atas, 1 kanan atas, 2 kiri bawah, 3 kanan bawah. */
    fun quadrantPercent(board: List<Int>, size: Int, quadrant: Int): Int {
        if (size <= 0 || board.size != size * size || quadrant !in 0..3) return 0
        val half = size / 2
        if (half == 0) return 0
        val rows = if (quadrant < 2) 0 until half else size - half until size
        val cols = if (quadrant % 2 == 0) 0 until half else size - half until size
        var home = 0
        var cells = 0
        for (row in rows) {
            for (col in cols) {
                cells++
                if (isHomeCell(board, row * size + col)) home++
            }
        }
        return if (cells == 0) 0 else home * 100 / cells
    }

    /** Sudut paling lemah, tempat latihan paling berguna. */
    fun weakestQuadrant(board: List<Int>, size: Int): Int {
        var weakest = 0
        for (quadrant in 1..3) {
            if (quadrantPercent(board, size, quadrant) <
                quadrantPercent(board, size, weakest)
            ) {
                weakest = quadrant
            }
        }
        return weakest
    }
}
