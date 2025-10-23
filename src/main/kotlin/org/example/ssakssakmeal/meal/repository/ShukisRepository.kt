package org.example.ssakssakmeal.meal.repository

import org.example.ssakssakmeal.meal.entity.Shuki
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository

@Repository
interface ShukisRepository : JpaRepository<Shuki, Long> {
    fun findByUserId(userId: String): List<Shuki>
}
