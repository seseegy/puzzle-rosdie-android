package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.EnergySaverPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class EnergySaverPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(EnergySaverPlan.effectLevel(80) == 3)
        assertTrue(EnergySaverPlan.effectLevel(30) == 2)
        assertTrue(EnergySaverPlan.effectLevel(5) == 0)
        assertTrue(EnergySaverPlan.label(5) == "MINIMAL")
    }
}
