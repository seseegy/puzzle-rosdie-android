package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ComebackScore
import org.junit.Assert.assertTrue
import org.junit.Test

class ComebackScoreTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ComebackScore.recovery(2, 7) == 5)
        assertTrue(ComebackScore.recovery(7, 2) == 0)
        assertTrue(ComebackScore.points(2, 7) == 150)
        assertTrue(ComebackScore.isBigComeback(1, 6) && !ComebackScore.isBigComeback(4, 6))
        assertTrue(ComebackScore.label(0, 9) == "EPIC")
        assertTrue(ComebackScore.label(5, 6) == "NONE")
    }
}
