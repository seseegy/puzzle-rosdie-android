package id.rosdie.puzzle.domain.model

/** Tutorial interaktif: langkah panduan untuk penyelesaian pertama. */
object InteractiveTutorial {

    enum class Step { WELCOME, MOVE_TILE, PLACE_ROW, USE_HINT, UNDO_MOVE, FINISH }

    val steps: List<Step> = Step.entries

    /** Langkah berikutnya, atau null bila tutorial selesai. */
    fun next(step: Step): Step? {
        val i = steps.indexOf(step)
        return if (i < 0 || i >= steps.size - 1) null else steps[i + 1]
    }

    /** Kemajuan tutorial 0..1. */
    fun progress(step: Step): Float {
        val i = steps.indexOf(step)
        return if (i < 0) 0f else (i + 1).toFloat() / steps.size
    }

    /** Benar bila langkah boleh dilewati (semua kecuali langkah gerak pertama). */
    fun canSkip(step: Step): Boolean = step != Step.MOVE_TILE && step != Step.FINISH

    /** Benar bila pemain sudah memenuhi syarat langkah. */
    fun isSatisfied(step: Step, moves: Int, correctTiles: Int, hintsUsed: Int, undos: Int, solved: Boolean): Boolean =
        when (step) {
            Step.WELCOME -> true
            Step.MOVE_TILE -> moves >= 1
            Step.PLACE_ROW -> correctTiles >= 3
            Step.USE_HINT -> hintsUsed >= 1
            Step.UNDO_MOVE -> undos >= 1
            Step.FINISH -> solved
        }
}
