package com.upcpocket.core.campus

import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals

class PublicGuidesTest {
    @Test fun fixedValuesMatchTheContract() {
        val values = listOf(
            SportsVenueGuides.accountName to "中国石油大学体育场馆",
            SportsVenueGuides.gymMenuPath to "场地预定 → 场地预定",
            SportsVenueGuides.poolMenuPath to "场地预定 → 游泳馆预定",
            SportsVenueGuides.gymRulesUrl to "https://sports.upc.edu.cn/2023/0606/c7678a405213/page.htm",
            SportsVenueGuides.poolIntroUrl to "https://news.upc.edu.cn/info/1432/114958.htm",
            CampusPublicLinks.academicCalendar to "https://jwc.upc.edu.cn/603/list.htm",
            CampusPublicLinks.digitalCampus to "https://i.upc.edu.cn/",
            CampusPublicLinks.academicAffairs to "https://jwc.upc.edu.cn/",
            CampusPublicLinks.schoolDirectory to "https://www.upc.edu.cn/jxkydw.htm",
            CampusPublicLinks.zhidao to "https://passport.zhihuishu.com/login",
            CampusPublicLinks.weizhen to "https://upcwzedu.zhihuishu.com/",
            CampusPublicLinks.yuketang to "https://www.yuketang.cn/web",
            CampusPublicLinks.ketangpai to "https://www.ketangpai.com/",
            CampusPublicLinks.openStreetMapCopyright to "https://www.openstreetmap.org/copyright",
        )
        values.forEach { (actual, expected) -> assertContentEquals(expected.encodeToByteArray(), actual.encodeToByteArray()) }
    }

    @Test fun closedCampusEntriesAreEmpty() {
        assertEquals("", CampusPublicLinks.academicSystem, "academicSystem")
        assertEquals("", CampusPublicLinks.academicScores, "academicScores")
        assertEquals("", CampusPublicLinks.guzhenkouPower, "guzhenkouPower")
        assertEquals("", CampusPublicLinks.weeklyTimetable, "weeklyTimetable")
        assertEquals("", CampusPublicLinks.freeClassrooms, "freeClassrooms")
        assertEquals("", CampusPublicLinks.cloudClassroom, "cloudClassroom")
        assertEquals("", CampusPublicLinks.webVpnHelp, "webVpnHelp")
        assertEquals("", CampusPublicLinks.tangdaowanPower, "tangdaowanPower")
        assertEquals("", CampusPublicLinks.tangdaowanLibrarySeats, "tangdaowanLibrarySeats")
        assertEquals("", CampusPublicLinks.guzhenkouEastLibrarySeats, "guzhenkouEastLibrarySeats")
        assertEquals("", CampusPublicLinks.qiushiLibrarySeats, "qiushiLibrarySeats")
    }
}
