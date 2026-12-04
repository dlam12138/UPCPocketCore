package com.upcpocket.core.schedule

data class TimetableDateParts(val year: Int, val month: Int, val day: Int)

object TimetableDates {
    private val dateParts = Regex("([0-9]{4})-([0-9]{1,2})-([0-9]{1,2})")

    /** Parses the date fields for the caller's calendar validation. */
    fun parseDateParts(raw: String): TimetableDateParts? {
        val (year, month, day) = dateParts.matchEntire(raw)?.destructured ?: return null
        return TimetableDateParts(year.toInt(), month.toInt(), day.toInt())
    }

    fun isConsecutiveWeek(epochDays: List<Long>): Boolean =
        epochDays.size == 7 && epochDays.zipWithNext().all { (a, b) -> a != Long.MAX_VALUE && a + 1 == b }

    fun startsOnTeachingWeek(firstEpochDay: Long, termStartEpochDay: Long, week: Int): Boolean {
        if (week <= 0) return false
        val offset = (week.toLong() - 1) * 7
        if (termStartEpochDay > Long.MAX_VALUE - offset) return false
        return firstEpochDay == termStartEpochDay + offset
    }
}
