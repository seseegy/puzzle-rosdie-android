package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.DiagonalGlowPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class DiagonalGlowPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(DiagonalGlowPlan.glowPercent(2, 4) == 50)
        assertTrue(DiagonalGlowPlan.glowPercent(4, 4) == 100)
        assertTrue(DiagonalGlowPlan.glowPercent(1, 0) == 0)
        assertTrue(DiagonalGlowPlan.isFull(3, 3))
    }
}
