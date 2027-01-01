package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.StarSaverPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class StarSaverPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(StarSaverPlan.reward(12) == 40)
        assertTrue(StarSaverPlan.reward(4) == 0)
        assertTrue(StarSaverPlan.toNext(12) == 3)
        assertTrue(StarSaverPlan.toNext(10) == 5)
    }
}
