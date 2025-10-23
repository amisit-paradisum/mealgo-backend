package org.example.ssakssakmeal.userIO.auth.dto

data class SignResponseDto (
    val jwt:String,
    val refreshToken: String,
)