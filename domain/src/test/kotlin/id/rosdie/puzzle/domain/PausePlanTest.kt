package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.PausePlan
import org.junit.Assert.assertTrue
import org.junit.Test

class PausePlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(PausePlan.resumeCountdown(5) == 0)
        assertTrue(PausePlan.resumeCountdown(30) == 3)
        assertTrue(PausePlan.resumeCountdown(120) == 5)
        assertTrue(PausePlan.canPause(10, false))
    }
}
