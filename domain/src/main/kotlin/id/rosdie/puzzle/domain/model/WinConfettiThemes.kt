package id.rosdie.puzzle.domain.model

/** Tema konfeti menang: palet warna dan jumlah potongan per tema. */
object WinConfettiThemes {

    enum class Theme { CLASSIC, NEON, PASTEL, GOLD, MONO }

    /** Warna ARGB untuk tema. */
    fun colors(theme: Theme): List<Long> = when (theme) {
        Theme.CLASSIC -> listOf(0xFFE53935, 0xFF1E88E5, 0xFF43A047, 0xFFFDD835)
        Theme.NEON -> listOf(0xFF00E5FF, 0xFFFF00E5, 0xFF76FF03, 0xFFFFEA00)
        Theme.PASTEL -> listOf(0xFFF8BBD0, 0xFFBBDEFB, 0xFFC8E6C9, 0xFFFFF9C4)
        Theme.GOLD -> listOf(0xFFFFD700, 0xFFFFC107, 0xFFFF8F00, 0xFFFFECB3)
        Theme.MONO -> listOf(0xFF212121, 0xFF757575, 0xFFBDBDBD, 0xFFFFFFFF)
    }

    /** Jumlah potongan naik dengan bintang. */
    fun pieceCount(theme: Theme, stars: Int): Int {
        val base = if (theme == Theme.GOLD) 160 else 120
        return base + stars.coerceIn(0, 3) * 40
    }

    /** Tema dari nama tersimpan, aman untuk nilai lama. */
    fun fromName(name: String?): Theme =
        Theme.entries.firstOrNull { it.name == name } ?: Theme.CLASSIC
}
