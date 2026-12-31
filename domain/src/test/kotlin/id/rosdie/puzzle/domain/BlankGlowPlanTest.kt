package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BlankGlowPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class BlankGlowPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BlankGlowPlan.alphaPercent(2) == 100)
        assertTrue(BlankGlowPlan.alphaPercent(0) == 40)
        assertTrue(BlankGlowPlan.nextPhase(3) == 0)
        assertTrue(BlankGlowPlan.nextPhase(1) == 2)
    }
}
