package org.example.ssakssakmeal.userIO.auth

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue
import org.example.ssakssakmeal.userIO.UserInfoEntity
import org.example.ssakssakmeal.userIO.auth.dto.SignResponseDto
import org.example.ssakssakmeal.userIO.auth.entity.RefreshTokenEntity
import org.example.ssakssakmeal.userIO.auth.oauth2.JwtUtil
import org.example.ssakssakmeal.userIO.auth.repository.RefreshTokenRepository
import org.example.ssakssakmeal.userIO.repository.UserInfoRepository
import org.springframework.beans.factory.annotation.Value
import org.springframework.http.MediaType
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.util.LinkedMultiValueMap
import org.springframework.web.client.RestClient
import java.util.Base64

@Service
class AuthService(
    @Value("\${OAUTH_CLIENT_ID:blub}") val googleOauthClientId: String,
    @Value("\${OAUTH_CLIENT_SECRET:blubblub}") val googleOAuthClientSecret: String,
    @Value("\${CLIENT_REDIRECT_URI:postmessage}") val clientRedirectUri: String,
    var userInfoRepository: UserInfoRepository,
    var refreshTokenRepository: RefreshTokenRepository,
    var jwtUtil: JwtUtil,
    val userService: UserService,
    private val restClient: RestClient
) {


    fun getUserPayloadFromGoogleOauth(code: String): Map<String, Any> {
        val body = LinkedMultiValueMap<String, String>().apply {
            add("code", code)
            add("client_id", googleOauthClientId)
            add("client_secret", googleOAuthClientSecret)
            add("redirect_uri", clientRedirectUri)
            add("grant_type", "authorization_code")
        }

        val res = restClient.post()
            .uri("https://oauth2.googleapis.com/token")
            .contentType(MediaType.APPLICATION_FORM_URLENCODED)
            .body(body)
            .retrieve()
            .body(Map::class.java) ?: throw IllegalStateException("no response")

        val idToken = res["id_token"] as? String ?: throw IllegalStateException("id_token missing")
        return decodeIdToken(idToken)
    }

    fun createUserFromIdEmailRaw(id:String,email:String): UserInfoEntity {
        val u = userService.createUserFromRawStringId(id,email)
        return u
    }
    var idx= 0
    fun signIn(code: String): SignResponseDto? {
        try {
            val payload = getUserPayloadFromGoogleOauth(code)
            val user = userService.findOrCreateUserFromGoogleOauth(payload)
            val token = jwtUtil.createToken(user.id)
            val refresh = jwtUtil.createRefreshToken(user.id)
            println(token)
            println(refresh)
            refreshTokenRepository.save(RefreshTokenEntity(refresh,jwtUtil.createRefreshExpireDate()))
            return SignResponseDto(token, refresh)
        }
        catch (e: Exception) {
            println("터졌썪 " + idx++)
            println(e)
            println(e.stackTrace)
            println(e.message)
            println(e.localizedMessage)
            return null
        }
    }
    fun decodeIdToken(idToken: String): Map<String, Any> {
        val parts = idToken.split(".")
        if (parts.size != 3) throw IllegalArgumentException("invalid id_token")
        val payloadJson = String(Base64.getUrlDecoder().decode(parts[1]))
        return jacksonObjectMapper().readValue(payloadJson)
    }
    @Transactional
    fun signInWithRefresh(refreshToken: String): SignResponseDto? {
        val search = refreshTokenRepository.findById(refreshToken)
            .orElse(null)
        if(search == null) return null
        if(!jwtUtil.validateToken(search.refreshToken)) return null
        val userId = jwtUtil.getUserIdFromToken(search.refreshToken)
        if(userId.isNullOrBlank()) return null
        val newToken = jwtUtil.createToken(userId)
        val newRefresh = jwtUtil.createRefreshToken(userId)
        refreshTokenRepository.delete(search)
        refreshTokenRepository.save(RefreshTokenEntity(newRefresh,jwtUtil.createRefreshExpireDate()))
        return SignResponseDto(newToken, newRefresh)
    }
    fun refreshToken(token: String): String? {
        val search = refreshTokenRepository.findById(token)
            .orElse(null)
        if(search == null) return null
        if(!jwtUtil.validateToken(search.refreshToken)) return null
        val userId = jwtUtil.getUserIdFromToken(search.refreshToken)
        if(userId.isNullOrBlank()) return null
        val newToken = jwtUtil.createToken(userId)
        return newToken
    }
    @Transactional
    fun updateUserGrade(id: String, newGrade: Int) {
        val user = userInfoRepository.findById(id)
            .orElseThrow { IllegalArgumentException("User not found") }

        user.grade = newGrade
        // 영속성 컨텍스트가 감지해서 commit 시 자동 UPDATE
    }
    @Transactional
    fun updateUserClassValue(id: String, newClassValue: Int) {
        val user = userInfoRepository.findById(id)
        .orElseThrow { IllegalArgumentException("User not found") }
        user.class_value = newClassValue
    }

}