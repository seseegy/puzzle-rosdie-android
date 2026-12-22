package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SymmetryScore
import org.junit.Assert.assertTrue
import org.junit.Test

class SymmetryScoreTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(SymmetryScore.percent(listOf(1,2,3,4,5,6,7,8,0), 3) == 66)
        assertTrue(SymmetryScore.label(listOf(1,2,3,4,5,6,7,8,0), 3) == "balanced")
        assertTrue(SymmetryScore.percent(listOf(3,2,1,6,5,4,9,8,7), 3) == 100)
        assertTrue(SymmetryScore.horizontalMatches(listOf(3,2,1,6,5,4,9,8,7), 3) == 3)
        assertTrue(SymmetryScore.percent(listOf(2,1,3,4,5,6,7,8,0), 3) < 100)
        assertTrue(SymmetryScore.percent(listOf(1,2), 3) == 0)
    }
}
