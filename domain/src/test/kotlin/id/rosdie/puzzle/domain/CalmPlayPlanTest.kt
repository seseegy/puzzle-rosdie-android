package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.CalmPlayPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class CalmPlayPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(CalmPlayPlan.score(5, 0) == 100)
        assertTrue(CalmPlayPlan.score(1, 20) == 0)
        assertTrue(CalmPlayPlan.label(5, 0) == "PEACEFUL")
        assertTrue(CalmPlayPlan.label(0, 0) == "START")
    }
}
