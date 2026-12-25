package id.rosdie.puzzle.domain.model

/** Ukuran ikon: ukuran dp dari lebar layar dan tingkat akses. */
object IconSizePlan {

    /** Ukuran ikon dasar dari lebar layar dp. */
    fun baseSize(screenWidthDp: Int): Int = when {
        screenWidthDp >= 600 -> 32
        screenWidthDp >= 400 -> 28
        else -> 24
    }

    /** Ukuran akhir. Tingkat besar menambah 8 dp. */
    fun size(screenWidthDp: Int, largeIcons: Boolean): Int =
        baseSize(screenWidthDp) + if (largeIcons) 8 else 0

    /** Benar bila target sentuh cukup besar, minimal 48 dp. */
    fun touchTargetOk(iconSizeDp: Int, paddingDp: Int): Boolean =
        iconSizeDp + paddingDp * 2 >= 48
}
