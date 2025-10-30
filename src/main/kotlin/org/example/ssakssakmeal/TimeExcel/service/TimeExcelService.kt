/*package org.example.ssakssakmeal.TimeExcel.service

import org.example.ssakssakmeal.TimeExcel.dto.TimeExcelRequestDto
import org.example.ssakssakmeal.TimeExcel.dto.TimeExcelResponseDto
import org.springframework.stereotype.Service
import org.springframework.web.client.RestClient
import org.springframework.web.client.RestTemplate
import org.springframework.web.util.UriComponentsBuilder

@Service
class TimeExcelService (
    private val restClient: RestClient,
    ) {
    fun getTimeExcel(request: TimeExcelRequestDto): TimeExcelResponseDto {
            var url = UriComponentsBuilder.fromUriString("https://open.neis.go.kr/hub/hisTimetable")
                .queryParam("")
    }
}*/