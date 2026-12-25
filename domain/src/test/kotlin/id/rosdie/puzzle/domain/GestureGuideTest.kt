package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.GestureGuide
import org.junit.Assert.assertTrue
import org.junit.Test

class GestureGuideTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(GestureGuide.direction(50, 5) == "RIGHT")
        assertTrue(GestureGuide.direction(-50, 5) == "LEFT")
        assertTrue(GestureGuide.direction(5, 50) == "DOWN")
        assertTrue(GestureGuide.direction(5, -50) == "UP")
        assertTrue(GestureGuide.direction(3, 4) == "TAP")
        assertTrue(GestureGuide.isSwipe(50, 0) && !GestureGuide.isSwipe(3, 4))
        assertTrue(GestureGuide.tileMoveDirection(50, 0) == "LEFT")
    }
}
