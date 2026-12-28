package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.MoveMilestonePlan
import org.junit.Assert.assertTrue
import org.junit.Test

class MoveMilestonePlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(MoveMilestonePlan.nextMilestone(7) == 10)
        assertTrue(MoveMilestonePlan.remaining(7) == 3)
        assertTrue(MoveMilestonePlan.percent(5) == 50)
        assertTrue(MoveMilestonePlan.nextMilestone(120) == 170)
    }
}
