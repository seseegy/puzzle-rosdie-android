package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TapEchoPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class TapEchoPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(TapEchoPlan.echoPercent(80) == 40)
        assertTrue(TapEchoPlan.echoPercent(0) == 0)
        assertTrue(TapEchoPlan.delayMs() == 90)
        assertTrue(TapEchoPlan.isAudible(80))
    }
}
