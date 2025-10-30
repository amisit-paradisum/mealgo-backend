package org.example.ssakssakmeal.schoolCode

import kotlinx.serialization.json.Json
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.http.MediaType
import org.springframework.stereotype.Service
import org.springframework.web.client.RestClient

@Service
class SchoolCodeService(
    val restClient: RestClient,
    @Value("\${NICE_API_KEY:blubblub}") val niceAPIKey: String
) {
    companion object {
        val logger = LoggerFactory.getLogger(SchoolCodeService::class.java)
    }
    fun getSchoolInfoFromSchoolName(name:String, regionCode: String?):SchoolInstance?{
        try{
            val response = restClient.get()
                .uri { uriBuilder ->
                    uriBuilder
                        .path("https://open.neis.go.kr/hub/schoolInfo")
                        .queryParam("Type", "json")
                        .queryParam("pIndex", 1)
                        .queryParam("pSize", 10)
                        .queryParam("ATPT_OFCDC_SC_CODE", regionCode?:"")
                        .queryParam("KEY", niceAPIKey)
                        .queryParam("SCHUL_NM", name)
                        .build()
                }
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .body(String::class.java)
            val json = Json.decodeFromString<SchoolInfoResponse>(response!!)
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
                        .queryParam("pSize", 10)
                        .queryParam("ATPT_OFCDC_SC_CODE", regionCode?:"")
                        .queryParam("KEY", niceAPIKey)
                        .queryParam("SCHUL_NM", name)
                        .build()
                }
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .body(String::class.java)
            val json = Json.decodeFromString<SchoolInfoResponse>(response!!)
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
}