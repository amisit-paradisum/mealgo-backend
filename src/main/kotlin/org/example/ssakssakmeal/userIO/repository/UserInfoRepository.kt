package org.example.ssakssakmeal.userIO.repository


import org.example.ssakssakmeal.userIO.entities.UserInfoEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface UserInfoRepository: JpaRepository<UserInfoEntity, String> {
    fun findByEmail(email: String): UserInfoEntity?
}