package com.upcpocket.core.campus

import kotlin.math.hypot
import kotlin.test.Test
import kotlin.test.assertEquals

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

    @Test fun roomOffsetsUseAsciiBoundariesAndUtf16Units() {
        assertEquals(listOf(0, 5, 10), FloorPlanRoomNumbers.matchOffsets("A123/B456/A123"))
        assertEquals(emptyList(), FloorPlanRoomNumbers.matchOffsets("XA123 A1234 1B456 A12 a123"))
        assertEquals(listOf(2, 8), FloorPlanRoomNumbers.matchOffsets("😀A123/中B456"))
        assertEquals(listOf(1), FloorPlanRoomNumbers.matchOffsets("中A123́"))
        assertEquals(emptyList(), FloorPlanRoomNumbers.matchOffsets("A12"))
    }
}
