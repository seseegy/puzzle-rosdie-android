package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BlankTravelPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class BlankTravelPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BlankTravelPlan.extra(100,80) == 20)
        assertTrue(BlankTravelPlan.efficiency(100,80) == 80)
        assertTrue(BlankTravelPlan.label(100,95) == "DIRECT")
        assertTrue(BlankTravelPlan.label(100,50) == "WANDERING")
        assertTrue(BlankTravelPlan.efficiency(0,10) == 0)
    }
}
