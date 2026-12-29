package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.OuterRingPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class OuterRingPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(OuterRingPlan.indices(3) == listOf(0,1,2,3,5,6,7,8))
        assertTrue(OuterRingPlan.homeCount(listOf(1,2,3,4,5,6,7,8,0),3) == 8)
        assertTrue(OuterRingPlan.percent(listOf(1,2,3,4,5,6,7,8,0),3) == 100)
        assertTrue(OuterRingPlan.indices(0).isEmpty())
    }
}
