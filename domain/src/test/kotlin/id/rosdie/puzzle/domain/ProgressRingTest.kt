package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ProgressRing
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressRingTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ProgressRing.sweepDegrees(1, 4) == 90)
        assertTrue(ProgressRing.sweepDegrees(4, 4) == 360)
        assertTrue(ProgressRing.sweepDegrees(0, 4) == 0)
        assertTrue(ProgressRing.filledSegments(3, 4) == 9)
        assertTrue(ProgressRing.isFull(8, 8) && !ProgressRing.isFull(7, 8))
        assertTrue(ProgressRing.sweepDegrees(1, 0) == 0)
    }
}
