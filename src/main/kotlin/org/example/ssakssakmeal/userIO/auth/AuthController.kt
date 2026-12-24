package org.example.ssakssakmeal.userIO.auth

import org.example.ssakssakmeal.userIO.auth.dto.SignInDto
import org.example.ssakssakmeal.userIO.auth.dto.SignResponseDto
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/auth")
class AuthController(val authService: AuthService) {

    @GetMapping("/signinDebug")
    fun signupDebug(@RequestParam oauth: String): ResponseEntity<SignResponseDto> {
        val res = authService.signIn(oauth)
        if(res == null) return ResponseEntity(HttpStatus.BAD_REQUEST)
        return ResponseEntity.ok(res);
    }

    @PostMapping("/signin")
    fun signup(@RequestBody oauth: SignInDto): ResponseEntity<SignResponseDto> {
        println(oauth.oauth)
        val res = authService.signIn(oauth.oauth)
        if(res == null) return ResponseEntity(HttpStatus.BAD_REQUEST)
        return ResponseEntity.ok(res);
    }

    @GetMapping("/signInWithRefresh")
    fun signInWithRefresh(@RequestHeader token: String): ResponseEntity<SignResponseDto> {
        val res = authService.signInWithRefresh(token);
        if(res == null) return ResponseEntity(HttpStatus.BAD_REQUEST)
        return ResponseEntity.ok(res)
    }
    @GetMapping("/refresh")
    fun refreshToken(@RequestHeader("refresh-token") refreshToken: String ): ResponseEntity<String> {
        val res = authService.refreshToken(refreshToken)
        if(res == null) return ResponseEntity<String>("Refresh Token Validate Failed",HttpStatus.BAD_REQUEST)
        return ResponseEntity.ok(res)
    }
}