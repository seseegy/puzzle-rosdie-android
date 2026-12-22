package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SwapModeRules
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SwapModeRulesTest {
    @Test
    fun `limits by size`() {
        assertEquals(3, SwapModeRules.swapLimit(3))
        assertEquals(8, SwapModeRules.swapLimit(6))
        assertTrue(SwapModeRules.canSwap(2, 3))
        assertFalse(SwapModeRules.canSwap(3, 3))
    }

    @Test
    fun `swap exchanges tiles`() {
        assertEquals(listOf(3, 2, 1, 0), SwapModeRules.swap(listOf(1, 2, 3, 0), 0, 2))
        assertEquals(listOf(1, 2, 3, 0), SwapModeRules.swap(listOf(1, 2, 3, 0), 0, 9))
        assertEquals(75, SwapModeRules.swapCost(1))
    }
}
