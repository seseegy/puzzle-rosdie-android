package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ScramblePlan
import org.junit.Assert.assertTrue
import org.junit.Test

class ScramblePlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ScramblePlan.moves(42L, 0).isEmpty())
        assertTrue(ScramblePlan.moves(42L, 20).size == 20)
        assertTrue(ScramblePlan.moves(42L, 20) == ScramblePlan.moves(42L, 20))
        assertTrue(ScramblePlan.moves(42L, 30).zipWithNext().none { (a, b) -> ScramblePlan.isReverse(a, b) })
        assertTrue(ScramblePlan.moves(7L, 30).all { it in 0..3 })
        assertTrue(ScramblePlan.suggestedCount(4) == 80)
        assertTrue(ScramblePlan.isReverse(0, 1) && !ScramblePlan.isReverse(0, 2))
    }
}
