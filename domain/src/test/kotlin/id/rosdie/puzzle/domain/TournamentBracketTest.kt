package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TournamentBracket
import org.junit.Assert.assertTrue
import org.junit.Test

class TournamentBracketTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(TournamentBracket.rounds(8) == 3)
        assertTrue(TournamentBracket.rounds(5) == 3)
        assertTrue(TournamentBracket.rounds(1) == 0)
        assertTrue(TournamentBracket.firstRound(listOf("A","B","C","D")) == listOf("A" to "D", "B" to "C"))
        assertTrue(TournamentBracket.byeName(listOf("A","B","C")) == "B")
        assertTrue(TournamentBracket.byeName(listOf("A","B")) == null)
        assertTrue(TournamentBracket.isBalanced(16))
        assertTrue(!TournamentBracket.isBalanced(12))
    }
}
