package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.PodiumRank
import org.junit.Assert.assertTrue
import org.junit.Test

class PodiumRankTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(PodiumRank.rank(900, listOf(1000, 800, 600)) == 2)
        assertTrue(PodiumRank.rank(1200, listOf(1000, 800)) == 1)
        assertTrue(PodiumRank.isPodium(700, listOf(1000, 800, 600)))
        assertTrue(!PodiumRank.isPodium(500, listOf(1000, 800, 600)))
        assertTrue(PodiumRank.medal(1200, listOf(1000)) == "GOLD")
        assertTrue(PodiumRank.medal(500, listOf(1000, 800, 600)) == "NONE")
        assertTrue(PodiumRank.pointsToNextRank(900, listOf(1000, 800)) == 101)
        assertTrue(PodiumRank.pointsToNextRank(1200, listOf(1000)) == 0)
    }
}
