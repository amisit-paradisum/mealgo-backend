package org.example.ssakssakmeal.TimeExcel.service

import com.fasterxml.jackson.databind.ObjectMapper
import org.example.ssakssakmeal.TimeExcel.dto.TimeExcelRequestDto
import org.example.ssakssakmeal.TimeExcel.dto.TimeExcelResponseDto
import org.springframework.stereotype.Service
import org.springframework.web.client.RestClient
import org.springframework.web.util.UriComponentsBuilder

@Service
class TimeExcelService (
    private val restClient: RestClient,
    private val objectMapper: ObjectMapper
) {
    fun getTimeExcel(request: TimeExcelRequestDto): TimeExcelResponseDto {
        val url = when (request.schoolType) {
            "S" -> UriComponentsBuilder.fromUriString("https://open.neis.go.kr/hub/elsTimetable")
            "C" -> UriComponentsBuilder.fromUriString("https://open.neis.go.kr/hub/misTimetable")
            "K" -> UriComponentsBuilder.fromUriString("https://open.neis.go.kr/hub/hisTimetable")
            else -> throw IllegalArgumentException("Invalid school type: ${request.schoolType}")
        }
            .queryParam("TYPE", "json")
            .queryParam("SD_SCHUL_CODE", request.schoolCode)
            .queryParam("GRADE", request.grade)
            .queryParam("CLASS_NM", request.className)
            .queryParam("ALL_TI_YMD", request.date)
            .queryParam("KEY", "f401e3b21fb6453ba3c0b0e4fec85650")
            .build()
            .toUri()

        val response = restClient.get()
            .uri(url)
            .retrieve()
            .body(String::class.java) ?: throw Exception("Empty response from API")

        // JSON 파싱
        val jsonNode = objectMapper.readTree(response)
        val timetableKey = when (request.schoolType) {
            "S" -> "elsTimetable"
            "C" -> "misTimetable"
            "K" -> "hisTimetable"
            else -> throw IllegalArgumentException("Invalid school type")
        }

        val timetableArray = jsonNode[timetableKey]?.get(1) ?: throw Exception("No timetable data found")

        val timeExcelList = timetableArray.map { item ->
            TimeExcelResponseDto.TimeExcel(
                perio = item["PERIO"]?.asText() ?: "",
                timeName = item["ITRT_CNTNT"]?.asText() ?: ""
            )
        }

        return TimeExcelResponseDto(
            schoolCode = request.schoolCode.toString(),
            date = request.date,
            grade = request.grade,
            className = request.className,
            schoolType = request.schoolType,
            timeExcel = timeExcelList
        )
    }
}
