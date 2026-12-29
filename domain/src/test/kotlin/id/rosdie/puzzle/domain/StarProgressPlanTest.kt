package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.StarProgressPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class StarProgressPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(StarProgressPlan.nextMilestone(7) == 10)
        assertTrue(StarProgressPlan.remaining(7) == 3)
        assertTrue(StarProgressPlan.percent(5) == 50)
        assertTrue(StarProgressPlan.nextMilestone(120) == 170)
    }
}
