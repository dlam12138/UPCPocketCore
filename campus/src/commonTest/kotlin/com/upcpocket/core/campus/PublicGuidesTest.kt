package com.upcpocket.core.campus

import kotlin.test.Test
import kotlin.test.assertContentEquals

class PublicGuidesTest {
    @Test fun fixedValuesMatchTheContract() {
        val values = listOf(
            SportsVenueGuides.accountName to "中国石油大学体育场馆",
            SportsVenueGuides.gymMenuPath to "场地预定 → 场地预定",
            SportsVenueGuides.poolMenuPath to "场地预定 → 游泳馆预定",
            SportsVenueGuides.gymRulesUrl to "https://sports.upc.edu.cn/2023/0606/c7678a405213/page.htm",
            SportsVenueGuides.poolIntroUrl to "https://news.upc.edu.cn/info/1432/114958.htm",
            CampusPublicLinks.academicCalendar to "https://jwc.upc.edu.cn/603/list.htm",
            CampusPublicLinks.academicSystem to "https://jwxt.upc.edu.cn/jsxsd/framework/xsMainV.htmlx",
            CampusPublicLinks.academicScores to "https://app.upc.edu.cn/site/score/index",
            CampusPublicLinks.digitalCampus to "https://i.upc.edu.cn/",
            CampusPublicLinks.academicAffairs to "https://jwc.upc.edu.cn/",
            CampusPublicLinks.schoolDirectory to "https://www.upc.edu.cn/jxkydw.htm",
            CampusPublicLinks.guzhenkouPower to "https://gzkdf.upc.edu.cn/acmswx/index.aspx",
            CampusPublicLinks.weeklyTimetable to "https://app.upc.edu.cn/site/weekschedule/index",
            CampusPublicLinks.freeClassrooms to "https://app.upc.edu.cn/freeclass/wap/default/all",
            CampusPublicLinks.zhidao to "https://passport.zhihuishu.com/login",
            CampusPublicLinks.weizhen to "https://upcwzedu.zhihuishu.com/",
            CampusPublicLinks.yuketang to "https://www.yuketang.cn/web",
            CampusPublicLinks.ketangpai to "https://www.ketangpai.com/",
            CampusPublicLinks.cloudClassroom to "https://learn.upc.edu.cn/meol/index.do",
            CampusPublicLinks.webVpnHelp to "https://appnic.upc.edu.cn/_s457/2026/0107/c25391a278495/page.psp",
            CampusPublicLinks.tangdaowanPower to "http://dfcz.upc.edu.cn/ShiYou/Default.aspx",
            CampusPublicLinks.tangdaowanLibrarySeats to "https://libspace.upc.edu.cn/libseat/",
            CampusPublicLinks.guzhenkouEastLibrarySeats to "https://office.chaoxing.com/front/third/apps/seat/index?fidEnc=e32f8fbde51f9dba&mappId=4197453",
            CampusPublicLinks.qiushiLibrarySeats to "https://office.chaoxing.com/front/third/apps/seatengine/index?fidEnc=e32f8fbde51f9dba&mappId=20853788&seatId=4258",
            CampusPublicLinks.openStreetMapCopyright to "https://www.openstreetmap.org/copyright",
        )
        values.forEach { (actual, expected) -> assertContentEquals(expected.encodeToByteArray(), actual.encodeToByteArray()) }
    }
}
