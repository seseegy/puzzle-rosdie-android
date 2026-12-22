package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.RainbowTrail
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RainbowTrailTest {
    @Test
    fun `colors and alpha fade`() {
        assertEquals(0xFFFF0000, RainbowTrail.color(0))
        assertEquals(RainbowTrail.color(6), RainbowTrail.color(99))
        assertEquals(255, RainbowTrail.alpha(0))
        assertTrue(RainbowTrail.alpha(1) > RainbowTrail.alpha(3))
        assertEquals(0, RainbowTrail.alpha(7))
    }

    @Test
    fun `push keeps newest first`() {
        assertEquals(listOf(5, 3, 1), RainbowTrail.push(listOf(3, 1), 5))
        assertEquals(listOf(3, 1), RainbowTrail.push(listOf(3, 1), 3))
        assertEquals(7, RainbowTrail.push((1..7).toList(), 9).size)
    }
}
