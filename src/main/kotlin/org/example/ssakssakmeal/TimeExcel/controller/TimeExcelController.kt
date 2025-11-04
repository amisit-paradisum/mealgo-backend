package org.example.ssakssakmeal.TimeExcel.controller

import org.example.ssakssakmeal.TimeExcel.dto.TimeExcelRequestDto
import org.example.ssakssakmeal.TimeExcel.dto.TimeExcelResponseDto
import org.example.ssakssakmeal.TimeExcel.service.TimeExcelService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/time-excel")
class TimeExcelController(
    private val timeExcelService: TimeExcelService
) {

    @PostMapping
    fun getTimeExcel(@RequestBody request: TimeExcelRequestDto): TimeExcelResponseDto {
        return timeExcelService.getTimeExcel(request)
    }
}
