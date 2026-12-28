package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ColumnOrderScore
import org.junit.Assert.assertTrue
import org.junit.Test

class ColumnOrderScoreTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ColumnOrderScore.orderedColumns(listOf(1,2,3,4,5,6,7,8,0),3) == 2)
        assertTrue(ColumnOrderScore.points(listOf(1,2,3,4,5,6,7,8,0),3) == 100)
        assertTrue(ColumnOrderScore.orderedColumns(listOf(1,2,3,0),2) == 1)
        assertTrue(ColumnOrderScore.orderedColumns(listOf(3,2,1,0),2) == 0)
    }
}
