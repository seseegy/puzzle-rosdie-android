package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.FogMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FogModeTest {

    @Test
    fun `manhattan distance`() {
        assertEquals(0, FogMode.manhattan(4, 4, 3))
        assertEquals(2, FogMode.manhattan(0, 8, 3) - 2)
        assertEquals(4, FogMode.manhattan(0, 8, 3))
    }

    @Test
    fun `visible set follows radius`() {
        assertEquals(setOf(4), FogMode.visibleIndices(4, 3, 0))
        assertEquals(setOf(1, 3, 4, 5, 7), FogMode.visibleIndices(4, 3, 1))
        assertEquals(9, FogMode.visibleIndices(4, 3, 9).size)
    }

    @Test
    fun `visibility check`() {
        assertTrue(FogMode.isVisible(5, 4, 3, 1))
        assertFalse(FogMode.isVisible(0, 4, 3, 1))
    }
}
