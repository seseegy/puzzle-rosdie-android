package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SpiralOrderPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class SpiralOrderPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(SpiralOrderPlan.positions(3) == listOf(0,1,2,5,8,7,6,3,4))
        assertTrue(SpiralOrderPlan.positions(2) == listOf(0,1,3,2))
        assertTrue(SpiralOrderPlan.homeCount(listOf(1,2,3,4,5,6,7,8,0),3) == 8)
        assertTrue(SpiralOrderPlan.points(listOf(1,2,3,4,5,6,7,8,0),3) == 80)
    }
}
