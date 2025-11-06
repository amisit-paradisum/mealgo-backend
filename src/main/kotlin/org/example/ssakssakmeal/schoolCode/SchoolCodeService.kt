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
                        .scheme("https")
                        .host("open.neis.go.kr")
                        .path("/hub/schoolInfo")
                        .queryParam("TYPE", "json")
                        .queryParam("pIndex", 1)
                        .queryParam("pSize", 1)
                    if(regionCode?.isNotEmpty() == true){
                        uriBuilder.queryParam("ATPT_OFCDC_SC_CODE", regionCode?:"")
                    }
                    uriBuilder
                        .queryParam("KEY", niceAPIKey)
                        .queryParam("SCHUL_NM", name)
                        .build()
                }
                .accept(MediaType.ALL)
                .retrieve()
                .body(String::class.java)
            print(response)
            val parser = Json{ignoreUnknownKeys=true}
            val json = parser.decodeFromString<SchoolInfoResponse>(response!!)
            print(json.toString())
            if(json.schoolInfo[0].head?.get(1)?.RESULT?.CODE != "INFO-000")
            {
                logger.error(json.schoolInfo[0].head?.get(1)?.RESULT?.MESSAGE?:"result is null it is custom error fuckyou")
                //return null
            }
            return json.schoolInfo[1].row!!.get(0)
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
                        .scheme("https")
                        .host("open.neis.go.kr")
                        .path("/hub/schoolInfo")
                        .queryParam("TYPE", "json")
                        .queryParam("pIndex", 1)
                        .queryParam("pSize", 1)
                    if(regionCode?.isNotEmpty() == true){
                        uriBuilder.queryParam("ATPT_OFCDC_SC_CODE", regionCode?:"")
                    }
                    uriBuilder
                        .queryParam("KEY", niceAPIKey)
                        .queryParam("SCHUL_NM", name)
                        .build()
                }
                .accept(MediaType.ALL)
                .retrieve()
                .body(String::class.java)
            val parser = Json{ignoreUnknownKeys=true}
            val json = parser.decodeFromString<SchoolInfoResponse>(response!!)
            if(json.schoolInfo[0].head?.get(1)?.RESULT?.CODE != "INFO-000")
            {
                logger.error(json.schoolInfo[0].head?.get(1)?.RESULT?.MESSAGE)
                return null
            }
            return json.schoolInfo[1].row
        }
        catch (e: Exception){
            e.printStackTrace()
            return null
        }
    }
    fun getSchoolClassInfo(schoolId: String,region:String): List<ClassRow>? {
        val response = restClient.get()
            .uri{ uriBuilder ->
                uriBuilder
                    .scheme("https")
                    .host("open.neis.go.kr")
                    .path("/hub/classInfo")
                    .queryParam("TYPE","json")
                    .queryParam("pIndex",1)
                    .queryParam("pSize",100)
                    .queryParam("SD_SCHUL_CODE", schoolId)
                    .queryParam("ATPT_OFCDC_SC_CODE", region)
                    .queryParam("KEY", niceAPIKey)
                    .queryParam("AY", LocalDate.now().year)
                    .build()
            }
            .accept(MediaType.ALL)
        .retrieve()
        .body(String::class.java)
        val parser = Json{ignoreUnknownKeys=true}
        var json = parser.decodeFromString<ClassInfoResponse>(response!!)
        if(json.classInfo[0].row?.size == 0){
            val response = restClient.get()
                .uri{ uriBuilder ->
                    uriBuilder
                        .scheme("https")
                        .host("open.neis.go.kr")
                        .path("/hub/schoolInfo")
                        .queryParam("Type","json")
                        .queryParam("pIndex",1)
                        .queryParam("pSize",100)
                        .queryParam("KEY", niceAPIKey)
                        .queryParam("SD_SCHUL_CODE", schoolId)
                        .queryParam("AY", LocalDate.now().year-1)
                        .build()
                }
                .accept(MediaType.ALL)
                .retrieve()
                .body(String::class.java)
            val parser = Json{ignoreUnknownKeys=true}
            json = parser.decodeFromString<ClassInfoResponse>(response!!)
        }
        if((json.classInfo[0].head?.get(1)?.RESULT?.CODE ?: "") != "INFO-000"){
            return null
        }
        return json.classInfo[1].row

    }
}