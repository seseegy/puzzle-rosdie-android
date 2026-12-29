package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.EnergyRefillPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class EnergyRefillPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(EnergyRefillPlan.energyAfter(35, 5) == 3)
        assertTrue(EnergyRefillPlan.energyAfter(90, 5) == 5)
        assertTrue(EnergyRefillPlan.minutesToFull(2, 5) == 30)
        assertTrue(EnergyRefillPlan.minutesToFull(5, 5) == 0)
    }
}
