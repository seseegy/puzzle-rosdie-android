package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.HintBudget
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HintBudgetTest {

    @Test
    fun `initial hints shrink with size`() {
        assertTrue(HintBudget.initialHints(2) > HintBudget.initialHints(4))
        assertTrue(HintBudget.initialHints(4) >= HintBudget.initialHints(6))
    }

    @Test
    fun `rows refill hints`() {
        assertEquals(3, HintBudget.remaining(4, 0, 0))
        assertEquals(0, HintBudget.remaining(4, 3, 0))
        assertEquals(2, HintBudget.remaining(4, 3, 2))
        assertFalse(HintBudget.canUseHint(4, 3, 0))
        assertTrue(HintBudget.canUseHint(4, 3, 1))
    }

    @Test
    fun `hint costs`() {
        assertEquals(1, HintBudget.costFor("next_move"))
        assertEquals(3, HintBudget.costFor("full_path"))
        assertEquals(1, HintBudget.costFor("unknown"))
    }
}
