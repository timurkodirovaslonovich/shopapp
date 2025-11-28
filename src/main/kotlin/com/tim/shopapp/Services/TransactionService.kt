package com.tim.shopapp.Services

import com.tim.shopapp.DTOs.CreateTransactionRequest
import com.tim.shopapp.DTOs.TransactionItemResponse
import com.tim.shopapp.DTOs.TransactionResponse
import com.tim.shopapp.Entities.Transaction
import com.tim.shopapp.Entities.TransactionItem
import com.tim.shopapp.Repositories.*
import jakarta.persistence.EntityNotFoundException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.math.BigDecimal
import java.util.Date

interface TransactionService {
    fun createTransaction(request: CreateTransactionRequest): TransactionResponse
    fun getTransactionById(id: Long): TransactionResponse
    fun getUserTransactions(userId: Long): List<TransactionResponse>
}

@Service
@Transactional
class TransactionServiceImpl(
    private val transactionRepository: TransactionRepository,
    private val transactionItemRepository: TransactionItemRepository,
    private val userRepository: UserRepository,
    private val productRepository: ProductRepository
) : TransactionService {

    override fun createTransaction(request: CreateTransactionRequest): TransactionResponse {
        val user = userRepository.findById(request.userId)
            .orElseThrow { EntityNotFoundException("User with id ${request.userId} not found") }

        // Calculate total amount
        var totalAmount = BigDecimal.ZERO
        val items = mutableListOf<TransactionItem>()

        for (itemRequest in request.items) {
            val product = productRepository.findById(itemRequest.productId)
                .orElseThrow { EntityNotFoundException("Product with id ${itemRequest.productId} not found") }

            // Check if enough stock
            if (product.count < itemRequest.count) {
                throw IllegalStateException("Not enough stock for product ${product.name}")
            }

            val itemTotalAmount = itemRequest.amount.multiply(BigDecimal(itemRequest.count))
            totalAmount = totalAmount.add(itemTotalAmount)

            val item = TransactionItem(
                product = product,
                count = itemRequest.count,
                amount = itemRequest.amount,
                totalAmount = totalAmount,
            )
            items.add(item)

            // Reduce product count
            product.count -= itemRequest.count
            productRepository.save(product)
        }

        // Check if user has enough balance
        if (user.balance < totalAmount) {
            throw IllegalStateException("Insufficient balance")
        }

        // Deduct from user balance
        user.balance = user.balance.subtract(totalAmount)
        userRepository.save(user)

        // Create transaction
        val transaction = Transaction(
            user = user,
            totalAmount = totalAmount,
            date = Date()
        )
        val savedTransaction = transactionRepository.save(transaction)

        // Save transaction items
        items.forEach {
            it.transaction = savedTransaction
            transactionItemRepository.save(it)
        }

        return mapToResponse(savedTransaction)
    }

    override fun getTransactionById(id: Long): TransactionResponse {
        val transaction = transactionRepository.findById(id)
            .orElseThrow { EntityNotFoundException("Transaction with id $id not found") }
        return mapToResponse(transaction)
    }

    override fun getUserTransactions(userId: Long): List<TransactionResponse> {
        return transactionRepository.findByUserId(userId)
            .map { mapToResponse(it) }
    }

    private fun mapToResponse(transaction: Transaction): TransactionResponse {
        val items = transaction.transactionItems.map { item ->
            TransactionItemResponse(
                id = item.id!!,
                productId = item.product?.id ?: 0,
                productName = item.product?.name ?: "",
                count = item.count,
                amount = item.amount,
                totalAmount = item.totalAmount
            )
        }

        return TransactionResponse(
            id = transaction.id!!,
            userId = transaction.user?.id ?: 0,
            totalAmount = transaction.totalAmount,
            date = transaction.date,
            items = items
        )
    }
}