package com.upcpocket.core.schedule

data class TimetableBellTime(val startMinute: Int, val endMinute: Int)

object TimetableBellTimes {
    // Android MIT TimetableSchedule.kt; official notice: https://news.upc.edu.cn/info/1446/98819.htm
    // Copyright (c) 2026 3beuml. See UPCPocket-Android-MIT.txt.
    private val official = listOf(
        TimetableBellTime(480, 525), TimetableBellTime(530, 575),
        TimetableBellTime(595, 640), TimetableBellTime(645, 690),
        TimetableBellTime(695, 740), TimetableBellTime(840, 885),
        TimetableBellTime(890, 935), TimetableBellTime(955, 1000),
        TimetableBellTime(1005, 1050), TimetableBellTime(1140, 1185),
        TimetableBellTime(1190, 1235), TimetableBellTime(1240, 1285),
    )

    fun timeForPeriod(period: Int): TimetableBellTime? = official.getOrNull(period - 1)
}
