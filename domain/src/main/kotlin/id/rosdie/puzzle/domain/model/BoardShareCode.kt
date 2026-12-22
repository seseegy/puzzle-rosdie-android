package id.rosdie.puzzle.domain.model

/** Kode papan: susunan ubin menjadi teks pendek yang bisa dibagikan. */
object BoardShareCode {

    private const val ALPHABET = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ"

    /** Kode dari papan, contoh 3-123456780 untuk papan 3x3. */
    fun encode(board: List<Int>, size: Int): String {
        if (size <= 0 || board.size != size * size) return ""
        val body = board.joinToString("") { tile ->
            if (tile in 0 until ALPHABET.length) ALPHABET[tile].toString() else "?"
        }
        return "$size-$body"
    }

    /** Papan dari kode, null bila kode rusak. */
    fun decode(code: String): List<Int>? {
        val parts = code.trim().uppercase().split("-")
        if (parts.size != 2) return null
        val size = parts[0].toIntOrNull() ?: return null
        if (size <= 0 || parts[1].length != size * size) return null
        val board = parts[1].map { ch ->
            val v = ALPHABET.indexOf(ch)
            if (v < 0) return null
            v
        }
        if (board.toSet().size != board.size) return null
        return board
    }

    /** Benar bila kode valid dan papan bisa diselesaikan ukurannya. */
    fun isValid(code: String): Boolean = decode(code) != null
}
