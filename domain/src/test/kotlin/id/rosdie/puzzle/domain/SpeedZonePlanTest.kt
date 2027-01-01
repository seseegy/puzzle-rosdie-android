package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SpeedZonePlan
import org.junit.Assert.assertTrue
import org.junit.Test

class SpeedZonePlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(SpeedZonePlan.zone(60) == "FAST")
        assertTrue(SpeedZonePlan.zone(30) == "STEADY")
        assertTrue(SpeedZonePlan.zone(5) == "CALM")
        assertTrue(SpeedZonePlan.bonus(60) == 50)
    }
}
