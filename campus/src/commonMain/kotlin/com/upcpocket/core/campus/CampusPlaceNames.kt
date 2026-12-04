package com.upcpocket.core.campus

object CampusPlaceNames {
    fun searchKey(value: String): String = value.lowercase().filterNot {
        it.isWhitespace() || it in "·()（）-"
    }
}
