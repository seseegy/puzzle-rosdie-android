package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.CornerChallenge
import org.junit.Assert.assertEquals
import org.junit.Test

class CornerChallengeTest {
    @Test
    fun `corners of 3x3`() {
        assertEquals(listOf(0, 2, 6, 8), CornerChallenge.cornerIndexes(3))
        assertEquals(listOf(1, 3, 7), CornerChallenge.cornerTiles(3))
        assertEquals(emptyList<Int>(), CornerChallenge.cornerIndexes(1))
    }

    @Test
    fun `score counts placed corners`() {
        val solved = listOf(1, 2, 3, 4, 5, 6, 7, 8, 0)
        assertEquals(3, CornerChallenge.placedCorners(solved, 3))
        assertEquals(750, CornerChallenge.score(solved, 3))
        val none = listOf(8, 7, 6, 5, 4, 3, 2, 1, 0)
        assertEquals(0, CornerChallenge.score(none, 3))
    }
}
