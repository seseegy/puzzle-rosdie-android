package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.PracticeFocus
import org.junit.Assert.assertTrue
import org.junit.Test

class PracticeFocusTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(PracticeFocus.suggest(0, 3, 100, 50) == "SOLVER_STUDY")
        assertTrue(PracticeFocus.suggest(5, 0, 100, 50) == "PLANNING")
        assertTrue(PracticeFocus.suggest(0, 0, 700, 50) == "SPEED")
        assertTrue(PracticeFocus.suggest(0, 0, 100, 250) == "EFFICIENCY")
        assertTrue(PracticeFocus.suggest(0, 0, 100, 50) == "FREE_PLAY")
        assertTrue(PracticeFocus.minutes("SPEED") == 5)
    }
}
