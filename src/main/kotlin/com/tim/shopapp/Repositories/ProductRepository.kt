package com.tim.shopapp.Repositories

import com.tim.shopapp.Entities.Category
import com.tim.shopapp.Entities.Product
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository


@Repository
interface ProductRepository : JpaRepository<Product, Long> {
    fun findByCategoryId(categoryId: Long): List<Product>
}