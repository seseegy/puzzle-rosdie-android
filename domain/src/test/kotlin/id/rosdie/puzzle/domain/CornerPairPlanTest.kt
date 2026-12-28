package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.CornerPairPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class CornerPairPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(CornerPairPlan.homeCorners(listOf(1,2,3,4,5,6,7,8,0),3) == 4)
        assertTrue(CornerPairPlan.pairs(listOf(1,2,3,4,5,6,7,8,0),3) == 2)
        assertTrue(CornerPairPlan.points(listOf(1,2,3,0),2) == 140)
        assertTrue(CornerPairPlan.homeCorners(listOf(2,1,4,3),2) == 0)
    }
}
