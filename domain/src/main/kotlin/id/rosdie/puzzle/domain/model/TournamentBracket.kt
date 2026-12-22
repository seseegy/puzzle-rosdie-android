package id.rosdie.puzzle.domain.model

/** Bagan turnamen: pasangan gugur dari daftar unggulan. */
object TournamentBracket {

    /** Jumlah putaran untuk [players] peserta, dibulatkan ke atas. */
    fun rounds(players: Int): Int {
        if (players <= 1) return 0
        var rounds = 0
        var capacity = 1
        while (capacity < players) {
            capacity *= 2
            rounds++
        }
        return rounds
    }

    /** Pasangan putaran pertama: unggulan atas melawan unggulan bawah. */
    fun firstRound(names: List<String>): List<Pair<String, String>> {
        val clean = names.filter { it.isNotBlank() }
        val pairs = mutableListOf<Pair<String, String>>()
        var i = 0
        var j = clean.size - 1
        while (i < j) {
            pairs.add(clean[i] to clean[j])
            i++
            j--
        }
        return pairs
    }

    /** Nama yang dapat bye karena jumlah peserta ganjil, null bila genap. */
    fun byeName(names: List<String>): String? {
        val clean = names.filter { it.isNotBlank() }
        return if (clean.size % 2 == 1 && clean.isNotEmpty()) clean[clean.size / 2] else null
    }

    /** Benar bila jumlah peserta pas untuk bagan tanpa bye. */
    fun isBalanced(players: Int): Boolean =
        players >= 2 && (players and (players - 1)) == 0
}
