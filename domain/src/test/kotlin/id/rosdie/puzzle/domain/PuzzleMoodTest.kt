package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.PuzzleMood
import org.junit.Assert.assertTrue
import org.junit.Test

class PuzzleMoodTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(PuzzleMood.mood(40, 1) == "FLOW")
        assertTrue(PuzzleMood.mood(20, 3) == "FOCUSED")
        assertTrue(PuzzleMood.mood(8, 0) == "CALM")
        assertTrue(PuzzleMood.mood(2, 0) == "THINKING")
        assertTrue(PuzzleMood.mood(40, 12) == "FRUSTRATED")
        assertTrue(PuzzleMood.advice(40, 12) == "TAKE_BREAK")
        assertTrue(PuzzleMood.isPositive(8, 0) && !PuzzleMood.isPositive(40, 12))
    }
}
