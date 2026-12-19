package id.rosdie.puzzle.domain.model

/** Tingkat kesulitan = ukuran grid. */
enum class Difficulty(val size: Int) {
    KIDS(2),
    EASY(3),
    NORMAL(4),
    HARD(5),
    EXPERT(6);

    companion object {
        fun fromSize(size: Int): Difficulty =
            entries.firstOrNull { it.size == size } ?: throw IllegalArgumentException("Ukuran grid tidak didukung: $size")
    }
}
