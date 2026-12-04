package com.upcpocket.core.schedule

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class TimetableTeachingWeeksTest {
    @Test fun clipsSortsAndDeduplicates() {
        assertEquals(listOf(1, 2, 3, 4, 5), TimetableTeachingWeeks.expand(listOf("0-3", "2", "4~9"), 5))
        assertEquals(listOf(1, 2, 3, 4, 5, 7, 9), TimetableTeachingWeeks.expand(listOf("1—3", "3－5", "7", "9"), 9))
        assertEquals(emptyList(), TimetableTeachingWeeks.expand(listOf("7-9"), 5))
        assertEquals(emptyList(), TimetableTeachingWeeks.expand(listOf("0", "1"), 0))
    }

    @Test fun rejectsTheWholeInputForMalformedOrReversedTokens() {
        assertNull(TimetableTeachingWeeks.expand(emptyList(), 10))
        for (token in listOf("", "3-1", "100", "1周", "单", "双", "1 - 5", "1-", "１", "1,2")) {
            assertNull(TimetableTeachingWeeks.expand(listOf("1", token), 10), token)
        }
    }
}
