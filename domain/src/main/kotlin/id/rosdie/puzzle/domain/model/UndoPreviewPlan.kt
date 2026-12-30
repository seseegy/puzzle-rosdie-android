package id.rosdie.puzzle.domain.model

/** Pratinjau urung: langkah mundur yang bisa dilihat. */
object UndoPreviewPlan {
    fun previewSteps(historySize: Int, stepsBack: Int): Int =
        stepsBack.coerceIn(0, historySize.coerceAtLeast(0))
    fun targetMove(totalMoves: Int, historySize: Int, stepsBack: Int): Int =
        (totalMoves - previewSteps(historySize, stepsBack)).coerceAtLeast(0)
    fun label(historySize: Int, stepsBack: Int): String =
        if (previewSteps(historySize, stepsBack) > 0) "PREVIEW" else "NONE"
}
