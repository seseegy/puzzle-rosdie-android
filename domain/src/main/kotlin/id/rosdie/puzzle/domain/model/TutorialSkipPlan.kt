package id.rosdie.puzzle.domain.model

/** Lewati tutorial: boleh lewati sesudah separuh langkah. */
object TutorialSkipPlan {
    fun percent(doneSteps: Int, totalSteps: Int): Int =
        if (totalSteps <= 0) 100 else (doneSteps.coerceIn(0, totalSteps) * 100 / totalSteps)
    fun canSkip(doneSteps: Int, totalSteps: Int, pastSolves: Int): Boolean =
        pastSolves > 0 || percent(doneSteps, totalSteps) >= 50
    fun label(doneSteps: Int, totalSteps: Int, pastSolves: Int): String =
        if (canSkip(doneSteps, totalSteps, pastSolves)) "SKIP" else "LEARN"
}
