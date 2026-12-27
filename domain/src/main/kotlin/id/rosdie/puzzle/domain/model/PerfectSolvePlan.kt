package id.rosdie.puzzle.domain.model

/** Selesai sempurna: tanpa urung, petunjuk, salah. */
object PerfectSolvePlan {
    fun isPerfect(undos: Int, hints: Int, mistakes: Int): Boolean =
        undos <= 0 && hints <= 0 && mistakes <= 0
    fun bonus(undos: Int, hints: Int, mistakes: Int): Int =
        if (isPerfect(undos, hints, mistakes)) 500 else 0
    fun label(undos: Int, hints: Int, mistakes: Int): String = when {
        isPerfect(undos, hints, mistakes) -> "PERFECT"
        undos + hints + mistakes <= 2 -> "CLEAN"; else -> "NORMAL"
    }
}
