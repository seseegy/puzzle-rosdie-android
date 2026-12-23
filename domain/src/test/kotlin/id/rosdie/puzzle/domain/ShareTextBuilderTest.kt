package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ShareTextBuilder
import org.junit.Assert.assertTrue
import org.junit.Test

class ShareTextBuilderTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ShareTextBuilder.formatTime(65) == "1:05")
        assertTrue(ShareTextBuilder.formatTime(9) == "0:09")
        assertTrue(ShareTextBuilder.formatTime(600) == "10:00")
        assertTrue(ShareTextBuilder.build(4, 42, 65, 3) == "Puzzle Rosdie 4x4: 42 moves, 1:05, 3 stars")
        assertTrue(ShareTextBuilder.build(3, 10, 30, 9) == "Puzzle Rosdie 3x3: 10 moves, 0:30, 3 stars")
        assertTrue(ShareTextBuilder.isRecord(40, 42) && !ShareTextBuilder.isRecord(42, 42))
    }
}
