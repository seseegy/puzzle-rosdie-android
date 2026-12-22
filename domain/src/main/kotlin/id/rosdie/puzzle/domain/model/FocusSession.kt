package id.rosdie.puzzle.domain.model

/** Sesi fokus: blok bermain dan jeda, seperti teknik pomodoro. */
object FocusSession {

    const val FOCUS_MINUTES: Int = 25
    const val BREAK_MINUTES: Int = 5
    const val LONG_BREAK_MINUTES: Int = 15

    enum class Phase { FOCUS, BREAK, LONG_BREAK }

    /** Fase pada menit ke-[elapsedMinutes] dari awal sesi. */
    fun phaseAt(elapsedMinutes: Int): Phase {
        val cycle = FOCUS_MINUTES + BREAK_MINUTES
        val pos = elapsedMinutes.coerceAtLeast(0) % (cycle * 4)
        val block = pos / cycle
        val inside = pos % cycle
        if (inside < FOCUS_MINUTES) return Phase.FOCUS
        return if (block == 3) Phase.LONG_BREAK else Phase.BREAK
    }

    /** Sisa menit pada fase saat ini. */
    fun minutesLeft(elapsedMinutes: Int): Int {
        val cycle = FOCUS_MINUTES + BREAK_MINUTES
        val pos = elapsedMinutes.coerceAtLeast(0) % (cycle * 4)
        val inside = pos % cycle
        return if (inside < FOCUS_MINUTES) FOCUS_MINUTES - inside else cycle - inside
    }

    /** Jumlah blok fokus selesai dalam [elapsedMinutes]. */
    fun completedBlocks(elapsedMinutes: Int): Int {
        val cycle = FOCUS_MINUTES + BREAK_MINUTES
        val e = elapsedMinutes.coerceAtLeast(0)
        val fullCycles = e / cycle
        val inside = e % cycle
        return fullCycles + if (inside >= FOCUS_MINUTES) 1 else 0
    }
}
