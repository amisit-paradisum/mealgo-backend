package org.example.ssakssakmeal.userIO.userInfo.service

import kotlinx.serialization.json.Json
import org.example.ssakssakmeal.schoolCode.SchoolInstance
import org.example.ssakssakmeal.userIO.UserInfoEntity
import org.example.ssakssakmeal.userIO.repository.UserInfoRepository
import org.example.ssakssakmeal.userIO.userInfo.dto.GetSchoolInfoResponseDto
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class UserInfoService(val userInfoRepository: UserInfoRepository) {
    fun getSchoolInfo(id: String): ResponseEntity<GetSchoolInfoResponseDto> {
        val search: UserInfoEntity = userInfoRepository.findById(id).orElse(null) ?: return ResponseEntity.notFound().build()
        val schoolInfo = GetSchoolInfoResponseDto(search.school?:"", search.schoolName?:"", search.grade?:0,search.class_value?:0)
        return ResponseEntity.ok().body(schoolInfo)
    }
    @Transactional
    fun updateSchoolInfo(id:String, school: String): ResponseEntity<String> {
        try {
            val schoolInfo = Json.decodeFromString<SchoolInstance>(school)
            val user = userInfoRepository.findById(id).orElse(null) ?: return ResponseEntity.notFound().build()
            user.school = schoolInfo.SD_SCHUL_CODE
            user.schoolName = schoolInfo.SCHUL_NM
            user.schoolType = if (schoolInfo.SCHUL_KND_SC_NM == "초등학교"){"S"}else if(schoolInfo.SCHUL_KND_SC_NM == "중학교"){"C"}else{"K"}
            userInfoRepository.save(user)
            return ResponseEntity.ok().build()
        }
        catch(ex: Exception) {
            return ResponseEntity.badRequest().build()
        }

    }
    @Transactional
    fun updateUserGrade(id:String, userGrade: Int): ResponseEntity<String> {
        val user = userInfoRepository.findById(id).orElse(null) ?: return ResponseEntity.notFound().build()
        user.grade = userGrade
        userInfoRepository.save(user)
        return ResponseEntity.ok().build()
    }
    @Transactional
    fun updateUserClass(id:String, userClass: Int): ResponseEntity<String> {
        val user = userInfoRepository.findById(id).orElse(null) ?: return ResponseEntity.notFound().build()
        user.class_value = userClass
        userInfoRepository.save(user)
        return ResponseEntity.ok().build()
    }
}