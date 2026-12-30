package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.FontChoicePlan
import org.junit.Assert.assertTrue
import org.junit.Test

class FontChoicePlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(FontChoicePlan.fontName(0) == "ROUND")
        assertTrue(FontChoicePlan.fontName(3) == "MONO")
        assertTrue(FontChoicePlan.textScalePercent(2) == 95)
        assertTrue(FontChoicePlan.count() == 4)
    }
}
