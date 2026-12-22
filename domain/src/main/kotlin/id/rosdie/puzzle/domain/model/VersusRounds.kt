package id.rosdie.puzzle.domain.model

/** Ronde versus: pemenang ronde dari langkah dan waktu. */
object VersusRounds {

    enum class Winner { PLAYER_ONE, PLAYER_TWO, DRAW }

    /** Pemenang satu ronde: langkah lebih sedikit menang, lalu waktu. */
    fun roundWinner(movesOne: Int, secondsOne: Int, movesTwo: Int, secondsTwo: Int): Winner {
        if (movesOne != movesTwo) {
            return if (movesOne < movesTwo) Winner.PLAYER_ONE else Winner.PLAYER_TWO
        }
        if (secondsOne != secondsTwo) {
            return if (secondsOne < secondsTwo) Winner.PLAYER_ONE else Winner.PLAYER_TWO
        }
        return Winner.DRAW
    }

    /** Poin ronde: menang 3, seri 1, kalah 0. */
    fun points(winner: Winner, forPlayerOne: Boolean): Int = when (winner) {
        Winner.DRAW -> 1
        Winner.PLAYER_ONE -> if (forPlayerOne) 3 else 0
        Winner.PLAYER_TWO -> if (forPlayerOne) 0 else 3
    }

    /** Benar bila seri ronde sudah menentukan juara. */
    fun isDecided(winsOne: Int, winsTwo: Int, roundsLeft: Int): Boolean =
        kotlin.math.abs(winsOne - winsTwo) > roundsLeft.coerceAtLeast(0)

    /** Ronde minimum untuk seri best-of yang adil. */
    fun bestOf(rounds: Int): Int =
        if (rounds <= 1) 1 else if (rounds % 2 == 1) rounds else rounds + 1
}
