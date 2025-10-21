package org.example.ssakssakmeal.userIO.userInfo

import org.example.ssakssakmeal.userIO.userInfo.dto.GetSchoolInfoResponseDto
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/user")
class UserInfoController {
    @GetMapping
    fun getUserSchoolInfo(): ResponseEntity<GetSchoolInfoResponseDto> {
        return ResponseEntity.ok(GetSchoolInfoResponseDto())
    }
}