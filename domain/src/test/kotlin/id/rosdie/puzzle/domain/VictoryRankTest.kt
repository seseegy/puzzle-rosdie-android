package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.VictoryRank
import org.junit.Assert.assertTrue
import org.junit.Test

class VictoryRankTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(VictoryRank.rank(0) == "BEGINNER")
        assertTrue(VictoryRank.rank(50) == "SKILLED")
        assertTrue(VictoryRank.rank(1000) == "LEGEND")
        assertTrue(VictoryRank.winsToNext(40) == 10)
        assertTrue(VictoryRank.tier(200) == 4)
        assertTrue(VictoryRank.winsToNext(1500) == 0)
    }
}
