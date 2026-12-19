package id.rosdie.puzzle.domain.model

/** Data tantangan dari kode: ukuran grid, susunan papan awal, dan target langkah. */
data class ChallengeData(val size: Int, val tiles: List<Int>, val targetMoves: Int)

/**
 * Kode tantangan yang bisa dibagikan: satu papan persis plus target langkah untuk
 * dikalahkan. Format "RSDC-" diikuti payload base32 (ukuran 3 bit, target 15 bit,
 * tiap tile 6 bit) dan 1 karakter checksum. Kode yang papan-nya tidak solvable
 * atau sudah selesai ditolak.
 */
object ChallengeCode {
    private const val ALPHABET = "0123456789ABCDEFGHJKMNPQRSTVWXYZ"
    private const val PREFIX = "RSDC"
    const val MAX_TARGET_MOVES = 10_000

    fun encode(size: Int, tiles: List<Int>, targetMoves: Int): String {
        require(size in 2..6) { "Ukuran grid tidak valid: $size" }
        require(tiles.size == size * size) { "Jumlah tile tidak sama dengan ${size * size}" }
        require(targetMoves in 1..MAX_TARGET_MOVES) { "Target langkah tidak valid: $targetMoves" }
        val bits = mutableListOf<Int>()
        fun append(value: Int, count: Int) {
            for (i in count - 1 downTo 0) bits.add((value ushr i) and 1)
        }
        append(size, 3)
        append(targetMoves, 15)
        for (tile in tiles) append(tile, 6)
        while (bits.size % 5 != 0) bits.add(0)
        val sb = StringBuilder()
        sb.append(PREFIX).append('-')
        var i = 0
        while (i < bits.size) {
            var v = 0
            for (j in 0 until 5) v = (v shl 1) or bits[i + j]
            sb.append(ALPHABET[v])
            i += 5
        }
        sb.append(ALPHABET[checksum(sb.toString())])
        return sb.toString()
    }

    /** Membaca kode tantangan. Null bila kode tidak valid, tidak solvable, atau sudah selesai. */
    fun decode(text: String): ChallengeData? {
        val cleaned = text.trim().uppercase().replace("-", "").replace(" ", "").replace("\n", "")
        if (cleaned.length < 8) return null
        val body = if (cleaned.startsWith(PREFIX)) cleaned.removePrefix(PREFIX) else cleaned
        if (body.length < 6) return null
        val payload = body.dropLast(1)
        val check = ALPHABET.indexOf(body.last())
        if (check < 0 || checksum(PREFIX + "-" + payload) != check) return null
        val bits = mutableListOf<Int>()
        for (c in payload) {
            val v = ALPHABET.indexOf(c)
            if (v < 0) return null
            for (i in 4 downTo 0) bits.add((v ushr i) and 1)
        }
        var pos = 0
        fun read(count: Int): Int? {
            if (pos + count > bits.size) return null
            var v = 0
            for (j in 0 until count) v = (v shl 1) or bits[pos + j]
            pos += count
            return v
        }
        val size = read(3) ?: return null
        if (size !in 2..6) return null
        val target = read(15) ?: return null
        if (target !in 1..MAX_TARGET_MOVES) return null
        val n = size * size
        val tiles = mutableListOf<Int>()
        repeat(n) { tiles.add(read(6) ?: return null) }
        // Bit sisa padding harus nol.
        for (i in pos until bits.size) if (bits[i] != 0) return null
        if (tiles.toSet() != (0 until n).toSet()) return null
        if (tiles == solvedTiles(size)) return null
        if (!isSolvable(size, tiles)) return null
        return ChallengeData(size, tiles, target)
    }

    fun isValid(text: String): Boolean = decode(text) != null

    /** Target langkah saran untuk papan ini: dua kali batas bawah Manhattan, minimal 5. */
    fun suggestedTargetMoves(size: Int, tiles: List<Int>): Int =
        (StarForecast.manhattanDistance(size, tiles) * 2).coerceAtLeast(5)

    /** Aturan inversi yang sama dengan mesin puzzle. */
    fun isSolvable(size: Int, tiles: List<Int>): Boolean {
        var inv = 0
        for (i in tiles.indices) {
            val a = tiles[i]
            if (a == 0) continue
            for (j in i + 1 until tiles.size) {
                val b = tiles[j]
                if (b != 0 && b < a) inv++
            }
        }
        return if (size % 2 == 1) inv % 2 == 0 else (inv + tiles.indexOf(0) / size) % 2 == 1
    }

    private fun solvedTiles(size: Int): List<Int> {
        val n = size * size
        return List(n) { if (it == n - 1) 0 else it + 1 }
    }

    private fun checksum(text: String): Int {
        var h = 7
        for (c in text) {
            val v = ALPHABET.indexOf(c)
            if (v >= 0) h = (h * 31 + v) % 32
        }
        return h
    }
}
