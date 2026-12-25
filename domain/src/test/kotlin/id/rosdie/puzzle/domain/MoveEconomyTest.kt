package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.MoveEconomy
import org.junit.Assert.assertTrue
import org.junit.Test

class MoveEconomyTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(MoveEconomy.economyPercent(50, 50) == 100)
        assertTrue(MoveEconomy.economyPercent(100, 50) == 50)
        assertTrue(MoveEconomy.economyPercent(40, 50) == 100)
        assertTrue(MoveEconomy.extraMoves(120, 50) == 70)
        assertTrue(MoveEconomy.grade(55, 50) == "S")
        assertTrue(MoveEconomy.grade(200, 50) == "D")
    }
}
