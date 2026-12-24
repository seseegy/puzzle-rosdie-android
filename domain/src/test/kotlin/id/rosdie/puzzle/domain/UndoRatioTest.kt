package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.UndoRatio
import org.junit.Assert.assertTrue
import org.junit.Test

class UndoRatioTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(UndoRatio.percent(1, 4) == 25)
        assertTrue(UndoRatio.percent(0, 10) == 0)
        assertTrue(UndoRatio.style(0, 10) == "BOLD")
        assertTrue(UndoRatio.style(1, 20) == "CAREFUL")
        assertTrue(UndoRatio.style(1, 4) == "THINKING")
        assertTrue(UndoRatio.style(3, 4) == "EXPLORING")
    }
}
