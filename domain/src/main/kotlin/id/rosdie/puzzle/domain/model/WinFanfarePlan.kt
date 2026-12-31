package id.rosdie.puzzle.domain.model

/** Fanfare menang: jumlah nada dari bintang. */
object WinFanfarePlan {
    fun notes(stars: Int): Int = 3 + stars.coerceIn(0, 3) * 2
    fun tempoMs(stars: Int): Int = if (stars >= 3) 120 else 160
    fun label(stars: Int): String = if (stars >= 3) "GRAND" else "WIN"
}
