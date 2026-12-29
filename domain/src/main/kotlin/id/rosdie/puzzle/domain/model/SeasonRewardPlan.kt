package id.rosdie.puzzle.domain.model

/** Hadiah musim: poin musim jadi tingkat hadiah. */
object SeasonRewardPlan {
    fun tier(points: Int): Int = when {
        points >= 1000 -> 4; points >= 600 -> 3; points >= 300 -> 2; points >= 100 -> 1; else -> 0
    }
    fun coins(points: Int): Int = tier(points) * 50
    fun nextTierPoints(points: Int): Int = when (tier(points)) {
        0 -> 100; 1 -> 300; 2 -> 600; 3 -> 1000; else -> points
    }
}
