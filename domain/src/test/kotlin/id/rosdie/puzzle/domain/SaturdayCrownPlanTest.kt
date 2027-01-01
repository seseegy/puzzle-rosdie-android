package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SaturdayCrownPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class SaturdayCrownPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(SaturdayCrownPlan.score(6, 10) == 250)
        assertTrue(SaturdayCrownPlan.label(6, 10) == "GOLD")
        assertTrue(SaturdayCrownPlan.label(2, 0) == "BRONZE")
        assertTrue(SaturdayCrownPlan.label(0, 0) == "NONE")
    }
}
