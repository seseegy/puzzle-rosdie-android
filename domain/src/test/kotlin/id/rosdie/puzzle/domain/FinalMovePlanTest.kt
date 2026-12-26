package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.FinalMovePlan
import org.junit.Assert.assertTrue
import org.junit.Test

class FinalMovePlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(FinalMovePlan.isOneMoveAway(listOf(1,2,3,4,5,6,7,0,8),3))
        assertTrue(!FinalMovePlan.isOneMoveAway(listOf(1,2,3,4,5,6,7,8,0),3))
        assertTrue(FinalMovePlan.wrongTiles(listOf(1,2,3,0)) == 0)
        assertTrue(FinalMovePlan.label(listOf(1,2,0,3),2) == "ONE_LEFT")
    }
}
