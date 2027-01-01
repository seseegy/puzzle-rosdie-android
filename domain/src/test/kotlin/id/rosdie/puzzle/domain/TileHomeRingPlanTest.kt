package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TileHomeRingPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class TileHomeRingPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(TileHomeRingPlan.percent(4, 8) == 50)
        assertTrue(TileHomeRingPlan.percent(8, 8) == 100)
        assertTrue(TileHomeRingPlan.label(8, 8) == "DONE")
        assertTrue(TileHomeRingPlan.label(1, 8) == "EARLY")
    }
}
