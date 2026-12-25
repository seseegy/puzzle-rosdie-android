package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.UndoRecovery
import org.junit.Assert.assertTrue
import org.junit.Test

class UndoRecoveryTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(UndoRecovery.gained(3, 7) == 4)
        assertTrue(UndoRecovery.gained(7, 3) == 0)
        assertTrue(UndoRecovery.isRecovered(3, 6) && !UndoRecovery.isRecovered(3, 5))
        assertTrue(UndoRecovery.points(3, 7) == 60)
        assertTrue(UndoRecovery.advice(2, 3, 7) == "RECOVERED")
        assertTrue(UndoRecovery.advice(12, 3, 4) == "PLAN_FIRST")
    }
}
