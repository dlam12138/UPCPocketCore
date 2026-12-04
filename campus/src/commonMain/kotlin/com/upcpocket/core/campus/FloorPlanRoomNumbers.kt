package com.upcpocket.core.campus

object FloorPlanRoomNumbers {
    fun matchOffsets(normalized: String): List<Int> {
        fun isAsciiLetterOrDigit(char: Char): Boolean = char in 'A'..'Z' || char in '0'..'9'
        val offsets = mutableListOf<Int>()
        for (index in 0 until (normalized.length - 3).coerceAtLeast(0)) {
            if (normalized[index] !in "AB" || (index > 0 && isAsciiLetterOrDigit(normalized[index - 1]))) continue
            if ((1..3).any { normalized[index + it] !in '0'..'9' }) continue
            if (index + 4 < normalized.length && isAsciiLetterOrDigit(normalized[index + 4])) continue
            offsets.add(index)
        }
        return offsets
    }
}
