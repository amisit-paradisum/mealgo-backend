package org.example.ssakssakmeal.userIO.userInfo

import jdk.jfr.Description
import org.example.ssakssakmeal.schoolCode.SchoolInstance
import org.example.ssakssakmeal.userIO.auth.AuthService
import org.example.ssakssakmeal.userIO.repository.UserInfoRepository
import org.example.ssakssakmeal.userIO.userInfo.dto.GetSchoolInfoResponseDto
import org.example.ssakssakmeal.userIO.userInfo.service.UserInfoService
import org.springframework.http.ResponseEntity
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/user")
class UserInfoController(
    val userInfoService: UserInfoService,
    val userInfoRepository: UserInfoRepository
) {
    @GetMapping("/getSchoolInfo")
    fun getUserSchoolInfo(): ResponseEntity<GetSchoolInfoResponseDto> {
        return userInfoService.getSchoolInfo(SecurityContextHolder.getContext().authentication.name)
    }
    @Description("info는 school 조회 api에서 조회된 학교 정보 객체로 해주세요 딴거넣으면 400")
    @PostMapping("/updateschoolinfo")
    fun updateUserSchoolInfo(@RequestBody info: String): ResponseEntity<String> {
        return userInfoService.updateSchoolInfo(SecurityContextHoldoder.getContext().authentication.name, info)
    }
    @PostMapping ("/updategradeinfo")
    fun updateUserGrade(@RequestParam grade: Int): ResponseEntity<String> {
        return userInfoService.updateUserGrade(SecurityContextHolder.getContext().authentication.name,grade)
    }
    @PostMapping("/updateclassinfo")
    fun updateUserClassInfo(@RequestParam classValue: Int): ResponseEntity<String> {
        return userInfoService.updateUserClass(SecurityContextHolder.getContext().authentication.name, classValue)
    }
}