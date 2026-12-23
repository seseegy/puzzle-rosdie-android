package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BoardRegions
import org.junit.Assert.assertTrue
import org.junit.Test

class BoardRegionsTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BoardRegions.quadrantPercent((1..15).toList() + 0, 4, 0) == 100)
        assertTrue(BoardRegions.quadrantPercent(listOf(2, 1) + (3..15).toList() + 0, 4, 0) == 50)
        assertTrue(BoardRegions.quadrantPercent((1..15).toList() + 0, 4, 3) == 100)
        assertTrue(BoardRegions.weakestQuadrant((1..15).toList() + 0, 4) == 0)
        assertTrue(BoardRegions.quadrantPercent(listOf(1, 2, 3, 0), 2, 0) == 100)
        assertTrue(BoardRegions.quadrantPercent(listOf(1, 2, 3, 0), 2, 9) == 0)
    }
}
