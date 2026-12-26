package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.VictoryMargin
import org.junit.Assert.assertTrue
import org.junit.Test

class VictoryMarginTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(VictoryMargin.margin(1200,1000) == 200)
        assertTrue(VictoryMargin.percent(1500,1000) == 150)
        assertTrue(VictoryMargin.label(1600,1000) == "DOMINANT")
        assertTrue(VictoryMargin.isWin(1000,1000))
        assertTrue(!VictoryMargin.isWin(900,1000))
    }
}
