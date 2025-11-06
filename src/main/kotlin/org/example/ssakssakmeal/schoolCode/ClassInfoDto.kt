package org.example.ssakssakmeal.schoolCode

import kotlinx.serialization.Serializable

@Serializable
data class ClassInfoResponse(
    val classInfo: List<ClassInfoItem>
)
@Serializable
data class ClassInfoItem(
    val head: List<HeadItem>? = null,
    val row: List<ClassRow>? = null
)
@Serializable
data class HeadItem(
    val list_total_count: Int? = null,
    val RESULT: ResultInfo? = null
)
@Serializable
data class ResultInfo(
    val CODE: String? = null,
    val MESSAGE: String? = null
)

@Serializable
data class ClassRow(
    val GRADE: String?,
    val CLASS_NM: String?,
)