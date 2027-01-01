package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BoardOrderRingPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class BoardOrderRingPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BoardOrderRingPlan.orderedPairs(listOf(1,2,3,0)) == 2)
        assertTrue(BoardOrderRingPlan.percent(listOf(1,2,3,4)) == 100)
        assertTrue(BoardOrderRingPlan.orderedPairs(listOf(4,3,2,1)) == 0)
        assertTrue(BoardOrderRingPlan.percent(listOf(1)) == 0)
    }
}
