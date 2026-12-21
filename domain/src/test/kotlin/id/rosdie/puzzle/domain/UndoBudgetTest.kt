package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.UndoBudget
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class UndoBudgetTest {

    @Test
    fun `challenge limits shrink with size`() {
        assertTrue(UndoBudget.limit(3, true) > UndoBudget.limit(6, true))
        assertEquals(-1, UndoBudget.limit(4, false))
    }

    @Test
    fun `remaining and permission`() {
        assertEquals(2, UndoBudget.remaining(4, true, 2))
        assertEquals(0, UndoBudget.remaining(4, true, 9))
        assertEquals(-1, UndoBudget.remaining(4, false, 99))
        assertTrue(UndoBudget.canUndo(4, true, 3))
        assertFalse(UndoBudget.canUndo(4, true, 4))
        assertTrue(UndoBudget.canUndo(4, false, 999))
    }
}
