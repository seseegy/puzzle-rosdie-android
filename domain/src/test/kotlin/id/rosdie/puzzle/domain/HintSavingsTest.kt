package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.HintSavings
import org.junit.Assert.assertTrue
import org.junit.Test

class HintSavingsTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(HintSavings.bonus(3, 5) == 75)
        assertTrue(HintSavings.bonus(9, 5) == 125)
        assertTrue(HintSavings.noHintUsed(5, 5) && !HintSavings.noHintUsed(4, 5))
        assertTrue(HintSavings.label(5, 5) == "PURE")
        assertTrue(HintSavings.label(2, 5) == "SAVER")
        assertTrue(HintSavings.label(0, 5) == "SPENDER")
    }
}
