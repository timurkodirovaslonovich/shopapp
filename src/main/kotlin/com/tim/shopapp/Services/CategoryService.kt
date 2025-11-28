package com.tim.shopapp.Services

import com.tim.shopapp.DTOs.CategoryResponse
import com.tim.shopapp.DTOs.CreateCategoryRequest
import com.tim.shopapp.Entities.Category
import com.tim.shopapp.Repositories.CategoryRepository
import jakarta.persistence.EntityNotFoundException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

interface CategoryService {
    fun createCategory(request: CreateCategoryRequest): CategoryResponse
    fun getAllCategories(): List<CategoryResponse>
    fun getCategoryById(id: Long): CategoryResponse
    fun updateCategory(id: Long, request: CreateCategoryRequest): CategoryResponse
    fun deleteCategory(id: Long)
}

@Service
@Transactional
class CategoryServiceImpl(
    private val categoryRepository: CategoryRepository
) : CategoryService {

    override fun createCategory(request: CreateCategoryRequest): CategoryResponse {
        val category = Category(
            name = request.name,
            order = request.order,
            description = request.description
        )
        val saved = categoryRepository.save(category)
        return mapToResponse(saved)
    }

    override fun getAllCategories(): List<CategoryResponse> {
        return categoryRepository.findByOrderByOrderAsc()
            .map { mapToResponse(it) }
    }

    override fun getCategoryById(id: Long): CategoryResponse {
        val category = categoryRepository.findById(id)
            .orElseThrow { EntityNotFoundException("Category with id $id not found") }
        return mapToResponse(category)
    }

    override fun updateCategory(id: Long, request: CreateCategoryRequest): CategoryResponse {
        val category = categoryRepository.findById(id)
            .orElseThrow { EntityNotFoundException("Category with id $id not found") }

        category.name = request.name
        category.order = request.order
        category.description = request.description

        val updated = categoryRepository.save(category)
        return mapToResponse(updated)
    }

    override fun deleteCategory(id: Long) {
        if (!categoryRepository.existsById(id)) {
            throw EntityNotFoundException("Category with id $id not found")
        }
        categoryRepository.deleteById(id)
    }

    private fun mapToResponse(category: Category): CategoryResponse {
        return CategoryResponse(
            id = category.id!!,
            name = category.name,
            order = category.order,
            description = category.description
        )
    }
}