package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SnakeOrderPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class SnakeOrderPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(SnakeOrderPlan.positions(3) == listOf(0,1,2,5,4,3,6,7,8))
        assertTrue(SnakeOrderPlan.homeCount(listOf(1,2,3,4,5,6,7,8,0),3) == 8)
        assertTrue(SnakeOrderPlan.isComplete(listOf(1,2,3,4,5,6,7,8,0),3))
        assertTrue(!SnakeOrderPlan.isComplete(listOf(2,1,3,0),2))
    }
}
