package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.PatternHunt
import org.junit.Assert.assertTrue
import org.junit.Test

class PatternHuntTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(PatternHunt.longestRun(listOf(1, 2, 3, 7, 8)) == 3)
        assertTrue(PatternHunt.longestRun(listOf(5, 4, 3)) == 1)
        assertTrue(PatternHunt.longestRun(emptyList()) == 0)
        assertTrue(PatternHunt.hasRun(listOf(2, 3, 4, 5), 4))
        assertTrue(!PatternHunt.hasRun(listOf(2, 4, 6), 2))
        assertTrue(PatternHunt.points(listOf(1, 2, 3, 4)) == 60)
    }
}
