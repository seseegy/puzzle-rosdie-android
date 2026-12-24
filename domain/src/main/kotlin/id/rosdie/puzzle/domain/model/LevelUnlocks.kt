package id.rosdie.puzzle.domain.model

/** Buka level: tiap level butuh total bintang tertentu. */
object LevelUnlocks {

    private val needs = listOf(0, 3, 9, 18, 30, 45, 63, 84, 108, 135)

    /** Jumlah level yang terbuka dengan [stars] bintang. */
    fun unlockedCount(stars: Int): Int = needs.count { stars >= it }

    /** Bintang kurang untuk level berikutnya, 0 bila semua terbuka. */
    fun starsToNext(stars: Int): Int {
        val next = needs.firstOrNull { it > stars } ?: return 0
        return next - stars
    }

    /** Benar bila level [level] (mulai 1) sudah terbuka. */
    fun isUnlocked(level: Int, stars: Int): Boolean =
        level in 1..needs.size && stars >= needs[level - 1]
}
