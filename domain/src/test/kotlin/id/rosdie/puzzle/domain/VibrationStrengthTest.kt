package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.VibrationStrength
import org.junit.Assert.assertTrue
import org.junit.Test

class VibrationStrengthTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(VibrationStrength.baseMillis("WIN") == 120)
        assertTrue(VibrationStrength.baseMillis("UNKNOWN") == 0)
        assertTrue(VibrationStrength.millis("HOME", 2) == 30)
        assertTrue(VibrationStrength.millis("HOME", 0) == 0)
        assertTrue(VibrationStrength.millis("WIN", 3) == 180)
        assertTrue(VibrationStrength.isEnabled(1) && !VibrationStrength.isEnabled(0))
    }
}
