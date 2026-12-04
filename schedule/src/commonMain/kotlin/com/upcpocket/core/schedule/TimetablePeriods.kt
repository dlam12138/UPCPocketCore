package com.upcpocket.core.schedule

object TimetablePeriods {
    fun consecutiveRanges(sourcePeriods: List<Int>): List<IntRange>? {
        if (sourcePeriods.isEmpty() || sourcePeriods.any { it !in 1..14 }) return null

        val periods = sourcePeriods.distinct().sorted()
        val ranges = mutableListOf<IntRange>()
        var start = periods.first()
        var end = start
        for (period in periods.drop(1)) {
            if (period == end + 1) {
                end = period
            } else {
                ranges.add(start..end)
                start = period
                end = period
            }
        }
        ranges.add(start..end)
        return ranges
    }
}
