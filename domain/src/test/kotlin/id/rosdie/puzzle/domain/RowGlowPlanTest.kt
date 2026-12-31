package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.RowGlowPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class RowGlowPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(RowGlowPlan.alphaPercent(0, 1) == 100)
        assertTrue(RowGlowPlan.alphaPercent(3, 2) == 40)
        assertTrue(RowGlowPlan.alphaPercent(0, 0) == 0)
        assertTrue(!RowGlowPlan.isVisible(9, 1))
    }
}
