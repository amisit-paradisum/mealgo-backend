package org.example.ssakssakmeal.userIO.auth.oauth2

import io.jsonwebtoken.*
import io.jsonwebtoken.security.Keys
import jakarta.annotation.PostConstruct
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component
import org.springframework.beans.factory.annotation.Value
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZoneOffset
import java.time.ZonedDateTime
import java.util.*
import javax.crypto.SecretKey

@Component
class JwtUtil {
    private val logger: Logger? = LoggerFactory.getLogger(JwtUtil::class.java)

    @Value("\${jwt.secret}")
    lateinit var secret: String
    private lateinit var key: SecretKey
    private val expirationMillis = 60// 60분
    private val refreshTokenExpirations = 43200 // 30일

    @PostConstruct
    fun init() {
        key = Keys.hmacShaKeyFor(secret.toByteArray())
    }
    companion object{
        val logger: Logger = LoggerFactory.getLogger(JwtUtil::class.java)
    }

    fun createToken(userId: String): String {
        val now = ZonedDateTime.now(ZoneOffset.UTC)
        val expiry = now.plusMinutes(refreshTokenExpirations.toLong())

        val nowDate = Date.from(now.toInstant())
        val expiryDate = Date.from(expiry.toInstant())

        return Jwts.builder()
            .setSubject(userId)
            .setIssuedAt(nowDate)
            .setExpiration(expiryDate)
            .signWith(key, SignatureAlgorithm.HS256)
            .compact()
    }
    fun createInfinityToken(userId: String): String {
        Companion.logger.debug("!!!!!!!!!!!!!!!!!! create InfinityToken: userId={} !!!!!!!!!!!!!!!!!!!!!!!!", userId)
        val now = ZonedDateTime.now(ZoneOffset.UTC)
        val nowDate = Date.from(now.toInstant())
        val expirationZDT = ZonedDateTime.of(
            LocalDate.of(9999, 12, 31),
            LocalTime.MAX, // 23:59:59.999999999
            ZoneId.systemDefault()
        )

        val expiryDate = Date.from(expirationZDT.toInstant())
        return Jwts.builder()
            .setSubject(userId)
            .setIssuedAt(nowDate)
            .setExpiration(expiryDate)
            .signWith(key, SignatureAlgorithm.HS256)
            .compact()
    }
    fun createRefreshExpireDate(): Date{
        val now = ZonedDateTime.now(ZoneOffset.UTC)
        val expiry = now.plusMinutes(refreshTokenExpirations.toLong())
        val expiryDate = Date.from(expiry.toInstant())
        return expiryDate
    }
    fun createRefreshToken(userId:String):String{

        val nowDate = Date.from(ZonedDateTime.now(ZoneOffset.UTC).toInstant())
        val expiryDate = createRefreshExpireDate()

        return Jwts.builder()
            .setSubject(userId)
            .setIssuedAt(nowDate)
            .setExpiration(expiryDate)
            .signWith(key, SignatureAlgorithm.HS256)
            .compact()
    }

    fun validateToken(token: String): Boolean {
        return try {
            logger?.info("token validate tryed")
            val claims = getClaims(token)
            if (claims.expiration.before(Date())) {
                logger?.info("Token validation failed: Token expired.")
                false
            } else {
                logger?.info("Token validation successful: Token is valid.")
                true
            }
        } catch (e: Exception) {
            logger?.info("Token validation failed: ${e.message}")
            false
        }
    }

    fun getUserIdFromToken(token: String): String? {
        try {
            return getClaims(token).subject
        } catch (e: ExpiredJwtException) {
            return e.claims.subject
        } catch (e: Exception) {
            return null
        }
    }

    private fun getClaims(token: String): Claims {
        return Jwts.parserBuilder()
            .setSigningKey(key)
            .build()
            .parseClaimsJws(token)
            .body
    }
}
