package com.tim.shopapp.Repositories

import com.tim.shopapp.Entities.User
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional


interface UserRepository : JpaRepository<User, Long> {
    fun findByUsername(username: String): Optional<User>
}