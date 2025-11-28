package com.tim.shopapp.Services

import com.tim.shopapp.DTOs.CreateProductRequest
import com.tim.shopapp.DTOs.ProductResponse
import com.tim.shopapp.Entities.Product
import com.tim.shopapp.Repositories.CategoryRepository
import com.tim.shopapp.Repositories.ProductRepository
import jakarta.persistence.EntityNotFoundException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

interface ProductService {
    fun createProduct(request: CreateProductRequest): ProductResponse
    fun getAllProducts(): List<ProductResponse>
    fun getProductById(id: Long): ProductResponse
    fun getProductsByCategory(categoryId: Long): List<ProductResponse>
    fun updateProduct(id: Long, request: CreateProductRequest): ProductResponse
    fun deleteProduct(id: Long)
}

@Service
@Transactional
class ProductServiceImpl(
    private val productRepository: ProductRepository,
    private val categoryRepository: CategoryRepository
) : ProductService {

    override fun createProduct(request: CreateProductRequest): ProductResponse {
        val category = categoryRepository.findById(request.categoryId)
            .orElseThrow { EntityNotFoundException("Category with id ${request.categoryId} not found") }

        val product = Product(
            name = request.name,
            count = request.count,
            category = category
        )

        val saved = productRepository.save(product)
        return mapToResponse(saved)
    }

    override fun getAllProducts(): List<ProductResponse> {
        return productRepository.findAll()
            .map { mapToResponse(it) }
    }

    override fun getProductById(id: Long): ProductResponse {
        val product = productRepository.findById(id)
            .orElseThrow { EntityNotFoundException("Product with id $id not found") }
        return mapToResponse(product)
    }

    override fun getProductsByCategory(categoryId: Long): List<ProductResponse> {
        return productRepository.findByCategoryId(categoryId)
            .map { mapToResponse(it) }
    }

    override fun updateProduct(id: Long, request: CreateProductRequest): ProductResponse {
        val product = productRepository.findById(id)
            .orElseThrow { EntityNotFoundException("Product with id $id not found") }

        val category = categoryRepository.findById(request.categoryId)
            .orElseThrow { EntityNotFoundException("Category with id ${request.categoryId} not found") }

        product.name = request.name
        product.count = request.count
        product.category = category

        val updated = productRepository.save(product)
        return mapToResponse(updated)
    }

    override fun deleteProduct(id: Long) {
        if (!productRepository.existsById(id)) {
            throw EntityNotFoundException("Product with id $id not found")
        }
        productRepository.deleteById(id)
    }

    private fun mapToResponse(product: Product): ProductResponse {
        return ProductResponse(
            id = product.id!!,
            name = product.name,
            count = product.count,
            categoryId = product.category?.id ?: 0,
            categoryName = product.category?.name ?: ""
        )
    }
}