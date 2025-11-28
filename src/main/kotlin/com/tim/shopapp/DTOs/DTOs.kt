package com.tim.shopapp.DTOs

import java.math.BigDecimal
import java.util.Date

// Request DTOs
data class CreateCategoryRequest(
    val name: String,
    val order: Long,
    val description: String
)

data class CreateProductRequest(
    val name: String,
    val count: Long,
    val categoryId: Long
)

data class CreateTransactionRequest(
    val userId: Long,
    val items: List<TransactionItemRequest>
)

data class TransactionItemRequest(
    val productId: Long,
    val count: Long,
    val amount: BigDecimal
)

data class AddBalanceRequest(
    val userId: Long,
    val amount: BigDecimal
)

// Response DTOs
data class CategoryResponse(
    val id: Long,
    val name: String,
    val order: Long,
    val description: String
)

data class ProductResponse(
    val id: Long,
    val name: String,
    val count: Long,
    val categoryId: Long,
    val categoryName: String
)

data class TransactionResponse(
    val id: Long,
    val userId: Long,
    val totalAmount: BigDecimal,
    val date: Date,
    val items: List<TransactionItemResponse>
)

data class TransactionItemResponse(
    val id: Long,
    val productId: Long,
    val productName: String,
    val count: Long,
    val amount: BigDecimal,
    val totalAmount: BigDecimal
)

data class UserBalanceResponse(
    val userId: Long,
    val username: String,
    val balance: BigDecimal
)