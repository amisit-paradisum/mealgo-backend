package org.example.ssakssakmeal.userInfo.repository

import org.example.ssakssakmeal.Entities.UserInfoEntity
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository

@Repository
interface UserInfoRepository: CrudRepository<UserInfoEntity, String>