package com.upcpocket.core.classroom

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull
import kotlin.test.assertTrue

class ClassroomProtocolTest {
    private val query = ClassroomQuery(
        ClassroomCampus.TANGDAOWAN, "2026-12-04", "全部", listOf(3, 1, 3),
    )
    private val directory = """
        {
          "all": {
            "A": [{"code":"1","name":" Room ","xqm":"唐岛湾校区","jxlm":"A","num":48.0}],
            "B": [{"code":"2","name":"Two","xqm":"唐岛湾校区","jxlm":"B"}]
          },
          "js": {"A":[{"code":"1"}]},
          "listLh": [{"id":"A"},{"id":"全部"}]
        }
    """.trimIndent()

    private fun parse(
        source: String,
        mode: ClassroomCompatibility = ClassroomCompatibility.ANDROID,
        query: ClassroomQuery = this.query,
    ): ClassroomResult = ClassroomProtocol.parseData(Json.parseToJsonElement(source).jsonObject, query, mode)

    @Test
    fun fieldsAndPeriods() {
        val expected = listOf(
            "xq" to "唐岛湾校区", "date" to "2026-12-04", "lh" to "全部",
            "jc[]" to "1", "jc[]" to "3",
        )
        assertEquals(expected, ClassroomProtocol.formFields(query))
        assertFailsWith<IllegalArgumentException> { ClassroomProtocol.formFields(query.copy(periods = listOf(14))) }
        assertFailsWith<IllegalArgumentException> { ClassroomProtocol.formFields(query.copy(building = " ")) }
    }

    @Test
    fun modesAndIntersection() {
        val android = parse(directory)
        val ios = parse(directory, ClassroomCompatibility.IOS)
        assertEquals(listOf(true, false), android.rooms.map { it.available })
        assertEquals(" Room ", android.rooms[0].name)
        assertEquals("Room", ios.rooms[0].name)
        assertNull(android.rooms[0].capacity)
        assertEquals(48, ios.rooms[0].capacity)
        assertEquals(listOf("A", "全部"), android.buildings)
        assertEquals(listOf("全部", "A"), ios.buildings)
        val crossed = directory.replace("\"js\": {\"A\"", "\"js\": {\"B\"")
        assertTrue(parse(crossed).rooms[0].available)
        assertFailsWith<ClassroomProtocolException> { parse(crossed, ClassroomCompatibility.IOS) }
    }

    @Test
    fun emptyAndOtherCampus() {
        for (mode in ClassroomCompatibility.entries) {
            assertTrue(parse("""{"all":[],"js":{},"listLh":[]}""", mode).rooms.isEmpty())
            val other = directory.replace("唐岛湾校区", "古镇口校区")
            val otherQuery = query.copy(campus = ClassroomCampus.GUZHENKOU)
            assertEquals(2, parse(other, mode, otherQuery).rooms.size)
            assertFailsWith<ClassroomProtocolException> { parse(other, mode) }
            assertFailsWith<ClassroomProtocolException> { parse(directory, mode, query.copy(building = "A")) }
        }
    }

    @Test
    fun malformedAndDuplicate() {
        val duplicateDirectory = directory.replace("\"code\":\"2\"", "\"code\":\"1\"")
        val unknownFree = directory.replace("\"js\": {\"A\":[{\"code\":\"1\"}]}",
            "\"js\": {\"A\":[{\"code\":\"9\"}]}")
        val malformed = listOf(
            """{"all":[],"listLh":[]}""",
            """{"all":[1],"js":[],"listLh":[]}""",
            duplicateDirectory,
            unknownFree,
        )
        for (mode in ClassroomCompatibility.entries) {
            for (source in malformed) {
                assertFailsWith<ClassroomProtocolException> { parse(source, mode) }
            }
        }
        val duplicateFree = directory.replace(
            "\"js\": {\"A\":[{\"code\":\"1\"}]}",
            "\"js\": {\"A\":[{\"code\":\"1\"},{\"code\":\"1\"}]}",
        )
        assertTrue(parse(duplicateFree).rooms[0].available)
        assertFailsWith<ClassroomProtocolException> { parse(duplicateFree, ClassroomCompatibility.IOS) }
    }

    @Test
    fun emptyFreeAndSpecifiedBuilding() {
        val noFree = directory.replace("\"js\": {\"A\":[{\"code\":\"1\"}]}", "\"js\": []")
        val oneBuilding = """{"all":{"A":[{"code":"1","name":"101","xqm":"古镇口校区","jxlm":"A"}]},"js":{"A":[{"code":"1"}]},"listLh":[{"id":"A"}]}"""
        for (mode in ClassroomCompatibility.entries) {
            val rooms = parse(noFree, mode).rooms
            assertEquals(2, rooms.size)
            assertTrue(rooms.none { it.available })
            val specified = query.copy(campus = ClassroomCampus.GUZHENKOU, building = "A")
            assertEquals(listOf(true), parse(oneBuilding, mode, specified).rooms.map { it.available })
        }
    }

    @Test
    fun missingAndMalformedFields() {
        val badInputs = listOf(
            """{"js":[],"listLh":[]}""",
            """{"all":[],"js":[]}""",
            """{"all":{},"js":{"unknown":[]},"listLh":[]}""",
            """{"all":{"A":{}},"js":[],"listLh":[]}""",
            """{"all":{"A":[1]},"js":[],"listLh":[]}""",
            directory.replace("\"code\":\"1\"", "\"code\":\" \""),
        )
        for (mode in ClassroomCompatibility.entries) {
            for (input in badInputs) {
                assertFailsWith<ClassroomProtocolException> { parse(input, mode) }
            }
        }
    }

    @Test
    fun primitiveTextAndStringCapacity() {
        val booleanName = directory.replace("\"name\":\" Room \"", "\"name\":true")
        assertEquals("true", parse(booleanName).rooms[0].name)
        assertFailsWith<ClassroomProtocolException> { parse(booleanName, ClassroomCompatibility.IOS) }
        val numericName = directory.replace("\"name\":\" Room \"", "\"name\":123")
        for (mode in ClassroomCompatibility.entries) {
            assertEquals("123", parse(numericName, mode).rooms[0].name)
            val integerCapacity = directory.replace("\"num\":48.0", "\"num\":\"48\"")
            assertEquals(48, parse(integerCapacity, mode).rooms[0].capacity)
        }
        val decimalCapacity = directory.replace("\"num\":48.0", "\"num\":\"48.0\"")
        assertNull(parse(decimalCapacity).rooms[0].capacity)
        assertEquals(48, parse(decimalCapacity, ClassroomCompatibility.IOS).rooms[0].capacity)
    }

}
