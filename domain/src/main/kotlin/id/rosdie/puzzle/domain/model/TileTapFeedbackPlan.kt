package id.rosdie.puzzle.domain.model

/** Umpan balik ketuk ubin: kuat getar dari hasil ketuk. */
object TileTapFeedbackPlan {
    fun vibrationMs(moved: Boolean, home: Boolean): Int = when { home -> 60; moved -> 25; else -> 10 }
    fun pitchStep(moved: Boolean, home: Boolean): Int = when { home -> 4; moved -> 1; else -> 0 }
}
