package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.PuzzleState
import org.junit.Assert.assertEquals
import org.junit.Test

class PuzzleStateTest {

    @Test
    fun `solved board has full progress and all rows complete`() {
        val s = PuzzleState.solved(4)
        assertEquals(15, s.correctCount)
        assertEquals(100, s.progressPercent)
        assertEquals(listOf(0, 1, 2, 3), s.completedRows())
    }

    @Test
    fun `first row complete counts progress`() {
        // Baris pertama benar, sisanya acak (tetap permutasi valid).
        val s = PuzzleState.of(3, listOf(1, 2, 3, 4, 0, 6, 7, 5, 8))
        assertEquals(listOf(0), s.completedRows())
        assertEquals(6, s.correctCount)
        assertEquals(75, s.progressPercent)
    }

    @Test
    fun `no row complete on scrambled board`() {
        val s = PuzzleState.of(3, listOf(2, 3, 1, 5, 6, 4, 8, 7, 0))
        assertEquals(emptyList<Int>(), s.completedRows())
        assertEquals(0, s.correctCount)
        assertEquals(0, s.progressPercent)
    }

    @Test
    fun `last row needs the blank at home`() {
        val almost = PuzzleState.of(2, listOf(1, 2, 0, 3))
        assertEquals(listOf(0), almost.completedRows())
        val solved = PuzzleState.of(2, listOf(1, 2, 3, 0))
        assertEquals(listOf(0, 1), solved.completedRows())
    }
}
