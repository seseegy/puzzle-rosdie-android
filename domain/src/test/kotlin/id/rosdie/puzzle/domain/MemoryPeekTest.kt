package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.MemoryPeek
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MemoryPeekTest {
    @Test
    fun `peek budget spends and stops`() {
        var p = MemoryPeek(1)
        assertTrue(p.canPeek())
        p = p.usePeek()
        assertEquals(0, p.peeksLeft)
        assertFalse(p.canPeek())
        assertEquals(0, p.usePeek().peeksLeft)
    }

    @Test
    fun `refill caps and size budgets`() {
        assertEquals(5, MemoryPeek(4).refill(9).peeksLeft)
        assertEquals(5, MemoryPeek.forSize(3).peeksLeft)
        assertEquals(2, MemoryPeek.forSize(6).peeksLeft)
    }
}
