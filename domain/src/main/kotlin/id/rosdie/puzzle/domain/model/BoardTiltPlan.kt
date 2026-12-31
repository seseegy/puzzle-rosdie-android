package id.rosdie.puzzle.domain.model

/** Miring papan: sudut miring dari arah gerak. */
object BoardTiltPlan {
    fun tiltDegrees(dx: Int, dy: Int): Int = (dx.coerceIn(-1, 1) * 2 + dy.coerceIn(-1, 1))
    fun label(dx: Int, dy: Int): String = if (dx == 0 && dy == 0) "FLAT" else "TILT"
}
