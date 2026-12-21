package id.rosdie.puzzle.domain.model

/** Ritme getaran: pola durasi getaran untuk tiap peristiwa permainan. */
object HapticRhythm {

    enum class Event { MOVE, HOME_TILE, ROW_DONE, WIN, ERROR }

    /** Pola getaran (ms hidup, ms mati, ...) untuk peristiwa. */
    fun pattern(event: Event): LongArray = when (event) {
        Event.MOVE -> longArrayOf(0, 15)
        Event.HOME_TILE -> longArrayOf(0, 20, 40, 20)
        Event.ROW_DONE -> longArrayOf(0, 30, 40, 30, 40, 30)
        Event.WIN -> longArrayOf(0, 60, 50, 60, 50, 120)
        Event.ERROR -> longArrayOf(0, 80)
    }

    /** Total durasi pola dalam ms. */
    fun totalMs(event: Event): Long = pattern(event).sum()

    /** Pola dengan kekuatan [strength] 0..1 yang menskalakan durasi hidup. */
    fun scaled(event: Event, strength: Float): LongArray {
        val s = strength.coerceIn(0f, 1f)
        return pattern(event).mapIndexed { i, v ->
            if (i % 2 == 1) maxOf(1L, (v * s).toLong()) else v
        }.toLongArray()
    }
}
