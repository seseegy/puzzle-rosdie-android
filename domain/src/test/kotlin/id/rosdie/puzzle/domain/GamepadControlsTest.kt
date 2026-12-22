package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.GamepadControls
import org.junit.Assert.assertTrue
import org.junit.Test

class GamepadControlsTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(GamepadControls.actionFor("DPAD_LEFT") == GamepadControls.Action.MOVE_LEFT)
        assertTrue(GamepadControls.actionFor("BUTTON_Y") == GamepadControls.Action.HINT)
        assertTrue(GamepadControls.actionFor("BUTTON_Z") == GamepadControls.Action.NONE)
        assertTrue(GamepadControls.repeatDelayMs(0) == 400)
        assertTrue(GamepadControls.repeatDelayMs(2000) == 90)
        assertTrue(GamepadControls.repeatsFor(0) == 1)
        assertTrue(GamepadControls.repeatsFor(1200) == 5)
        assertTrue(GamepadControls.isMove(GamepadControls.Action.MOVE_UP))
        assertTrue(!GamepadControls.isMove(GamepadControls.Action.PAUSE))
    }
}
