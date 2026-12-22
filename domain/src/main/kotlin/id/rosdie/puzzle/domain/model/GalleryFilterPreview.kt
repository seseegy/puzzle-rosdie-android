package id.rosdie.puzzle.domain.model

/** Pratinjau filter galeri: urutan filter dan label untuk mode gambar. */
object GalleryFilterPreview {

    enum class Filter { NONE, GRAYSCALE, INVERT, EDGE, SEPIA, POSTER }

    val order: List<Filter> = Filter.entries

    /** Filter berikutnya dalam pratinjau. */
    fun next(current: Filter): Filter = order[(current.ordinal + 1) % order.size]

    /** Kunci string untuk label filter. */
    fun labelKey(filter: Filter): String = "filter_" + filter.name.lowercase()

    /** Benar bila filter mengubah piksel gambar. */
    fun modifiesPixels(filter: Filter): Boolean = filter != Filter.NONE

    /** Kekuatan bawaan 0..100 untuk filter. */
    fun defaultStrength(filter: Filter): Int = when (filter) {
        Filter.NONE -> 0
        Filter.EDGE -> 70
        Filter.POSTER -> 60
        else -> 100
    }
}
