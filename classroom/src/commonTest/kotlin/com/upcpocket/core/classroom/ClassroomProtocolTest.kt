package com.upcpocket.core.classroom

import kotlinx.serialization.json.JsonObject
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class ClassroomProtocolTest {
    private val query = ClassroomQuery(
        ClassroomCampus.TANGDAOWAN, "2026-12-08", ClassroomProtocol.ALL_BUILDINGS, listOf(1),
    )
    private val closedProtocolMessage = "空闲教室校内协议实现已按安全要求闭源，公开仓库仅保留接口契约骨架"

    @Test
    fun formFieldsFailsClosed() {
        val exception = assertFailsWith<ClassroomProtocolException> {
            ClassroomProtocol.formFields(query)
        }
        assertEquals(closedProtocolMessage, exception.message)
    }

    @Test
    fun parseDataFailsClosedForBothCompatibilityModes() {
        val data = JsonObject(emptyMap())
        for (mode in ClassroomCompatibility.entries) {
            val exception = assertFailsWith<ClassroomProtocolException> {
                ClassroomProtocol.parseData(data, query, mode)
            }
            assertEquals(closedProtocolMessage, exception.message)
        }
    }

    @Test
    fun exceptionRetainsDefaultMessage() {
        assertEquals("学校返回格式已变化，请稍后重试", ClassroomProtocolException().message)
    }
}
