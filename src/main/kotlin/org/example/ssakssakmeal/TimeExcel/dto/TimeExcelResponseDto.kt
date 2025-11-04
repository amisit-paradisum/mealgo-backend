package org.example.ssakssakmeal.TimeExcel.dto

data class TimeExcelResponseDto (
    val schoolCode: String,
    val date: String,
    val grade: String,
    val className: String,
    val schoolType: String,
    val timeExcel: List<TimeExcel>
) {
    data class TimeExcel (
        val perio: String,
        val timeName: String
    )
}