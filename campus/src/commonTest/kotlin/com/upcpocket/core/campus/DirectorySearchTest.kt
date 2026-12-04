package com.upcpocket.core.campus

import kotlin.test.Test
import kotlin.test.assertEquals

class DirectorySearchTest {
    @Test fun matchesWholeTermsInIndividualFieldsWithoutNormalization() {
        val cases = listOf(
            Triple(listOf("北", "07"), listOf("北楼", "窗07"), true),
            Triple(listOf("北", "7"), listOf("北楼7"), true),
            Triple(listOf("北", "南"), listOf("北楼", "窗07"), false),
            Triple(listOf("北楼"), listOf("北", "楼"), false),
            Triple(emptyList(), emptyList(), true),
            Triple(listOf(""), emptyList(), false),
            Triple(listOf(""), listOf(""), true),
            Triple(listOf("a", "a"), listOf("a"), true),
            Triple(listOf("Ａ"), listOf("a"), false),
            Triple(listOf("a"), listOf("A"), false),
        )
        cases.forEach { (terms, fields, expected) ->
            assertEquals(expected, DirectorySearch.allTermsMatch(terms, fields), "terms=$terms fields=$fields")
        }
    }
}
