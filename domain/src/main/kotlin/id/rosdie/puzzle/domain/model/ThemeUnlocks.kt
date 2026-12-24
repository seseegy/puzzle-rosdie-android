package id.rosdie.puzzle.domain.model

/** Buka tema: tema baru dari jumlah permainan selesai. */
object ThemeUnlocks {

    private val themes = listOf(
        "CLASSIC" to 0, "NEON" to 5, "PASTEL" to 15,
        "MONO" to 30, "SUNSET" to 60, "OCEAN" to 100
    )

    /** Nama tema yang sudah terbuka. */
    fun unlocked(finished: Int): List<String> =
        themes.filter { finished >= it.second }.map { it.first }

    /** Tema berikutnya yang belum terbuka, atau kosong. */
    fun nextTheme(finished: Int): String =
        themes.firstOrNull { finished < it.second }?.first ?: ""

    /** Permainan kurang untuk tema berikutnya. */
    fun gamesToNext(finished: Int): Int {
        val next = themes.firstOrNull { finished < it.second } ?: return 0
        return next.second - finished
    }
}
