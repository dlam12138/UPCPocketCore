package com.upcpocket.core.schedule

object TimetableTeachingWeeks {
    private val tokenPattern = Regex("([0-9]{1,2})(?:[-~—－]([0-9]{1,2}))?")

    fun expand(tokens: List<String>, totalWeeks: Int): List<Int>? {
        if (tokens.isEmpty()) return null
        val numbers = mutableSetOf<Int>()
        for (token in tokens) {
            val match = tokenPattern.matchEntire(token) ?: return null
            val start = match.groupValues[1].toInt()
            val end = match.groupValues[2].takeIf { it.isNotEmpty() }?.toInt() ?: start
            if (start > end) return null
            for (week in start..end) if (week >= 1 && week <= totalWeeks) numbers.add(week)
        }
        return numbers.sorted()
    }
}
