package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.UndoStreak
import org.junit.Assert.assertTrue
import org.junit.Test

class UndoStreakTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(UndoStreak.bonus(25) == 100)
        assertTrue(UndoStreak.label(45) == "BOLD")
        assertTrue(UndoStreak.label(10) == "CALM")
        assertTrue(UndoStreak.isBold(40))
        assertTrue(!UndoStreak.isBold(39))
    }
}
