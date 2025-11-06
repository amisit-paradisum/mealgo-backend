package org.example.ssakssakmeal.schoolCode

import kotlinx.serialization.json.Json
import org.example.ssakssakmeal.jsonConfig.IgnoreJsonParserConfig
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.http.MediaType
import org.springframework.stereotype.Service
import org.springframework.web.client.RestClient
import java.time.Instant
import java.time.LocalDate

@Service
class SchoolCodeService(
    val restClient: RestClient,
    @Value("\${NICE_API_KEY:blubblub}") val niceAPIKey: String,
    private val ignoreJsonParser: Json
) {

    companion object {
        val logger = LoggerFactory.getLogger(SchoolCodeService::class.java)
    }
    fun getSchoolInfoFromSchoolName(name:String, regionCode: String?):SchoolInstance?{
        try{
            println("logggerrererer2")
            val response = restClient.get()
                .uri { uriBuilder ->
                    uriBuilder
                        .path("https://open.neis.go.kr/hub/schoolInfo")
                        .queryParam("Type", "json")
                        .queryParam("pIndex", 1)
                        .queryParam("pSize", 1)
                        .queryParam("ATPT_OFCDC_SC_CODE", regionCode?:"")
                        .queryParam("KEY", niceAPIKey)
                        .queryParam("SCHUL_NM", name)
                        .build()
                }
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .body(String::class.java)
            val json = ignoreJsonParser.decodeFromString<SchoolInfoResponse>(response!!)
            if(json.head.RESULT.CODE != "INFO-000")
            {
                logger.error(json.head.RESULT.MESSAGE)
                return null
            }
            return json.row[0]
        }
        catch (e: Exception){
            e.printStackTrace()
            return null
        }
    }
    fun getSchoolInfosFromSchoolName(name:String, count:Int,regionCode: String?):List<SchoolInstance>?{
        try{
            val response = restClient.get()
                .uri { uriBuilder ->
                    uriBuilder
                        .path("https://open.neis.go.kr/hub/schoolInfo")
                        .queryParam("Type", "json")
                        .queryParam("pIndex", 1)
                        .queryParam("pSize", count)
                        .queryParam("ATPT_OFCDC_SC_CODE", regionCode?:"")
                        .queryParam("KEY", niceAPIKey)
                        .queryParam("SCHUL_NM", name)
                        .build()
                }
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .body(String::class.java)
            val json = ignoreJsonParser.decodeFromString<SchoolInfoResponse>(response!!)
            if(json.head.RESULT.CODE != "INFO-000")
            {
                logger.error(json.head.RESULT.MESSAGE)
                return null
            }
            return json.row
        }
        catch (e: Exception){
            e.printStackTrace()
            return null
        }
    }
    fun getSchoolClassInfo(schoolId: String): List<ClassRow>? {
        val response = restClient.get()
            .uri{ uriBuilder ->
                uriBuilder
                    .path("https://open.neis.go.kr/hub/classInfo")
                    .queryParam("Type","json")
                    .queryParam("pIndex",1)
                    .queryParam("pSize",100)
                    .queryParam("SD_SCHUL_CODE", schoolId)
                    .queryParam("AY", LocalDate.now().year)
                    .build()
            }
            .accept(MediaType.APPLICATION_JSON)
        .retrieve()
        .body(String::class.java)
        var json = ignoreJsonParser.decodeFromString<ClassInfoResponse>(response!!)
        if(json.classInfo[0].row?.size == 0){
            val response = restClient.get()
                .uri{ uriBuilder ->
                    uriBuilder
                        .path("https://open.neis.go.kr/hub/classInfo")
                        .queryParam("Type","json")
                        .queryParam("pIndex",1)
                        .queryParam("pSize",100)
                        .queryParam("SD_SCHUL_CODE", schoolId)
                        .queryParam("AY", LocalDate.now().year-1)
                        .build()
                }
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .body(String::class.java)
            json = ignoreJsonParser.decodeFromString<ClassInfoResponse>(response!!)
        }
        if((json.classInfo[0].head?.get(0)?.RESULT?.CODE ?: "") != "INFO-000"){
            return null
        }
        return json.classInfo[0].row

    }
}