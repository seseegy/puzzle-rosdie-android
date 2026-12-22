package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BoardSnapshotDiff
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BoardSnapshotDiffTest {
    @Test
    fun `diff finds changes`() {
        val d = BoardSnapshotDiff.diff(listOf(2, 1, 3, 0), listOf(1, 2, 3, 0))
        assertEquals(listOf(0, 1), d.changedCells)
        assertEquals(listOf(1, 2), d.newlyHome)
        assertEquals(emptyList<Int>(), d.leftHome)
    }

    @Test
    fun `empty diff and summary`() {
        val same = BoardSnapshotDiff.diff(listOf(1, 2, 3, 0), listOf(1, 2, 3, 0))
        assertTrue(same.isEmpty)
        assertEquals("+0 home, 0 left, 0 changed", BoardSnapshotDiff.summary(same))
        val left = BoardSnapshotDiff.diff(listOf(1, 2, 3, 0), listOf(2, 1, 3, 0))
        assertEquals(listOf(1, 2), left.leftHome)
    }
}
