package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.GemSaverPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class GemSaverPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(GemSaverPlan.freeHints(7) == 2)
        assertTrue(GemSaverPlan.freeHints(30) == 6)
        assertTrue(GemSaverPlan.gemsLeft(7) == 1)
        assertTrue(GemSaverPlan.freeHints(2) == 0)
    }
}
