package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.PerfectSolvePlan
import org.junit.Assert.assertTrue
import org.junit.Test

class PerfectSolvePlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(PerfectSolvePlan.isPerfect(0,0,0))
        assertTrue(!PerfectSolvePlan.isPerfect(1,0,0))
        assertTrue(PerfectSolvePlan.bonus(0,0,0) == 500)
        assertTrue(PerfectSolvePlan.label(1,1,0) == "CLEAN")
        assertTrue(PerfectSolvePlan.label(5,5,5) == "NORMAL")
    }
}
