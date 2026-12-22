package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BoardShareCode
import org.junit.Assert.assertTrue
import org.junit.Test

class BoardShareCodeTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BoardShareCode.encode(listOf(1,2,3,4,5,6,7,8,0), 3) == "3-123456780")
        assertTrue(BoardShareCode.decode("3-123456780") == listOf(1,2,3,4,5,6,7,8,0))
        assertTrue(BoardShareCode.decode("3-123") == null)
        assertTrue(BoardShareCode.decode("3-112345670") == null)
        assertTrue(BoardShareCode.isValid("2-1230"))
        assertTrue(!BoardShareCode.isValid("hello"))
        assertTrue(BoardShareCode.encode(listOf(1,2), 3) == "")
    }
}
