package org.example.ssakssakmeal.meal.service

import org.example.ssakssakmeal.meal.dto.MealRequestDto
import org.example.ssakssakmeal.meal.entity.Shuki
import org.example.ssakssakmeal.meal.repository.ShukisRepository
import org.springframework.data.domain.Sort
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
        val list = shukisRepository.findByUserId(userId)
        val target = list.firstOrNull { it.id == keywordId }
            ?: throw IllegalArgumentException("해당 키워드 없음")
        shukisRepository.delete(target)
    }

    fun getKeywords(userId: String): List<String> {
        return shukisRepository.findByUserId(userId).map { it.keyword }
    }
}
