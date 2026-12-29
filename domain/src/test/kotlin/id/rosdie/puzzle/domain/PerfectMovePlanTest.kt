package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.PerfectMovePlan
import org.junit.Assert.assertTrue
import org.junit.Test

class PerfectMovePlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(PerfectMovePlan.points(8, 10) == 80)
        assertTrue(PerfectMovePlan.points(1, 4) == 25)
        assertTrue(PerfectMovePlan.label(8, 10) == "PERFECT")
        assertTrue(PerfectMovePlan.label(0, 0) == "NONE")
    }
}
