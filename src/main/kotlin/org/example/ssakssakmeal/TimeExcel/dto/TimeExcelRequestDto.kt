package org.example.ssakssakmeal.TimeExcel.dto

data class TimeExcelRequestDto (
    val schoolCode: String? = null,
    val date: String,
    val grade: String,
    val className: String,
    val schoolType: String
)