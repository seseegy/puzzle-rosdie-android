package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.WinFanfarePlan
import org.junit.Assert.assertTrue
import org.junit.Test

class WinFanfarePlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(WinFanfarePlan.notes(3) == 9)
        assertTrue(WinFanfarePlan.notes(0) == 3)
        assertTrue(WinFanfarePlan.tempoMs(3) == 120)
        assertTrue(WinFanfarePlan.label(1) == "WIN")
    }
}
