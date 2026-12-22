package id.rosdie.puzzle.domain.model

/** Beda cuplikan papan: sel berubah, ubin pulang baru, ubin keluar rumah. */
object BoardSnapshotDiff {

    data class Diff(
        val changedCells: List<Int>,
        val newlyHome: List<Int>,
        val leftHome: List<Int>
    ) {
        val isEmpty: Boolean get() = changedCells.isEmpty()
    }

    fun diff(before: List<Int>, after: List<Int>): Diff {
        val changed = mutableListOf<Int>()
        val newly = mutableListOf<Int>()
        val left = mutableListOf<Int>()
        val n = minOf(before.size, after.size)
        for (i in 0 until n) {
            if (before[i] != after[i]) changed.add(i)
            val homeTile = i + 1
            if (after[i] == homeTile && before[i] != homeTile) newly.add(homeTile)
            if (before[i] == homeTile && after[i] != homeTile) left.add(homeTile)
        }
        return Diff(changed, newly, left)
    }

    /** Ringkasan satu baris, contoh +2 pulang, 1 keluar. */
    fun summary(diff: Diff): String =
        "+${diff.newlyHome.size} home, ${diff.leftHome.size} left, ${diff.changedCells.size} changed"
}
