package id.rosdie.puzzle.domain.model

/** Main tenang: skor tenang dari selesai santai. */
object CalmPlayPlan {
    fun score(solves: Int, hintsUsed: Int): Int =
        (solves.coerceAtLeast(0) * 20 - hintsUsed.coerceAtLeast(0) * 2).coerceAtLeast(0)
    fun label(solves: Int, hintsUsed: Int): String = when {
        score(solves, hintsUsed) >= 100 -> "PEACEFUL"; score(solves, hintsUsed) >= 40 -> "CALM"; else -> "START"
    }
}
