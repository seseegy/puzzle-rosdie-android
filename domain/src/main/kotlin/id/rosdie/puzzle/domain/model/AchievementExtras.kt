package id.rosdie.puzzle.domain.model

/** Fakta satu kemenangan untuk aturan pencapaian tambahan (tanpa tipe Android). */
data class WinFacts(
    val gridSize: Int,
    val moves: Int,
    val timeSeconds: Long,
    val stars: Int,
    val usedAi: Boolean,
    val usedHint: Boolean,
    val playedAtMs: Long,
    /** Jam lokal 0..23 saat kemenangan dicatat. */
    val localHour: Int,
)

/**
 * Aturan empat pencapaian tambahan: Speed Demon, Perfectionist, Marathon, Night Owl.
 * Semua fungsi murni atas daftar [WinFacts] kemenangan saja.
 */
object AchievementExtras {
    const val SPEED_DEMON_BIG_SECONDS = 45L
    const val SPEED_DEMON_SMALL_SECONDS = 12L
    const val MARATHON_WINS = 50
    const val NIGHT_OWL_FIRST_HOUR = 1
    const val NIGHT_OWL_LAST_HOUR = 4

    /** Speed Demon: menang sangat cepat, 45 detik di grid 4 ke atas atau 12 detik di 3x3. */
    fun speedDemon(wins: List<WinFacts>): Boolean = wins.any {
        (it.gridSize >= 4 && it.timeSeconds <= SPEED_DEMON_BIG_SECONDS) ||
            (it.gridSize == 3 && it.timeSeconds <= SPEED_DEMON_SMALL_SECONDS)
    }

    /** Perfectionist: menang 6x6 dengan 3 bintang tanpa AI dan tanpa hint. */
    fun perfectionist(wins: List<WinFacts>): Boolean = wins.any {
        it.gridSize == 6 && it.stars == 3 && !it.usedAi && !it.usedHint
    }

    /** Marathon: kumpulkan 50 kemenangan. */
    fun marathon(wins: List<WinFacts>): Boolean = wins.size >= MARATHON_WINS

    /** Night Owl: menang antara pukul 01.00 dan 04.59 waktu lokal. */
    fun nightOwl(wins: List<WinFacts>): Boolean = wins.any {
        it.playedAtMs > 0 && it.localHour in NIGHT_OWL_FIRST_HOUR..NIGHT_OWL_LAST_HOUR
    }
}
