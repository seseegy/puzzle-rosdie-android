package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.WarmupPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class WarmupPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(WarmupPlan.sizes(4) == listOf(2, 3, 4))
        assertTrue(WarmupPlan.sizes(2) == listOf(2))
        assertTrue(WarmupPlan.warmupCount(5) == 3)
        assertTrue(WarmupPlan.estimatedMoves(4) == 26)
        assertTrue(WarmupPlan.sizes(9) == listOf(2, 3, 4, 5, 6))
    }
}
