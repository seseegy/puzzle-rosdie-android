package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ChampionTitle
import org.junit.Assert.assertTrue
import org.junit.Test

class ChampionTitleTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ChampionTitle.title(250) == "CHAMPION")
        assertTrue(ChampionTitle.title(3) == "ROOKIE")
        assertTrue(ChampionTitle.winsToNext(90) == 10)
        assertTrue(ChampionTitle.isChampion(200))
        assertTrue(!ChampionTitle.isChampion(199))
    }
}
