package id.rosdie.puzzle.domain.engine

/**
 * Kode seed yang bisa dibagikan: pemain mengetik kode yang sama dan mendapat acakan
 * yang sama persis, karena acakan berasal dari [SeededRandom] yang deterministik.
 *
 * Format kode: "RSD-" diikuti 13 karakter base32 dari seed 64-bit (5 bit per karakter)
 * plus 1 karakter checksum. Kode tidak peka huruf besar/kecil dan tanda hubung boleh
 * dihilangkan saat mengetik. Encode lalu parse mengembalikan seed yang sama persis.
 */
object SeedCode {
    private const val ALPHABET = "0123456789ABCDEFGHJKMNPQRSTVWXYZ"
    private const val PREFIX = "RSD"
    private const val PAYLOAD_CHARS = 13

    /** Mengubah seed menjadi kode yang bisa dibagikan, mis. "RSD-07K2QX9AB3P4". */
    fun encode(seed: Long): String {
        val sb = StringBuilder()
        sb.append(PREFIX).append('-')
        var value = seed
        val chars = CharArray(PAYLOAD_CHARS)
        for (i in PAYLOAD_CHARS - 1 downTo 0) {
            chars[i] = ALPHABET[(value and 31L).toInt()]
            value = value ushr 5
        }
        sb.append(chars)
        sb.append(ALPHABET[checksum(seed)])
        return sb.toString()
    }

    /**
     * Membaca kode seed dari teks pemain. Mengembalikan seed, atau null bila teks
     * bukan kode yang valid. Teks angka murni diterima sebagai seed mentah.
     */
    fun parse(text: String): Long? {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) return null
        // Angka mentah dicek sebelum tanda hubung dibuang, agar "-5" tetap -5.
        trimmed.toLongOrNull()?.let { return it }
        val cleaned = trimmed.uppercase().replace("-", "").replace(" ", "")
        val payload = if (cleaned.startsWith(PREFIX)) cleaned.removePrefix(PREFIX) else cleaned
        if (payload.length != PAYLOAD_CHARS + 1) return null
        var value = 0L
        for (i in 0 until PAYLOAD_CHARS) {
            val digit = ALPHABET.indexOf(payload[i])
            if (digit < 0) return null
            // Karakter pertama hanya menampung 4 bit teratas seed 64-bit.
            if (i == 0 && digit > 15) return null
            value = (value shl 5) or digit.toLong()
        }
        val check = ALPHABET.indexOf(payload[PAYLOAD_CHARS])
        if (check < 0) return null
        return if (checksum(value) == check) value else null
    }

    /** True bila teks adalah kode seed valid atau angka seed mentah. */
    fun isValid(text: String): Boolean = parse(text) != null

    private fun checksum(seed: Long): Int {
        var h = seed xor (seed ushr 32)
        h = h xor (h ushr 16)
        h = h xor (h ushr 8)
        h = h xor (h ushr 4)
        return (h and 31L).toInt()
    }
}
