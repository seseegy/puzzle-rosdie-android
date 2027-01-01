package id.rosdie.puzzle.domain.model

/** Rantai petunjuk: biaya naik tiap petunjuk beruntun. */
object HintChainPlan {
    fun cost(chain: Int): Int = 5 + chain.coerceAtLeast(0) * 5
    fun totalCost(hints: Int): Int {
        var sum = 0
        for (i in 0 until hints.coerceAtLeast(0)) sum += cost(i)
        return sum
    }
}
