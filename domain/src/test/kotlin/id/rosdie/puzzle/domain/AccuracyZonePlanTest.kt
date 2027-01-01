package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.AccuracyZonePlan
import org.junit.Assert.assertTrue
import org.junit.Test

class AccuracyZonePlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(AccuracyZonePlan.percent(9, 10) == 90)
        assertTrue(AccuracyZonePlan.zone(9, 10) == "SHARP")
        assertTrue(AccuracyZonePlan.zone(7, 10) == "GOOD")
        assertTrue(AccuracyZonePlan.percent(1, 0) == 0)
    }
}
