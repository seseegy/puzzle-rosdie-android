package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.CornerGlowPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class CornerGlowPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(CornerGlowPlan.glowPercent(2) == 50)
        assertTrue(CornerGlowPlan.glowPercent(9) == 100)
        assertTrue(CornerGlowPlan.isFull(4))
        assertTrue(CornerGlowPlan.label(0) == "DARK")
    }
}
