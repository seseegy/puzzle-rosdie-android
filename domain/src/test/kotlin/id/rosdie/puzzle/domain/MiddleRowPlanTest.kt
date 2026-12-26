package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.MiddleRowPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class MiddleRowPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(MiddleRowPlan.middleRow(3) == 1)
        assertTrue(MiddleRowPlan.middleRow(4) == 2)
        assertTrue(MiddleRowPlan.homeCount(listOf(1,2,3,4,5,6,7,8,0),3) == 3)
        assertTrue(MiddleRowPlan.percent(listOf(1,2,3,4,9,6,7,8,0),3) == 66)
        assertTrue(MiddleRowPlan.isComplete(listOf(1,2,3,4,5,6,7,8,0),3))
    }
}
