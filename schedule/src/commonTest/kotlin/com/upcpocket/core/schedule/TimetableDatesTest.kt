package com.upcpocket.core.schedule

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class TimetableDatesTest {
    @Test fun parsesOnlyTheLexicalShape() {
        assertEquals(TimetableDateParts(2028, 2, 29), TimetableDates.parseDateParts("2028-2-29"))
        assertEquals(TimetableDateParts(0, 99, 0), TimetableDates.parseDateParts("0000-99-0"))
        for (raw in listOf(" 2028-2-29", "2028-2-29 ", "202-2-29", "2028-002-1", "２０２８-2-1", "2028/2/1", "2028-2-1\n")) {
            assertNull(TimetableDates.parseDateParts(raw), raw)
        }
    }

    @Test fun checksOriginalOrderAndOverflow() {
        assertTrue(TimetableDates.isConsecutiveWeek(listOf(-3, -2, -1, 0, 1, 2, 3)))
        assertFalse(TimetableDates.isConsecutiveWeek(listOf(0, 1, 2, 3, 4, 5)))
        assertFalse(TimetableDates.isConsecutiveWeek(listOf(0, 1, 2, 3, 4, 5, 6, 7)))
        assertFalse(TimetableDates.isConsecutiveWeek(listOf(0, 1, 2, 2, 4, 5, 6)))
        assertFalse(TimetableDates.isConsecutiveWeek(listOf(0, 1, 2, 4, 5, 6, 7)))
        assertFalse(TimetableDates.isConsecutiveWeek(listOf(Long.MAX_VALUE, Long.MIN_VALUE, Long.MIN_VALUE + 1, Long.MIN_VALUE + 2, Long.MIN_VALUE + 3, Long.MIN_VALUE + 4, Long.MIN_VALUE + 5)))
        assertTrue(TimetableDates.startsOnTeachingWeek(-10, -10, 1))
        assertTrue(TimetableDates.startsOnTeachingWeek(193, -10, 30))
        assertFalse(TimetableDates.startsOnTeachingWeek(200, -10, 30))
        assertFalse(TimetableDates.startsOnTeachingWeek(0, 0, 0))
        assertFalse(TimetableDates.startsOnTeachingWeek(Long.MIN_VALUE, Long.MAX_VALUE, 2))
        assertTrue(TimetableDates.startsOnTeachingWeek(Long.MAX_VALUE, Long.MAX_VALUE - 7, 2))
    }
}
