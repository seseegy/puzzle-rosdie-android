package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SpeedrunSplit
import org.junit.Assert.assertTrue
import org.junit.Test

class SpeedrunSplitTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(SpeedrunSplit.delta(80,90) == -10)
        assertTrue(SpeedrunSplit.label(80,90) == "AHEAD")
        assertTrue(SpeedrunSplit.label(95,90) == "BEHIND")
        assertTrue(SpeedrunSplit.totalSplit(listOf(30,25,40)) == 95)
        assertTrue(SpeedrunSplit.isAhead(80,90))
    }
}
