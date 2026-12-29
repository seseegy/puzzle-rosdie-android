package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ZenScorePlan
import org.junit.Assert.assertTrue
import org.junit.Test

class ZenScorePlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ZenScorePlan.score(20, 3) == 70)
        assertTrue(ZenScorePlan.score(200, 3) == 10)
        assertTrue(ZenScorePlan.label(20, 3) == "CALM")
        assertTrue(ZenScorePlan.score(0, 3) == 0)
    }
}
