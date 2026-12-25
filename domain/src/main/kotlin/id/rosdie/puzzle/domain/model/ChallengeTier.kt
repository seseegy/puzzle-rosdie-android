package id.rosdie.puzzle.domain.model

/** Tingkat tantangan: skor sulit dari ukuran, batas gerakan, dan waktu. */
object ChallengeTier {

    /** Skor sulit. Papan besar dan batas ketat menaikkan skor. */
    fun difficultyScore(size: Int, moveLimit: Int, timeLimitSeconds: Int): Int {
        var score = size.coerceAtLeast(0) * 10
        if (moveLimit in 1..100) score += 30
        if (timeLimitSeconds in 1..300) score += 30
        return score
    }

    /** Label tingkat tantangan. */
    fun tier(size: Int, moveLimit: Int, timeLimitSeconds: Int): String = when {
        difficultyScore(size, moveLimit, timeLimitSeconds) >= 100 -> "EXTREME"
        difficultyScore(size, moveLimit, timeLimitSeconds) >= 70 -> "HARD"
        difficultyScore(size, moveLimit, timeLimitSeconds) >= 40 -> "MEDIUM"
        else -> "EASY"
    }

    /** Pengali poin tingkat ini. */
    fun multiplier(size: Int, moveLimit: Int, timeLimitSeconds: Int): Int = when (tier(size, moveLimit, timeLimitSeconds)) {
        "EXTREME" -> 4
        "HARD" -> 3
        "MEDIUM" -> 2
        else -> 1
    }
}
