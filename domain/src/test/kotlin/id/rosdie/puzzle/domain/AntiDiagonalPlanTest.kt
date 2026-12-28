package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.AntiDiagonalPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class AntiDiagonalPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(AntiDiagonalPlan.homeCount(listOf(1,2,3,4,5,6,7,8,0),3) == 3)
        assertTrue(AntiDiagonalPlan.points(listOf(1,2,3,4,5,6,7,8,0),3) == 120)
        assertTrue(AntiDiagonalPlan.isComplete(listOf(1,2,3,0),2))
        assertTrue(AntiDiagonalPlan.homeCount(listOf(1,9,3,0),2) == 1)
    }
}
