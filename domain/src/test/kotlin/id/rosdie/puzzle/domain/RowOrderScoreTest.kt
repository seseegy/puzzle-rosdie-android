package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.RowOrderScore
import org.junit.Assert.assertTrue
import org.junit.Test

class RowOrderScoreTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(RowOrderScore.orderedRows(listOf(1,2,3,4,5,6,7,8,0),3) == 2)
        assertTrue(RowOrderScore.points(listOf(1,2,3,4,5,6,7,8,0),3) == 100)
        assertTrue(RowOrderScore.orderedRows(listOf(1,2,3,0),2) == 1)
        assertTrue(RowOrderScore.orderedRows(listOf(2,1,4,3),2) == 0)
    }
}
