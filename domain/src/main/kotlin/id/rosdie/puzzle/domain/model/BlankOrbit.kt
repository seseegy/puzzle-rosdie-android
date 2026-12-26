package id.rosdie.puzzle.domain.model

/** Orbit kosong: jarak kotak kosong dari tengah. */
object BlankOrbit {
    fun distanceFromCenter(board: List<Int>, size: Int): Int {
        val blank = board.indexOf(0); if (blank < 0 || size <= 0) return -1
        val center = size / 2
        return kotlin.math.abs(blank / size - center) + kotlin.math.abs(blank % size - center)
    }
    fun zone(board: List<Int>, size: Int): String = when (distanceFromCenter(board, size)) {
        -1 -> "NONE"; 0 -> "CENTER"; 1 -> "NEAR"; else -> "FAR"
    }
    fun isCenter(board: List<Int>, size: Int): Boolean = distanceFromCenter(board, size) == 0
}
