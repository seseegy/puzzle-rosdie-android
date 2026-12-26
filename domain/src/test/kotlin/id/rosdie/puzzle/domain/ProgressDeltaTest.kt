package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ProgressDelta
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressDeltaTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ProgressDelta.delta(3,7) == 4)
        assertTrue(ProgressDelta.label(7,3) == "DOWN")
        assertTrue(ProgressDelta.label(5,5) == "FLAT")
        assertTrue(ProgressDelta.points(3,7) == 100)
        assertTrue(ProgressDelta.points(7,3) == 0)
    }
}
