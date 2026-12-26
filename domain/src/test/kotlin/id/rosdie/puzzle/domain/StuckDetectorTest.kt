package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.StuckDetector
import org.junit.Assert.assertTrue
import org.junit.Test

class StuckDetectorTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(StuckDetector.repeats(listOf(1,2,1,2,1),5) == 3)
        assertTrue(StuckDetector.isStuck(listOf(1,2,1,2,1,2,1,2)))
        assertTrue(!StuckDetector.isStuck(listOf(1,2,3,4,5,6,7,8)))
        assertTrue(StuckDetector.advice(listOf(1,2,3)) == "KEEP_GOING")
    }
}
