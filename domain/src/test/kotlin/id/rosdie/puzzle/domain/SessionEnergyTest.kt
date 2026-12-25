package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SessionEnergy
import org.junit.Assert.assertTrue
import org.junit.Test

class SessionEnergyTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(SessionEnergy.energy(0, 0) == 100)
        assertTrue(SessionEnergy.energy(30, 2) == 80)
        assertTrue(SessionEnergy.energy(200, 0) == 0)
        assertTrue(SessionEnergy.label(10, 0) == "FRESH")
        assertTrue(SessionEnergy.label(90, 0) == "REST")
        assertTrue(SessionEnergy.shouldRest(90, 0) && !SessionEnergy.shouldRest(10, 0))
    }
}
