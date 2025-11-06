package org.example.ssakssakmeal.userIO

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "user_info")
open class UserInfoEntity{
    @Id
    @Column(length = 100, unique = true, nullable = false)
    open var id: String = ""
    @Column(length = 100)
    open var email: String? = null
    @Column(length = 100)
    open var school: String? = null
    @Column(length = 200)
    open var name:String? = null
    @Column
    open var grade: Int? = null
    @Column(name = "class-value")
    open var class_value: Int? = null
    @Column(name = "school_name")
    open var schoolName:String? = null
    ///초등학교 : S 중학교 : C 고등학교: K
    @Column(name = "school_type", length = 2)
    open var schoolType: String? = null
}