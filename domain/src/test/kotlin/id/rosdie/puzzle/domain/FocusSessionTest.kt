package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.FocusSession
import org.junit.Assert.assertTrue
import org.junit.Test

class FocusSessionTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(FocusSession.phaseAt(0) == FocusSession.Phase.FOCUS)
        assertTrue(FocusSession.phaseAt(26) == FocusSession.Phase.BREAK)
        assertTrue(FocusSession.minutesLeft(20) == 5)
        assertTrue(FocusSession.completedBlocks(25) == 1)
        assertTrue(FocusSession.completedBlocks(0) == 0)
        assertTrue(FocusSession.phaseAt(116) == FocusSession.Phase.LONG_BREAK)
    }
}
