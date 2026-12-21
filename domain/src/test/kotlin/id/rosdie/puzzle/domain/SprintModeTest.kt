package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SprintMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SprintModeTest {

    @Test
    fun `limits grow with size`() {
        assertTrue(SprintMode.moveLimit(3) < SprintMode.moveLimit(4))
        assertTrue(SprintMode.moveLimit(4) < SprintMode.moveLimit(6))
    }

    @Test
    fun `remaining and failure`() {
        assertEquals(5, SprintMode.remaining(3, 40))
        assertEquals(0, SprintMode.remaining(3, 99))
        assertTrue(SprintMode.failed(3, 45, false))
        assertFalse(SprintMode.failed(3, 45, true))
        assertFalse(SprintMode.failed(3, 10, false))
    }

    @Test
    fun `stars follow leftover`() {
        assertEquals(3, SprintMode.stars(3, 20, true))
        assertEquals(2, SprintMode.stars(3, 33, true))
        assertEquals(1, SprintMode.stars(3, 44, true))
        assertEquals(0, SprintMode.stars(3, 20, false))
    }
}
