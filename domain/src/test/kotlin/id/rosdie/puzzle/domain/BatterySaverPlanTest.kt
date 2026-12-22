package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BatterySaverPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class BatterySaverPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BatterySaverPlan.level(10, false) == BatterySaverPlan.Level.STRONG)
        assertTrue(BatterySaverPlan.level(30, false) == BatterySaverPlan.Level.LIGHT)
        assertTrue(BatterySaverPlan.level(10, true) == BatterySaverPlan.Level.OFF)
        assertTrue(BatterySaverPlan.animationMs(BatterySaverPlan.Level.STRONG) == 0)
        assertTrue(!BatterySaverPlan.backgroundEffects(BatterySaverPlan.Level.LIGHT))
        assertTrue(BatterySaverPlan.frameCap(BatterySaverPlan.Level.LIGHT) == 60)
        assertTrue(BatterySaverPlan.savingPercent(BatterySaverPlan.Level.STRONG) == 42)
    }
}
