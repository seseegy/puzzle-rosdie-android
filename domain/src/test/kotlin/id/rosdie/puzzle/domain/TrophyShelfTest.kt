package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TrophyShelf
import org.junit.Assert.assertTrue
import org.junit.Test

class TrophyShelfTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(TrophyShelf.trophy(9) == "NONE")
        assertTrue(TrophyShelf.trophy(10) == "BRONZE")
        assertTrue(TrophyShelf.trophy(500) == "DIAMOND")
        assertTrue(TrophyShelf.toNext(30) == 20)
        assertTrue(TrophyShelf.toNext(600) == 0)
        assertTrue(TrophyShelf.count(200) == 3)
    }
}
