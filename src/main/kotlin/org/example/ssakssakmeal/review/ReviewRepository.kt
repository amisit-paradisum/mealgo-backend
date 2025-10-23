package org.example.ssakssakmeal.repository

import org.example.ssakssakmeal.Entities.Review
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ReviewRepository : JpaRepository<Review, String> {
    fun findBySchool(school: String): MutableList<Review>
    fun findByStar(star: Int): MutableList<Review>
}