package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.MoveEfficiency
import id.rosdie.puzzle.domain.model.MoveEfficiency.Grade
import org.junit.Assert.assertEquals
import org.junit.Test

class MoveEfficiencyTest {

    @Test
    fun `ratio compares to optimal`() {
        assertEquals(1f, MoveEfficiency.ratio(40, 40), 0.001f)
        assertEquals(0.5f, MoveEfficiency.ratio(80, 40), 0.001f)
        assertEquals(0f, MoveEfficiency.ratio(0, 40), 0.001f)
    }

    @Test
    fun `grades follow ratio bands`() {
        assertEquals(Grade.PERFECT, MoveEfficiency.grade(40, 40))
        assertEquals(Grade.GREAT, MoveEfficiency.grade(50, 40))
        assertEquals(Grade.GOOD, MoveEfficiency.grade(70, 40))
        assertEquals(Grade.FAIR, MoveEfficiency.grade(100, 40))
        assertEquals(Grade.LONG, MoveEfficiency.grade(200, 40))
        assertEquals(Grade.LONG, MoveEfficiency.grade(0, 0))
    }

    @Test
    fun `extra moves never negative`() {
        assertEquals(10, MoveEfficiency.extraMoves(50, 40))
        assertEquals(0, MoveEfficiency.extraMoves(30, 40))
    }
}
