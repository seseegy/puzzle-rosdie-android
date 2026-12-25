package id.rosdie.puzzle.domain.model

/** Panduan gerakan jari: arah geser dari perubahan x dan y. */
object GestureGuide {

    /** Arah geser. Ambang minimal 24 piksel. */
    fun direction(deltaX: Int, deltaY: Int): String {
        val absX = kotlin.math.abs(deltaX)
        val absY = kotlin.math.abs(deltaY)
        if (maxOf(absX, absY) < 24) return "TAP"
        return if (absX > absY) {
            if (deltaX > 0) "RIGHT" else "LEFT"
        } else {
            if (deltaY > 0) "DOWN" else "UP"
        }
    }

    /** Benar bila gerakan cukup jauh untuk geser. */
    fun isSwipe(deltaX: Int, deltaY: Int): Boolean =
        direction(deltaX, deltaY) != "TAP"

    /** Ubin yang bergerak untuk arah ini, lawan arah geser. */
    fun tileMoveDirection(deltaX: Int, deltaY: Int): String = when (direction(deltaX, deltaY)) {
        "RIGHT" -> "LEFT"
        "LEFT" -> "RIGHT"
        "DOWN" -> "UP"
        "UP" -> "DOWN"
        else -> "NONE"
    }
}
