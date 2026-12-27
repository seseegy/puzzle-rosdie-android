package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SolverHintRank
import org.junit.Assert.assertTrue
import org.junit.Test

class SolverHintRankTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(SolverHintRank.rank(95) == "BEST")
        assertTrue(SolverHintRank.rank(75) == "GOOD")
        assertTrue(SolverHintRank.rank(20) == "WEAK")
        assertTrue(SolverHintRank.stars(100) == 5)
        assertTrue(SolverHintRank.stars(95) == 4)
        assertTrue(SolverHintRank.isBest(90))
    }
}
