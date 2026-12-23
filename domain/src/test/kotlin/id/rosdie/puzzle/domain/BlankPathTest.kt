package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BlankPath
import org.junit.Assert.assertTrue
import org.junit.Test

class BlankPathTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BlankPath.distance(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3, 8) == 1)
        assertTrue(BlankPath.distance(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3, 1) == 4)
        assertTrue(BlankPath.distance(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3, 99) == -1)
        assertTrue(BlankPath.directionHint(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3, 8) == "left")
        assertTrue(BlankPath.directionHint(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3, 1) == "up")
        assertTrue(BlankPath.isNextTo(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3, 6))
    }
}
