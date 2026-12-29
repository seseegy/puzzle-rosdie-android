package id.rosdie.puzzle.domain.model

/** Peringkat teman: posisi dari daftar skor teman. */
object FriendRankPlan {
    fun rank(myScore: Int, friendScores: List<Int>): Int =
        1 + friendScores.count { it > myScore }
    fun isTop(myScore: Int, friendScores: List<Int>): Boolean = rank(myScore, friendScores) == 1
    fun gapToTop(myScore: Int, friendScores: List<Int>): Int {
        val top = friendScores.maxOrNull() ?: return 0
        return (top - myScore).coerceAtLeast(0)
    }
}
