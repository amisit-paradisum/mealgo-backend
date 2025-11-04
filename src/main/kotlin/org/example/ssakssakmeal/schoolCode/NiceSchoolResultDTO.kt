package org.example.ssakssakmeal.schoolCode
import io.swagger.v3.oas.annotations.media.Schema
import kotlinx.serialization.Serializable
@Serializable
data class SchoolInfoResponse(
    val head: Head,
    val row: List<SchoolInstance>
)

@Serializable
data class Head(
    val list_total_count: Int,
    val RESULT: Result
)

@Serializable
data class Result(
    val CODE: String,
    val MESSAGE: String
)

@Serializable
data class SchoolInstance (
    @Schema(description = "시도교육청코드")
    val ATPT_OFCDC_SC_CODE: String,

    @Schema(description = "시도교육청명")
    val ATPT_OFCDC_SC_NM: String,

    @Schema(description = "행정표준코드")
    val SD_SCHUL_CODE: String,

    @Schema(description = "학교명")
    val SCHUL_NM: String,

    @Schema(description = "영문학교명")
    val ENG_SCHUL_NM: String,

    @Schema(description = "학교종류명")
    val SCHUL_KND_SC_NM: String,

    @Schema(description = "시도명")
    val LCTN_SC_NM: String,

    @Schema(description = "관할조직명")
    val JU_ORG_NM: String,

    @Schema(description = "설립명")
    val FOND_SC_NM: String,

    @Schema(description = "도로명우편번호")
    val ORG_RDNZC: String,

    @Schema(description = "도로명주소")
    val ORG_RDNMA: String,

    @Schema(description = "도로명상세주소")
    val ORG_RDNDA: String,

    @Schema(description = "전화번호")
    val ORG_TELNO: String,

    @Schema(description = "홈페이지주소")
    val HMPG_ADRES: String,

    @Schema(description = "남녀공학구분명")
    val COEDU_SC_NM: String,

    @Schema(description = "팩스번호")
    val ORG_FAXNO: String,

    @Schema(description = "고등학교구분명")
    val HS_SC_NM: String?,

    @Schema(description = "산업체특별학급존재여부")
    val INDST_SPECL_CCCCL_EXST_YN: String,

    @Schema(description = "고등학교일반전문구분명")
    val HS_GNRL_BUSNS_SC_NM: String,

    @Schema(description = "특수목적고등학교계열명")
    val SPCLY_PURPS_HS_ORD_NM: String?,

    @Schema(description = "입시전후기구분명")
    val ENE_BFE_SEHF_SC_NM: String,

    @Schema(description = "주야구분명")
    val DGHT_SC_NM: String,

    @Schema(description = "설립일자")
    val FOND_YMD: String,

    @Schema(description = "개교기념일")
    val FOAS_MEMRD: String,

    @Schema(description = "수정일자")
    val LOAD_DTM: String
)