package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.KeyboardControls
import org.junit.Assert.assertTrue
import org.junit.Test

class KeyboardControlsTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(KeyboardControls.directionFor("w") == KeyboardControls.Direction.UP)
        assertTrue(KeyboardControls.directionFor("ArrowRight") == KeyboardControls.Direction.RIGHT)
        assertTrue(KeyboardControls.directionFor("x") == null)
        assertTrue(KeyboardControls.tileIndexToMove(4, 3, KeyboardControls.Direction.UP) == 7)
        assertTrue(KeyboardControls.tileIndexToMove(0, 3, KeyboardControls.Direction.DOWN) == -1)
        assertTrue(KeyboardControls.tileIndexToMove(4, 3, KeyboardControls.Direction.LEFT) == 5)
        assertTrue(KeyboardControls.isUndoKey("z"))
        assertTrue(KeyboardControls.isPauseKey("Escape"))
    }
}
