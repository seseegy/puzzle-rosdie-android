package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SaveSlot
import id.rosdie.puzzle.domain.model.SaveSlots
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SaveSlotsTest {
    private fun slot(at: Long) = SaveSlot(listOf(1, 2, 3, 0), 5, 1000, at)

    @Test
    fun `empty slot is used first`() {
        assertEquals(0, SaveSlots.firstEmpty(listOf(null, null, null)))
        assertEquals(1, SaveSlots.firstEmpty(listOf(slot(10), null, null)))
        assertEquals(-1, SaveSlots.firstEmpty(listOf(slot(1), slot(2), slot(3))))
        assertEquals(1, SaveSlots.targetSlot(listOf(slot(10), null, slot(5))))
    }

    @Test
    fun `oldest slot is overwritten when full`() {
        assertEquals(1, SaveSlots.targetSlot(listOf(slot(30), slot(10), slot(20))))
        assertEquals(3, SaveSlots.filledCount(listOf(slot(1), slot(2), slot(3))))
        assertEquals(1, SaveSlots.filledCount(listOf(slot(1), null, null)))
    }

    @Test
    fun `validity checks fields`() {
        assertTrue(SaveSlots.isValid(slot(1)))
        assertFalse(SaveSlots.isValid(SaveSlot(emptyList(), 0, 0, 1)))
        assertFalse(SaveSlots.isValid(SaveSlot(listOf(1), -1, 0, 1)))
    }
}
