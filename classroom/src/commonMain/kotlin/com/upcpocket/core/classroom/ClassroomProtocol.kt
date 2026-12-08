package com.upcpocket.core.classroom

import kotlinx.serialization.json.JsonObject

enum class ClassroomCampus(val schoolLabel: String) {
    TANGDAOWAN("唐岛湾校区"),
    GUZHENKOU("古镇口校区"),
}

data class ClassroomQuery(
    val campus: ClassroomCampus,
    val date: String,
    val building: String,
    val periods: List<Int>,
)

enum class ClassroomCompatibility { ANDROID, IOS }

data class ClassroomRoom(
    val code: String,
    val name: String,
    val building: String,
    val campus: String,
    val capacity: Int?,
    val available: Boolean,
)

data class ClassroomResult(
    val buildings: List<String>,
    val rooms: List<ClassroomRoom>,
)

class ClassroomProtocolException(message: String = "学校返回格式已变化，请稍后重试") : Exception(message)

/** 空闲教室校内协议的公开接口契约。 */
object ClassroomProtocol {
    const val ALL_BUILDINGS = "全部"

    private const val CLOSED_PROTOCOL_MESSAGE =
        "空闲教室校内协议实现已按安全要求闭源，公开仓库仅保留接口契约骨架"

    fun formFields(query: ClassroomQuery): List<Pair<String, String>> =
        throw ClassroomProtocolException(CLOSED_PROTOCOL_MESSAGE)

    fun parseData(
        data: JsonObject,
        query: ClassroomQuery,
        compatibility: ClassroomCompatibility,
    ): ClassroomResult = throw ClassroomProtocolException(CLOSED_PROTOCOL_MESSAGE)
}
