package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TargetPattern
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TargetPatternTest {
    @Test
    fun `checker wants even on dark cells`() {
        assertTrue(TargetPattern.wantsEven(TargetPattern.Pattern.CHECKER, 0, 3))
        assertFalse(TargetPattern.wantsEven(TargetPattern.Pattern.CHECKER, 1, 3))
        assertTrue(TargetPattern.wantsEven(TargetPattern.Pattern.STRIPES, 0, 3))
        assertFalse(TargetPattern.wantsEven(TargetPattern.Pattern.STRIPES, 3, 3))
    }

    @Test
    fun `match percent counts tiles`() {
        // board 2x2: even tiles on checker-even cells 0 and 3
        assertEquals(100, TargetPattern.matchPercent(
            TargetPattern.Pattern.CHECKER, listOf(2, 1, 3, 4), 2))
        assertEquals(0, TargetPattern.matchPercent(
            TargetPattern.Pattern.CHECKER, listOf(0, 0, 0, 0), 2))
    }
}
