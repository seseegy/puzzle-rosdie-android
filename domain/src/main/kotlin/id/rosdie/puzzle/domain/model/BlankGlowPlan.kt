package id.rosdie.puzzle.domain.model

/** Cahaya sel kosong: denyut cahaya penanda kosong. */
object BlankGlowPlan {
    fun alphaPercent(phase: Int): Int = when (phase.coerceIn(0, 3)) { 0 -> 40; 1 -> 70; 2 -> 100; else -> 70 }
    fun nextPhase(phase: Int): Int = (phase + 1) % 4
}
