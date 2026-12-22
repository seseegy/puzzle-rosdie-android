package id.rosdie.puzzle.domain.model

/** Kontrol papan ketik: tombol menjadi arah gerak ubin ke ruang kosong. */
object KeyboardControls {

    enum class Direction { UP, DOWN, LEFT, RIGHT }

    /** Arah dari nama tombol, null bila tombol tidak dikenal. */
    fun directionFor(key: String): Direction? = when (key.trim().uppercase()) {
        "W", "ARROWUP", "UP" -> Direction.UP
        "S", "ARROWDOWN", "DOWN" -> Direction.DOWN
        "A", "ARROWLEFT", "LEFT" -> Direction.LEFT
        "D", "ARROWRIGHT", "RIGHT" -> Direction.RIGHT
        else -> null
    }

    /** Indeks ubin yang bergerak ke ruang kosong dari arah ini, -1 bila tidak bisa. */
    fun tileIndexToMove(blankIndex: Int, size: Int, direction: Direction): Int {
        if (size <= 0 || blankIndex !in 0 until size * size) return -1
        val row = blankIndex / size
        val col = blankIndex % size
        return when (direction) {
            Direction.UP -> if (row < size - 1) blankIndex + size else -1
            Direction.DOWN -> if (row > 0) blankIndex - size else -1
            Direction.LEFT -> if (col < size - 1) blankIndex + 1 else -1
            Direction.RIGHT -> if (col > 0) blankIndex - 1 else -1
        }
    }

    /** Benar bila tombol adalah tombol urungkan. */
    fun isUndoKey(key: String): Boolean =
        key.trim().uppercase() in setOf("Z", "U", "BACKSPACE")

    /** Benar bila tombol adalah tombol jeda. */
    fun isPauseKey(key: String): Boolean =
        key.trim().uppercase() in setOf("P", "ESCAPE", "SPACE")
}
