package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.InteractiveTutorial
import id.rosdie.puzzle.domain.model.InteractiveTutorial.Step
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class InteractiveTutorialTest {

    @Test
    fun `steps advance in order`() {
        assertEquals(Step.MOVE_TILE, InteractiveTutorial.next(Step.WELCOME))
        assertEquals(Step.FINISH, InteractiveTutorial.next(Step.UNDO_MOVE))
        assertNull(InteractiveTutorial.next(Step.FINISH))
    }

    @Test
    fun `progress and skip rules`() {
        assertEquals(1f, InteractiveTutorial.progress(Step.FINISH), 0.001f)
        assertTrue(InteractiveTutorial.progress(Step.WELCOME) < 0.2f)
        assertFalse(InteractiveTutorial.canSkip(Step.MOVE_TILE))
        assertTrue(InteractiveTutorial.canSkip(Step.USE_HINT))
    }

    @Test
    fun `satisfaction follows player actions`() {
        assertFalse(InteractiveTutorial.isSatisfied(Step.MOVE_TILE, 0, 0, 0, 0, false))
        assertTrue(InteractiveTutorial.isSatisfied(Step.MOVE_TILE, 1, 0, 0, 0, false))
        assertTrue(InteractiveTutorial.isSatisfied(Step.PLACE_ROW, 9, 3, 0, 0, false))
        assertFalse(InteractiveTutorial.isSatisfied(Step.FINISH, 9, 8, 1, 1, false))
        assertTrue(InteractiveTutorial.isSatisfied(Step.FINISH, 9, 8, 1, 1, true))
    }
}
