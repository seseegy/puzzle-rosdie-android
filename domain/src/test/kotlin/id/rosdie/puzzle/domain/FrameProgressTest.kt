package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.FrameProgress
import org.junit.Assert.assertTrue
import org.junit.Test

class FrameProgressTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(FrameProgress.framePercent((1..15).toList() + 0, 4) == 100)
        assertTrue(FrameProgress.innerPercent((1..15).toList() + 0, 4) == 100)
        assertTrue(FrameProgress.innerPercent(listOf(1, 2, 3, 4, 5, 7, 6, 8, 9, 10, 11, 12, 13, 14, 15, 0), 4) == 50)
        assertTrue(FrameProgress.frameFirst(listOf(1, 2, 3, 4, 5, 7, 6, 8, 9, 10, 11, 12, 13, 14, 15, 0), 4))
        assertTrue(!FrameProgress.frameFirst((1..15).toList() + 0, 4))
    }
}
