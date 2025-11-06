package org.example.ssakssakmeal.userIO.auth

import org.example.ssakssakmeal.userIO.UserInfoEntity
import org.example.ssakssakmeal.userIO.repository.UserInfoRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class UserService(
    val userInfoRepository: UserInfoRepository
) {
    @Transactional
    fun findOrCreateUserFromGoogleOauth(payload: Map<String, Any>): UserInfoEntity {
        val sub = payload["sub"] as String
        val email = payload["email"] as? String

        val user = userInfoRepository.findById(sub).orElseGet {
            UserInfoEntity().apply { this.email = email;this.id = sub }
        }

        if (user.email == null && email != null)
            user.email = email

        return userInfoRepository.save(user)
    }
    fun checkSignUpAvailable(id: String){
        userInfoRepository.findById(id)
    }
    @Transactional
    fun createUserFromRawStringId(id:String,email:String): UserInfoEntity{
        val user = userInfoRepository.findById(id).orElseGet {
            UserInfoEntity().apply { this.email = email;this.id = id }
        }

        if (user.email == null && email != null)
            user.email = email

        return userInfoRepository.save(user)
    }
}