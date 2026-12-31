package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.DailyCrownPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class DailyCrownPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(DailyCrownPlan.score(5, 10) == 200)
        assertTrue(DailyCrownPlan.label(5, 10) == "GOLD")
        assertTrue(DailyCrownPlan.label(2, 2) == "BRONZE")
        assertTrue(DailyCrownPlan.label(0, 0) == "NONE")
    }
}
