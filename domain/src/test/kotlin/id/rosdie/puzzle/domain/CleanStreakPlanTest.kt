package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.CleanStreakPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class CleanStreakPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(CleanStreakPlan.bonus(20) == 120)
        assertTrue(CleanStreakPlan.label(35) == "FLAWLESS")
        assertTrue(CleanStreakPlan.label(7) == "CLEAN")
        assertTrue(CleanStreakPlan.nextMilestone(10) == 15)
        assertTrue(CleanStreakPlan.nextMilestone(40) == 40)
    }
}
