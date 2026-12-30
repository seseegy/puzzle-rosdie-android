package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.DailyMarkerPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class DailyMarkerPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(DailyMarkerPlan.marker(-2, 1) == "DONE")
        assertTrue(DailyMarkerPlan.marker(0, 0) == "TODAY")
        assertTrue(DailyMarkerPlan.marker(-1, 0) == "MISS")
        assertTrue(DailyMarkerPlan.marker(2, 0) == "FUTURE")
    }
}
