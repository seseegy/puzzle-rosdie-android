package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.MainDiagonalPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class MainDiagonalPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(MainDiagonalPlan.homeCount(listOf(1,2,3,4,5,6,7,8,0),3) == 3)
        assertTrue(MainDiagonalPlan.percent(listOf(1,9,9,9,5,9,9,9,0),3) == 100)
        assertTrue(MainDiagonalPlan.isComplete(listOf(1,2,3,0),2))
        assertTrue(MainDiagonalPlan.homeCount(listOf(2,1,3,0),2) == 1)
    }
}
