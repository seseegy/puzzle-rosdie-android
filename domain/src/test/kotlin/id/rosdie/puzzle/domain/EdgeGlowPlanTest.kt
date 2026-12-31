package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.EdgeGlowPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class EdgeGlowPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(EdgeGlowPlan.glowPercent(4, 8) == 50)
        assertTrue(EdgeGlowPlan.glowPercent(8, 8) == 100)
        assertTrue(EdgeGlowPlan.glowPercent(1, 0) == 0)
        assertTrue(EdgeGlowPlan.isFull(8, 8))
    }
}
