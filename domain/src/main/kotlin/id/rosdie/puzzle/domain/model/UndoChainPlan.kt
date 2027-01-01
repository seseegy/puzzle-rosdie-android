package id.rosdie.puzzle.domain.model

/** Rantai urung: potongan naik tiap urung beruntun. */
object UndoChainPlan {
    fun penalty(chain: Int): Int = chain.coerceAtLeast(0) * 10
    fun label(chain: Int): String = when { chain >= 5 -> "HEAVY"; chain >= 2 -> "LIGHT"; else -> "CLEAN" }
}
