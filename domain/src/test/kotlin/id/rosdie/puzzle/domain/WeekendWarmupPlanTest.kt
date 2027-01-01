package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.WeekendWarmupPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class WeekendWarmupPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(WeekendWarmupPlan.reward(2) == 60)
        assertTrue(WeekendWarmupPlan.reward(9) == 150)
        assertTrue(WeekendWarmupPlan.label(5) == "WARM")
        assertTrue(WeekendWarmupPlan.remaining(3) == 2)
    }
}
