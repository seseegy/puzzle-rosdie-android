package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BlindMode
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BlindModeTest {

    @Test
    fun `numbers stay visible before the first move`() {
        assertFalse(BlindMode.shouldHideNumbers(enabled = true, moves = 0, finished = false))
    }

    @Test
    fun `numbers hide after the first move when enabled`() {
        assertTrue(BlindMode.shouldHideNumbers(enabled = true, moves = 1, finished = false))
        assertTrue(BlindMode.shouldHideNumbers(enabled = true, moves = 120, finished = false))
        assertTrue(BlindMode.isActive(enabled = true, moves = 3, finished = false))
    }

    @Test
    fun `numbers return when the game finishes`() {
        assertFalse(BlindMode.shouldHideNumbers(enabled = true, moves = 120, finished = true))
    }

    @Test
    fun `disabled blind mode never hides numbers`() {
        assertFalse(BlindMode.shouldHideNumbers(enabled = false, moves = 120, finished = false))
        assertFalse(BlindMode.isActive(enabled = false, moves = 120, finished = false))
    }
}
