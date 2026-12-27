package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.LastTilePlan
import org.junit.Assert.assertTrue
import org.junit.Test

class LastTilePlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(LastTilePlan.remaining(listOf(1,2,3,4,5,6,7,0,8)) == 1)
        assertTrue(LastTilePlan.isLastTile(listOf(1,2,3,4,5,6,7,0,8)))
        assertTrue(LastTilePlan.label(listOf(1,2,3,4,5,6,7,8,0)) == "SOLVED")
        assertTrue(LastTilePlan.label(listOf(2,1,4,3,0)) == "OPEN")
    }
}
