package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.CheckerPatternScore
import org.junit.Assert.assertTrue
import org.junit.Test

class CheckerPatternScoreTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(CheckerPatternScore.evenHome(listOf(1,2,3,4,5,6,7,8,0),3) == 4)
        assertTrue(CheckerPatternScore.points(listOf(1,2,3,4,5,6,7,8,0),3) == 60)
        assertTrue(CheckerPatternScore.label(listOf(1,2,3,4,5,6,7,8,0),3) == "HALF")
        assertTrue(CheckerPatternScore.evenHome(listOf(2,1,4,3,0),3) == 0)
    }
}
