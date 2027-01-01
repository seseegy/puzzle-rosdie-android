package id.rosdie.puzzle.domain.model

/** Rantai gerak: pengali dari gerak baik beruntun. */
object MoveChainPlan {
    fun multiplier(chain: Int): Int = when { chain >= 10 -> 4; chain >= 6 -> 3; chain >= 3 -> 2; else -> 1 }
    fun points(base: Int, chain: Int): Int = base.coerceAtLeast(0) * multiplier(chain)
}
