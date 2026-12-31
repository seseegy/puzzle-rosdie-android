package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ColumnGlowPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class ColumnGlowPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ColumnGlowPlan.alphaPercent(1, 1) == 80)
        assertTrue(ColumnGlowPlan.alphaPercent(1, 0) == 0)
        assertTrue(ColumnGlowPlan.bonus(2) == 60)
        assertTrue(ColumnGlowPlan.bonus(0) == 0)
    }
}
