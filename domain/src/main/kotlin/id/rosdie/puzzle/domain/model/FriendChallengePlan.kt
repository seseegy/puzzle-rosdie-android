package id.rosdie.puzzle.domain.model

/** Tantangan teman: skor lawan skor teman. */
object FriendChallengePlan {
    fun margin(myScore: Int, friendScore: Int): Int = myScore - friendScore
    fun result(myScore: Int, friendScore: Int): String = when {
        margin(myScore, friendScore) > 0 -> "WIN"; margin(myScore, friendScore) < 0 -> "LOSE"; else -> "DRAW"
    }
    fun rematchSuggested(myScore: Int, friendScore: Int): Boolean =
        kotlin.math.abs(margin(myScore, friendScore)) <= 100
}
