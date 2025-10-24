package org.example.ssakssakmeal.userIO.userInfo.service

import org.example.ssakssakmeal.userIO.entities.UserInfoEntity
import org.example.ssakssakmeal.userIO.repository.UserInfoRepository
import org.example.ssakssakmeal.userIO.userInfo.dto.GetSchoolInfoResponseDto
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Service

@Service
class UserInfoService(val userInfoRepository: UserInfoRepository) {
    fun getSchoolInfo(id: String): ResponseEntity<GetSchoolInfoResponseDto> {
        val search: UserInfoEntity = userInfoRepository.findById(id).orElse(null) ?: return ResponseEntity.notFound().build()
        val schoolInfo = GetSchoolInfoResponseDto(search.school?:"", search.schoolName?:"", search.grade?:0,search.class_value?:0)
        return ResponseEntity.ok().body(schoolInfo)
    }
}