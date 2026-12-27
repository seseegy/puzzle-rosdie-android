package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ColumnFirstPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class ColumnFirstPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ColumnFirstPlan.homeCount(listOf(1,2,3,4,5,6,7,8,0),3) == 3)
        assertTrue(ColumnFirstPlan.percent(listOf(1,2,3,9,5,6,7,8,0),3) == 66)
        assertTrue(ColumnFirstPlan.isComplete(listOf(1,2,3,4,5,6,7,8,0),3))
        assertTrue(!ColumnFirstPlan.isComplete(listOf(1,2,9,0),2))
    }
}
