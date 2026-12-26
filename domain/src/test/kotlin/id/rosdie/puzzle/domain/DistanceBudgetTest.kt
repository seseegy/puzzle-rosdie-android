package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.DistanceBudget
import org.junit.Assert.assertTrue
import org.junit.Test

class DistanceBudgetTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(DistanceBudget.totalDistance(listOf(1,2,3,4,5,6,7,8,0),3) == 0)
        assertTrue(DistanceBudget.totalDistance(listOf(2,1,3,0),2) == 2)
        assertTrue(DistanceBudget.remaining(listOf(2,1,3,0),2,10) == 8)
        assertTrue(DistanceBudget.isWithin(listOf(2,1,3,0),2,2))
    }
}
