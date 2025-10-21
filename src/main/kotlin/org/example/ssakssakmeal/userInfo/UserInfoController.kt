package org.example.ssakssakmeal.userInfo

import com.nimbusds.openid.connect.sdk.claims.UserInfo
import org.example.ssakssakmeal.userInfo.dto.GetSchoolInfoResponseDto
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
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