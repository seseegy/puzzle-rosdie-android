package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TileAgePlan
import org.junit.Assert.assertTrue
import org.junit.Test

class TileAgePlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(TileAgePlan.age(30,10) == 20)
        assertTrue(TileAgePlan.age(5,10) == 0)
        assertTrue(TileAgePlan.isSettled(30,10))
        assertTrue(TileAgePlan.points(30,10) == 40)
        assertTrue(TileAgePlan.label(12,10) == "NEW")
    }
}
