package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BoardEntropy
import org.junit.Assert.assertTrue
import org.junit.Test

class BoardEntropyTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BoardEntropy.totalDistance(listOf(1,2,3,4,5,6,7,8,0), 3) == 0)
        assertTrue(BoardEntropy.label(listOf(1,2,3,4,5,6,7,8,0), 3) == "solved")
        assertTrue(BoardEntropy.totalDistance(listOf(2,1,3,4,5,6,7,8,0), 3) == 2)
        assertTrue(BoardEntropy.percent(listOf(8,7,6,5,4,3,2,1,0), 3) > 35)
        assertTrue(BoardEntropy.label(listOf(8,7,6,5,4,3,2,1,0), 3) == "wild")
        assertTrue(BoardEntropy.totalDistance(listOf(1,2), 3) == 0)
    }
}
