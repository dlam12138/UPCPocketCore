package com.upcpocket.core.classroom

import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.booleanOrNull
import kotlinx.serialization.json.contentOrNull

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

class ClassroomProtocolException : Exception("学校返回格式已变化，请稍后重试")

/** The transport and response envelope remain the responsibility of the caller. */
object ClassroomProtocol {
    const val ALL_BUILDINGS = "全部"

    fun formFields(query: ClassroomQuery): List<Pair<String, String>> {
        require(query.building.isNotBlank() && query.building.length <= 100) { "请选择教学楼" }
        require(query.periods.isNotEmpty() && query.periods.all { it in 1..13 }) {
            "请选择 1–13 节中的至少一节"
        }
        val fields = listOf(
            "xq" to query.campus.schoolLabel,
            "date" to query.date,
            "lh" to query.building,
        )
        return fields + query.periods.distinct().sorted().map { "jc[]" to it.toString() }
    }

    fun parseData(
        data: JsonObject,
        query: ClassroomQuery,
        compatibility: ClassroomCompatibility,
    ): ClassroomResult {
        val directory = groups(data["all"])
        val free = groups(data["js"])
        if (free.keys.any { it !in directory }) invalid()

        val choices = (data["listLh"] as? JsonArray ?: invalid()).map { choice ->
            text(choice as? JsonObject ?: invalid(), "id", compatibility)
        }.distinct()
        val buildings = when {
            compatibility == ClassroomCompatibility.IOS -> (listOf(ALL_BUILDINGS) + choices).distinct()
            ALL_BUILDINGS in choices -> choices
            else -> listOf(ALL_BUILDINGS) + choices
        }

        val freeLocations = mutableMapOf<String, String>()
        for ((building, entries) in free) {
            for (entry in entries) {
                val code = text(entry, "code", compatibility)
                if (compatibility == ClassroomCompatibility.IOS && freeLocations.containsKey(code)) invalid()
                freeLocations[code] = building
            }
        }

        val directoryLocations = mutableMapOf<String, String>()
        val rooms = mutableListOf<ClassroomRoom>()
        for ((group, entries) in directory) {
            for (item in entries) {
                val code = text(item, "code", compatibility)
                val campus = text(item, "xqm", compatibility)
                val building = text(item, "jxlm", compatibility)
                if (campus != query.campus.schoolLabel || building != group ||
                    (query.building != ALL_BUILDINGS && building != query.building) ||
                    directoryLocations.put(code, group) != null
                ) invalid()
                rooms += ClassroomRoom(
                    code = code,
                    name = text(item, "name", compatibility),
                    building = building,
                    campus = campus,
                    capacity = capacity(item["num"], compatibility),
                    available = code in freeLocations,
                )
            }
        }
        for ((code, building) in freeLocations) {
            if (code !in directoryLocations ||
                (compatibility == ClassroomCompatibility.IOS && directoryLocations[code] != building)
            ) invalid()
        }
        return ClassroomResult(buildings, rooms)
    }

    private fun groups(value: JsonElement?): Map<String, List<JsonObject>> = when (value) {
        is JsonObject -> value.mapValues { (_, rows) ->
            (rows as? JsonArray ?: invalid()).map { it as? JsonObject ?: invalid() }
        }
        is JsonArray -> if (value.isEmpty()) emptyMap() else invalid()
        else -> invalid()
    }

    private fun text(item: JsonObject, key: String, mode: ClassroomCompatibility): String {
        val value = item[key] as? JsonPrimitive ?: invalid()
        if (mode == ClassroomCompatibility.IOS && !value.isString && value.booleanOrNull != null) invalid()
        val raw = value.contentOrNull ?: invalid()
        val result = if (mode == ClassroomCompatibility.IOS) raw.trim() else raw
        return result.takeIf { it.isNotBlank() } ?: invalid()
    }

    private fun capacity(value: JsonElement?, mode: ClassroomCompatibility): Int? {
        val primitive = value as? JsonPrimitive ?: return null
        val raw = primitive.contentOrNull ?: return null
        val result = if (mode == ClassroomCompatibility.ANDROID) {
            raw.toIntOrNull()
        } else {
            if (!primitive.isString && primitive.booleanOrNull != null) return null
            val number = raw.trim().toDoubleOrNull() ?: return null
            if (!number.isFinite() || number % 1 != 0.0 ||
                number !in Int.MIN_VALUE.toDouble()..Int.MAX_VALUE.toDouble()
            ) return null
            number.toInt()
        }
        return result?.takeIf { it > 0 }
    }

    private fun invalid(): Nothing = throw ClassroomProtocolException()
}
