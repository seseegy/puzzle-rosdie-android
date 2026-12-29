package id.rosdie.puzzle.domain.model

/** Skor zen: poin dari langkah hemat tanpa tekanan waktu. */
object ZenScorePlan {
    fun score(moves: Int, size: Int): Int {
        if (moves <= 0 || size <= 0) return 0
        val base = size * size * 10
        return (base - moves).coerceAtLeast(10)
    }
    fun label(moves: Int, size: Int): String = when {
        moves <= 0 -> "NONE"; score(moves, size) >= 60 -> "CALM"; else -> "FLOW"
    }
}
