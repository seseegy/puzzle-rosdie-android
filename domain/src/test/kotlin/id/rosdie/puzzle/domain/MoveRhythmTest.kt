package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.MoveRhythm
import org.junit.Assert.assertTrue
import org.junit.Test

class MoveRhythmTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(MoveRhythm.averageGapMs(listOf(500, 700, 600)) == 600)
        assertTrue(MoveRhythm.spreadMs(listOf(500, 900, 600)) == 400)
        assertTrue(MoveRhythm.grade(listOf(500, 600, 700)) == "STEADY")
        assertTrue(MoveRhythm.grade(listOf(100, 2000, 300)) == "BURSTY")
        assertTrue(MoveRhythm.grade(listOf(500)) == "MIXED")
        assertTrue(MoveRhythm.averageGapMs(emptyList()) == 0)
    }
}
