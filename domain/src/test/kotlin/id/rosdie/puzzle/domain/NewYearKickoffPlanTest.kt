package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.NewYearKickoffPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class NewYearKickoffPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(NewYearKickoffPlan.reward(2) == 100)
        assertTrue(NewYearKickoffPlan.reward(10) == 300)
        assertTrue(NewYearKickoffPlan.label(0) == "READY")
        assertTrue(NewYearKickoffPlan.remaining(4) == 2)
    }
}
