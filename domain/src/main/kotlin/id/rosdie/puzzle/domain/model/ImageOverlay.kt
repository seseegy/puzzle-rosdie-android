package id.rosdie.puzzle.domain.model

/**
 * Aturan overlay nomor pada tile mode gambar. Nomor kecil di pojok tile membantu
 * pemain yang lebih suka angka, tapi bisa dimatikan untuk tantangan gambar murni.
 * Nomor juga disembunyikan pada tile yang terlalu kecil agar tidak menutupi gambar.
 */
object ImageOverlay {
    const val MIN_TILE_DP_FOR_NUMBER = 40f

    /** True bila nomor overlay harus ditampilkan pada tile gambar. */
    fun shouldShowNumber(enabled: Boolean, tileSizeDp: Float, hideNumbers: Boolean): Boolean =
        enabled && !hideNumbers && tileSizeDp >= MIN_TILE_DP_FOR_NUMBER
}
