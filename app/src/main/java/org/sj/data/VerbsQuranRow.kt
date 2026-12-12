package org.sj.data

/**
 * Matches the columns you just updated in verbsquran.
 */
data class VerbsQuranRow(
    val id: Int,
    val verb: String,
    val root: String,
    val thulathibab: String?,
    val form: Int,
    val meaning: String,
    val past: String,
    val activepart: String,
    val passpart: String
)