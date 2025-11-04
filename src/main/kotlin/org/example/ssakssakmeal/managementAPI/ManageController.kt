package org.example.ssakssakmeal.managementAPI

import org.example.ssakssakmeal.userIO.auth.AuthService
import org.example.ssakssakmeal.userIO.auth.oauth2.JwtUtil
import org.springframework.beans.factory.annotation.Value
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/management")
class ManageController(
    @Value("\${ADMIN_KEY:blubblub}") val adminKey: String,
    val jwtUtil: JwtUtil,
    @Value("\${ADMIN_ID:blubblub}") val adminId: String,
    val authService: AuthService
) {
    ///개발 디버깅용 무한 토큰 생성기(배포할때 있으면 중간에 털리면 인생 망함) todo: todo: todo: 진짜중요한거
    @GetMapping("/givemeinfinityjwt")
    fun giveMeInfinityJwt(@RequestParam("key") key: String): ResponseEntity<String> {
        if(key != adminKey) return ResponseEntity.badRequest().body("admin only")
        val userId = ""
        authService.createUserFromIdEmailRaw(userId,"AdminEmail@AdminEmail.commitpls")
        val token = jwtUtil.createInfinityToken(adminId)
        return ResponseEntity.ok(token)
    }
}