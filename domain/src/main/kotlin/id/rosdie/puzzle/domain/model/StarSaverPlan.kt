package id.rosdie.puzzle.domain.model

/** Tabungan bintang: hadiah dari bintang tersimpan. */
object StarSaverPlan {
    fun reward(savedStars: Int): Int = (savedStars.coerceAtLeast(0) / 5) * 20
    fun toNext(savedStars: Int): Int = 5 - savedStars.coerceAtLeast(0) % 5
}
