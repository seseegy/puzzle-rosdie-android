package id.rosdie.puzzle.domain.model

/** Filter tampilan untuk tile mode gambar. */
enum class ImageFilter { NONE, GRAYSCALE, INVERT, EDGE }

/**
 * Matriks warna 4x5 (20 nilai, skala offset 0..255 seperti ColorMatrix Android)
 * untuk tiap filter gambar. EDGE adalah grayscale kontras tinggi yang menonjolkan
 * tepi bentuk pada gambar.
 */
object ImageFilters {
    private const val R = 0.299f
    private const val G = 0.587f
    private const val B = 0.114f

    fun matrix(filter: ImageFilter): FloatArray = when (filter) {
        ImageFilter.NONE -> floatArrayOf(
            1f, 0f, 0f, 0f, 0f,
            0f, 1f, 0f, 0f, 0f,
            0f, 0f, 1f, 0f, 0f,
            0f, 0f, 0f, 1f, 0f,
        )
        ImageFilter.GRAYSCALE -> floatArrayOf(
            R, G, B, 0f, 0f,
            R, G, B, 0f, 0f,
            R, G, B, 0f, 0f,
            0f, 0f, 0f, 1f, 0f,
        )
        ImageFilter.INVERT -> floatArrayOf(
            -1f, 0f, 0f, 0f, 255f,
            0f, -1f, 0f, 0f, 255f,
            0f, 0f, -1f, 0f, 255f,
            0f, 0f, 0f, 1f, 0f,
        )
        ImageFilter.EDGE -> floatArrayOf(
            R * 3, G * 3, B * 3, 0f, -255f,
            R * 3, G * 3, B * 3, 0f, -255f,
            R * 3, G * 3, B * 3, 0f, -255f,
            0f, 0f, 0f, 1f, 0f,
        )
    }

    /** Menerapkan matriks filter ke satu piksel RGB (0..255), hasil dijepit 0..255. */
    fun applyToPixel(filter: ImageFilter, r: Int, g: Int, b: Int): Triple<Int, Int, Int> {
        val m = matrix(filter)
        fun channel(row: Int): Int {
            val v = m[row * 5] * r + m[row * 5 + 1] * g + m[row * 5 + 2] * b + m[row * 5 + 4]
            return v.toInt().coerceIn(0, 255)
        }
        return Triple(channel(0), channel(1), channel(2))
    }
}
