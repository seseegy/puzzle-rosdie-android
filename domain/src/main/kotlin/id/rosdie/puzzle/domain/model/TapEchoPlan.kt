package id.rosdie.puzzle.domain.model

/** Gema ketuk: keras gema dari keras ketuk. */
object TapEchoPlan {
    fun echoPercent(volume: Int): Int = (volume.coerceIn(0, 100) / 2)
    fun delayMs(): Int = 90
    fun isAudible(volume: Int): Boolean = echoPercent(volume) >= 10
}
