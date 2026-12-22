package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BoardSizeQuickSwitch
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BoardSizeQuickSwitchTest {
    @Test
    fun `cycle wraps around`() {
        assertEquals(5, BoardSizeQuickSwitch.next(4))
        assertEquals(2, BoardSizeQuickSwitch.next(6))
        assertEquals(6, BoardSizeQuickSwitch.previous(2))
        assertEquals(4, BoardSizeQuickSwitch.next(99))
    }

    @Test
    fun `label and confirm`() {
        assertEquals("3x3", BoardSizeQuickSwitch.label(3))
        assertEquals("4x4", BoardSizeQuickSwitch.label(9))
        assertTrue(BoardSizeQuickSwitch.needsConfirm(5, false))
        assertFalse(BoardSizeQuickSwitch.needsConfirm(5, true))
        assertFalse(BoardSizeQuickSwitch.needsConfirm(0, false))
    }
}
