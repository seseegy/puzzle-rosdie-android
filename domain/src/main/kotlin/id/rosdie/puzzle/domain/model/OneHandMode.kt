package id.rosdie.puzzle.domain.model

/** Mode satu tangan: papan bergeser ke sisi ibu jari dan menyusut agar terjangkau. */
object OneHandMode {

    enum class Side { LEFT, RIGHT, OFF }

    /** Fraksi lebar layar yang dipakai papan pada mode satu tangan. */
    fun boardWidthFraction(side: Side): Float = when (side) {
        Side.OFF -> 1.0f
        Side.LEFT, Side.RIGHT -> 0.78f
    }

    /** Geseran horizontal papan (fraksi layar, positif ke kanan). */
    fun horizontalShift(side: Side): Float = when (side) {
        Side.OFF -> 0f
        Side.LEFT -> -0.11f
        Side.RIGHT -> 0.11f
    }

    /** Benar bila sel [index] dalam jangkauan ibu jari (baris bawah dan sisi ibu jari). */
    fun inThumbReach(index: Int, size: Int, side: Side): Boolean {
        if (size <= 0 || side == Side.OFF) return side == Side.OFF
        val row = index / size
        val col = index % size
        val bottomHalf = row >= size / 2
        val sideHalf = if (side == Side.RIGHT) col >= size / 2 else col < size / 2
        return bottomHalf && sideHalf
    }
}
