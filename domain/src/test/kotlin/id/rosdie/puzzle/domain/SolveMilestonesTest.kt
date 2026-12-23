package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SolveMilestones
import org.junit.Assert.assertTrue
import org.junit.Test

class SolveMilestonesTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(SolveMilestones.reached(10) == 3)
        assertTrue(SolveMilestones.reached(0) == 0)
        assertTrue(SolveMilestones.next(10) == 25)
        assertTrue(SolveMilestones.next(1000) == -1)
        assertTrue(SolveMilestones.remaining(10) == 15)
        assertTrue(SolveMilestones.progressPercent(10) == 0)
        assertTrue(SolveMilestones.progressPercent(17) == 46)
        assertTrue(SolveMilestones.progressPercent(1000) == 100)
    }
}
