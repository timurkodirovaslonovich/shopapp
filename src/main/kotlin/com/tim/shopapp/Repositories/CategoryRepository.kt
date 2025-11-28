package com.tim.shopapp.Repositories

import com.tim.shopapp.Entities.Category
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface CategoryRepository : JpaRepository<Category, Long> {
    fun findByOrderByOrderAsc(): List<Category>
}