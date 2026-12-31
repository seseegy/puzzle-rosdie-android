package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.StreakShieldPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class StreakShieldPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(StreakShieldPlan.shields(14) == 2)
        assertTrue(StreakShieldPlan.shields(100) == 3)
        assertTrue(StreakShieldPlan.canShield(14, 1))
        assertTrue(!StreakShieldPlan.canShield(3, 0))
    }
}
