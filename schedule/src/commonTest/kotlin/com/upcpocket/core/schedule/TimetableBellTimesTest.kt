package com.upcpocket.core.schedule

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class TimetableBellTimesTest {
    @Test fun matchesEveryOfficialPeriod() {
        val expected = listOf(480 to 525, 530 to 575, 595 to 640, 645 to 690, 695 to 740, 840 to 885, 890 to 935, 955 to 1000, 1005 to 1050, 1140 to 1185, 1190 to 1235, 1240 to 1285)
        expected.forEachIndexed { index, (start, end) ->
            assertEquals(TimetableBellTime(start, end), TimetableBellTimes.timeForPeriod(index + 1))
        }
        for (period in listOf(Int.MIN_VALUE, 0, 13, 14, Int.MAX_VALUE)) assertNull(TimetableBellTimes.timeForPeriod(period))
    }
}
