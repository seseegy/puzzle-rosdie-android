package id.rosdie.puzzle.domain.model

/** Jarak kotak kosong: jarak Manhattan dari kosong ke satu sel. */
object BlankDistance {

    /** Jarak Manhattan antara dua sel pada papan [size]. */
    fun manhattan(first: Int, second: Int, size: Int): Int {
        if (size <= 0) return 0
        val rowDiff = kotlin.math.abs(first / size - second / size)
        val colDiff = kotlin.math.abs(first % size - second % size)
        return rowDiff + colDiff
    }

    /** Jarak kotak kosong (ubin 0) ke sel [target]. */
    fun blankTo(board: List<Int>, target: Int, size: Int): Int {
        val blank = board.indexOf(0)
        if (blank < 0) return -1
        return manhattan(blank, target, size)
    }

    /** Benar bila kotak kosong tepat di samping sel tujuan. */
    fun isNextTo(board: List<Int>, target: Int, size: Int): Boolean =
        blankTo(board, target, size) == 1
}
