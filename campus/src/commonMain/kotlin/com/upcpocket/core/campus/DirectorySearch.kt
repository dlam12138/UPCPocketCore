package com.upcpocket.core.campus

object DirectorySearch {
    fun allTermsMatch(terms: List<String>, fields: List<String>): Boolean =
        terms.all { term -> fields.any { field -> field.contains(term) } }
}
