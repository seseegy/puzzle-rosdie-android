package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.StarForecast
import org.junit.Assert.assertEquals
import org.junit.Test

class StarForecastTest {

    @Test
    fun `solved board needs no remaining moves`() {
        assertEquals(0, StarForecast.manhattanDistance(3, listOf(1, 2, 3, 4, 5, 6, 7, 8, 0)))
        assertEquals(0, StarForecast.estimatedRemainingMoves(2, listOf(1, 2, 3, 0)))
    }

    @Test
    fun `manhattan distance counts each misplaced tile`() {
        // Tile 1 dan 2 tertukar: masing-masing berjarak 1 dari rumah.
        assertEquals(2, StarForecast.manhattanDistance(3, listOf(2, 1, 3, 4, 5, 6, 7, 8, 0)))
        // Satu langkah dari selesai: tile 8 di posisi 7 (jarak 1).
        assertEquals(1, StarForecast.manhattanDistance(3, listOf(1, 2, 3, 4, 5, 6, 7, 0, 8)))
    }

    @Test
    fun `forecast uses moves plus remaining lower bound`() {
        // 4x4: batas 3 bintang 200, 2 bintang 400.
        assertEquals(3, StarForecast.forecastStars(moves = 100, estimatedRemaining = 50, threeStarMax = 200, twoStarMax = 400))
        assertEquals(3, StarForecast.forecastStars(moves = 150, estimatedRemaining = 50, threeStarMax = 200, twoStarMax = 400))
        assertEquals(2, StarForecast.forecastStars(moves = 151, estimatedRemaining = 50, threeStarMax = 200, twoStarMax = 400))
        assertEquals(1, StarForecast.forecastStars(moves = 380, estimatedRemaining = 50, threeStarMax = 200, twoStarMax = 400))
    }

    @Test
    fun `moves left for three stars can go negative`() {
        assertEquals(50, StarForecast.movesLeftForThreeStars(moves = 100, estimatedRemaining = 50, threeStarMax = 200))
        assertEquals(0, StarForecast.movesLeftForThreeStars(moves = 150, estimatedRemaining = 50, threeStarMax = 200))
        assertEquals(-30, StarForecast.movesLeftForThreeStars(moves = 180, estimatedRemaining = 50, threeStarMax = 200))
    }

    @Test
    fun `stars for total moves match thresholds`() {
        assertEquals(3, StarForecast.starsForTotalMoves(20, threeStarMax = 20, twoStarMax = 40))
        assertEquals(2, StarForecast.starsForTotalMoves(21, threeStarMax = 20, twoStarMax = 40))
        assertEquals(1, StarForecast.starsForTotalMoves(41, threeStarMax = 20, twoStarMax = 40))
    }
}
