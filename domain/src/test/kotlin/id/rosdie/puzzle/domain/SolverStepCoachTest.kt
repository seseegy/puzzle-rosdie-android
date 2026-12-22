package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SolverStepCoach
import org.junit.Assert.assertEquals
import org.junit.Test

class SolverStepCoachTest {
    @Test
    fun `move to home is best`() {
        assertEquals(SolverStepCoach.Reason.TO_HOME, SolverStepCoach.reason(5, 3, 4, 3))
        assertEquals(3, SolverStepCoach.quality(5, 3, 4, 3))
    }

    @Test
    fun `moving closer scores two`() {
        // tile 9 home index 8 on 3x3; from 0 to 1 moves closer
        assertEquals(2, SolverStepCoach.quality(9, 0, 1, 3))
        assertEquals(SolverStepCoach.Reason.OPEN_PATH, SolverStepCoach.reason(9, 0, 1, 3))
    }

    @Test
    fun `invalid input is safe`() {
        assertEquals(0, SolverStepCoach.quality(0, 0, 1, 3))
        assertEquals(SolverStepCoach.Reason.OPEN_PATH, SolverStepCoach.reason(1, 0, 1, 0))
    }
}
