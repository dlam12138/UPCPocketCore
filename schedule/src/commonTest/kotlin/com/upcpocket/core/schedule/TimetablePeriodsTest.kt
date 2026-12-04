package com.upcpocket.core.schedule

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class TimetablePeriodsTest {
    @Test
    fun sortsDeduplicatesAndSplitsWithoutChangingInput() {
        val source = mutableListOf(8, 4, 3, 3, 6, 7)
        assertEquals(listOf(3..4, 6..8), TimetablePeriods.consecutiveRanges(source))
        assertEquals(listOf(8, 4, 3, 3, 6, 7), source)
    }

    @Test
    fun handlesSinglePeriodsAndBoundaries() {
        assertEquals(listOf(4..4), TimetablePeriods.consecutiveRanges(listOf(4, 4)))
        assertEquals(listOf(13..14), TimetablePeriods.consecutiveRanges(listOf(14, 13)))
        assertEquals(listOf(1..1, 14..14), TimetablePeriods.consecutiveRanges(listOf(1, 14)))
    }

    @Test
    fun rejectsEmptyAndAnyOutOfRangePeriod() {
        assertNull(TimetablePeriods.consecutiveRanges(emptyList()))
        assertNull(TimetablePeriods.consecutiveRanges(listOf(0, 2)))
        assertNull(TimetablePeriods.consecutiveRanges(listOf(2, 15)))
    }
}
