package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BoardChecksum
import org.junit.Assert.assertTrue
import org.junit.Test

class BoardChecksumTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BoardChecksum.checksum(listOf(1, 2, 3, 0)) == 31806)
        assertTrue(BoardChecksum.code(listOf(1, 2, 3, 0)) == "PR-31806")
        assertTrue(BoardChecksum.checksum(emptyList()) == 0)
        assertTrue(BoardChecksum.matches(listOf(1, 2, 3, 0), "pr-31806"))
        assertTrue(!BoardChecksum.matches(listOf(1, 2, 0, 3), "PR-31806"))
        assertTrue(BoardChecksum.sameBoard(listOf(1, 2), listOf(1, 2)))
    }
}
