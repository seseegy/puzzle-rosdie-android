package id.rosdie.puzzle.domain.model

/** Teks bagikan hasil: satu baris ringkas untuk dibagikan ke teman. */
object ShareTextBuilder {

    /** Waktu tampil menit dan detik, contoh 1:05. */
    fun formatTime(seconds: Int): String {
        val safe = seconds.coerceAtLeast(0)
        val minutes = safe / 60
        val rest = safe % 60
        return minutes.toString() + ":" + rest.toString().padStart(2, '0')
    }

    /** Baris hasil: ukuran papan, langkah, waktu, dan bintang. */
    fun build(size: Int, moves: Int, seconds: Int, stars: Int): String {
        val safeStars = stars.coerceIn(0, 3)
        return "Puzzle Rosdie " + size + "x" + size + ": " + moves +
            " moves, " + formatTime(seconds) + ", " + safeStars + " stars"
    }

    /** Benar bila hasil layak dibagikan sebagai rekor. */
    fun isRecord(moves: Int, bestMoves: Int): Boolean =
        bestMoves <= 0 || moves < bestMoves
}
