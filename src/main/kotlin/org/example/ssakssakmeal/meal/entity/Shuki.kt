package org.example.ssakssakmeal.meal.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id

@Entity
class Shuki {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    var id: Long = 0
    @Column(name = "user_id",length = 100, nullable = false)
    var userId: String = ""
    @Column(name = "keyword",length = 20, nullable = false)
    var keyword: String = ""
}