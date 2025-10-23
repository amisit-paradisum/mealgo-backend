package org.example.ssakssakmeal.review.dto

import java.time.OffsetDateTime

data class ReviewResponse (
    val id: Int = 0,
    val userId:String,
    val star: Int?,
    var school: String,
    val date: OffsetDateTime,
    val menu: String
)