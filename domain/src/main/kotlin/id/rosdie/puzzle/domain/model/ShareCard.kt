package id.rosdie.puzzle.domain.model

/**
 * Tata letak kartu bagikan 1080x1080: papan di tengah, judul di atas,
 * statistik di bawah. Semua koordinat dalam piksel kanvas.
 */
object ShareCard {
    const val CANVAS = 1080
    const val MARGIN = 220
    const val BOARD_TOP = 200
    const val GAP = 10

    data class Rect(val left: Int, val top: Int, val width: Int, val height: Int) {
        val right: Int get() = left + width
        val bottom: Int get() = top + height
    }

    fun boardRect(): Rect = Rect(MARGIN, BOARD_TOP, CANVAS - MARGIN * 2, CANVAS - MARGIN * 2)

    /** Kotak tile pada [index] untuk papan [size]x[size], dengan celah antar tile. */
    fun tileRect(index: Int, size: Int): Rect {
        val board = boardRect()
        val cell = board.width.toFloat() / size
        val col = index % size
        val row = index / size
        val left = (board.left + col * cell).toInt() + GAP / 2
        val top = (board.top + row * cell).toInt() + GAP / 2
        val w = cell.toInt() - GAP
        return Rect(left, top, w, w)
    }

    /** Baris bintang untuk kartu, misalnya ★★☆. */
    fun starLine(stars: Int): String {
        val clamped = stars.coerceIn(0, 3)
        return "★".repeat(clamped) + "☆".repeat(3 - clamped)
    }

    /** Baris statistik "Label: nilai" untuk kartu. */
    fun statLine(label: String, value: String): String = "$label: $value"
}
