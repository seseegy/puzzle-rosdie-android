package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TileLock
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TileLockTest {

    @Test
    fun `home tiles lock`() {
        assertEquals(setOf(0, 1, 3, 5, 6, 7), TileLock.lockedIndices(listOf(1, 2, 5, 4, 3, 6, 7, 8, 0)))
        assertEquals(emptySet<Int>(), TileLock.lockedIndices(listOf(2, 3, 1, 0)))
    }

    @Test
    fun `locked and blank tiles cannot move`() {
        val b = listOf(1, 2, 5, 4, 3, 6, 7, 8, 0)
        assertFalse(TileLock.canMove(b, 0))
        assertTrue(TileLock.canMove(b, 2))
        assertFalse(TileLock.canMove(b, 8))
        assertFalse(TileLock.canMove(b, 99))
    }

    @Test
    fun `all locked means solved`() {
        assertTrue(TileLock.allLocked(listOf(1, 2, 3, 0)))
        assertFalse(TileLock.allLocked(listOf(1, 2, 0, 3)))
    }
}
