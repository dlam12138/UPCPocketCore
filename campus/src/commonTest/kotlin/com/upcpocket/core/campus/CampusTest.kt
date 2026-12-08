package com.upcpocket.core.campus

import kotlin.math.hypot
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class CampusTest {
    @Test fun searchKeysRemoveOnlySpecifiedCharacters() {
        assertEquals("ab中文_./", CampusPlaceNames.searchKey(" A·B (中）-文\t_./"))
        assertEquals("", CampusPlaceNames.searchKey(" \n（）-·"))
    }

    @Test fun distancePreservesBothCalculationOrders() {
        val longitude = 0.00123456789
        val latitude = -0.00987654321
        val scale = 0.8123456789
        assertEquals(hypot(longitude * 111195.0 * scale, latitude * 111195.0), CampusDistance.meters(longitude, latitude, scale, true))
        assertEquals(hypot(longitude * scale, latitude) * 111195.0, CampusDistance.meters(longitude, latitude, scale, false))
        assertEquals(0.0, CampusDistance.meters(0.0, 0.0, scale, true))
    }

    @Test fun roomOffsetsFailClosed() {
        val exception = assertFailsWith<UnsupportedOperationException> {
            FloorPlanRoomNumbers.matchOffsets("A123")
        }
        assertEquals("古镇口卓越楼房号解析实现已按安全要求闭源，公开仓库仅保留接口骨架", exception.message)
    }
}
