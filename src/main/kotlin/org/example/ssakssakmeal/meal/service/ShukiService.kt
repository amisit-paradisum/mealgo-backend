package org.example.ssakssakmeal.meal.service

import org.example.ssakssakmeal.meal.dto.ShukiDto
import org.example.ssakssakmeal.meal.entity.Shuki
import org.example.ssakssakmeal.meal.repository.ShukisRepository
import org.springframework.stereotype.Service

@Service
class ShukisService(
    private val shukisRepository: ShukisRepository
) {

    fun addKeyword(userId: String, keyword: String): Shuki {
        val shuki = Shuki().apply {
            this.userId = userId
            this.keyword = keyword
        }
        return shukisRepository.save(shuki)
    }

    fun deleteKeyword(userId: String, keywordId: Long) {
        val target = shukisRepository.findById(keywordId)
        if(target.isEmpty){
            throw IllegalArgumentException("해당 키워드 없음")
        }
        shukisRepository.delete(target.get())
    }

    fun getShukis(userId: String): List<ShukiDto> {
        return shukisRepository.findByUserId(userId).map { ShukiDto(it.id, it.keyword) }
    }
}
