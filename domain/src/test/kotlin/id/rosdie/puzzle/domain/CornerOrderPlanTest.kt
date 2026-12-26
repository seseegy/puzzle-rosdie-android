package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.CornerOrderPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class CornerOrderPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(CornerOrderPlan.homeCorners(listOf(1,2,3,4,5,6,7,8,0),3) == listOf(0,2,6,8))
        assertTrue(CornerOrderPlan.remaining(listOf(1,2,3,4,5,6,7,8,0),3) == 0)
        assertTrue(CornerOrderPlan.points(listOf(1,2,3,4),2) == 160)
        assertTrue(CornerOrderPlan.isComplete(listOf(1,2,3,4,5,6,7,8,0),3))
        assertTrue(!CornerOrderPlan.isComplete(listOf(2,1,3,0),2))
    }
}
