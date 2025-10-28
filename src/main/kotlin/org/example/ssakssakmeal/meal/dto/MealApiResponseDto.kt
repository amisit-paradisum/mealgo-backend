package org.example.ssakssakmeal.meal.dto

import com.fasterxml.jackson.annotation.JsonProperty

// API 응답을 받기 위한 DTO
data class NeisApiResponse(
    val mealServiceDietInfo: List<MealServiceDietInfo>?
)

data class MealServiceDietInfo(
    val head: List<Map<String, Any>>?,
    val row: List<MealRow>?
)

data class MealRow(
    @JsonProperty("ATPT_OFCDC_SC_CODE")
    val ATPT_OFCDC_SC_CODE: String?,

    @JsonProperty("ATPT_OFCDC_SC_NM")
    val ATPT_OFCDC_SC_NM: String?,

    @JsonProperty("SD_SCHUL_CODE")
    val SD_SCHUL_CODE: String?,

    @JsonProperty("SCHUL_NM")
    val SCHUL_NM: String?,

    @JsonProperty("MMEAL_SC_CODE")
    val MMEAL_SC_CODE: String?,

    @JsonProperty("MMEAL_SC_NM")
    val MMEAL_SC_NM: String?,

    @JsonProperty("MLSV_YMD")
    val MLSV_YMD: String?,

    @JsonProperty("DDISH_NM")
    val DDISH_NM: String?,

    @JsonProperty("ORPLC_INFO")
    val ORPLC_INFO: String?,

    @JsonProperty("CAL_INFO")
    val CAL_INFO: String?,

    @JsonProperty("NTR_INFO")
    val NTR_INFO: String?
)