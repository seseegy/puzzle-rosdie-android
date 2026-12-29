package id.rosdie.puzzle.domain.model

/** Buka galeri: bintang membuka gambar baru. */
object GalleryUnlockPlan {
    fun unlocked(stars: Int, totalPictures: Int): Int {
        if (totalPictures <= 0) return 0
        return (1 + stars.coerceAtLeast(0) / 10).coerceAtMost(totalPictures)
    }
    fun starsToNext(stars: Int): Int = 10 - stars.coerceAtLeast(0) % 10
    fun isAllOpen(stars: Int, totalPictures: Int): Boolean =
        totalPictures > 0 && unlocked(stars, totalPictures) >= totalPictures
}
