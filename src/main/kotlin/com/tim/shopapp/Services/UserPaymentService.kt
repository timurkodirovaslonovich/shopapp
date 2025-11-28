package com.tim.shopapp.Services

import com.tim.shopapp.DTOs.AddBalanceRequest
import com.tim.shopapp.DTOs.UserBalanceResponse
import com.tim.shopapp.Entities.UserPaymentTransaction
import com.tim.shopapp.Repositories.UserPaymentTransactionRepository
import com.tim.shopapp.Repositories.UserRepository
import jakarta.persistence.EntityNotFoundException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.Date

interface UserPaymentService {
    fun addBalance(request: AddBalanceRequest): UserBalanceResponse
    fun getUserBalance(userId: Long): UserBalanceResponse
}

@Service
@Transactional
class UserPaymentServiceImpl(
    private val userRepository: UserRepository,
    private val paymentTransactionRepository: UserPaymentTransactionRepository
) : UserPaymentService {

    override fun addBalance(request: AddBalanceRequest): UserBalanceResponse {
        val user = userRepository.findById(request.userId)
            .orElseThrow { EntityNotFoundException("User with id ${request.userId} not found") }

        // Add balance to user
        user.balance = user.balance.add(request.amount)
        val updatedUser = userRepository.save(user)

        // Create payment transaction record
        val paymentTransaction = UserPaymentTransaction(
            user = user,
            amount = request.amount,
        )
        paymentTransactionRepository.save(paymentTransaction)

        return UserBalanceResponse(
            userId = updatedUser.id!!,
            username = updatedUser.username,
            balance = updatedUser.balance
        )
    }

    override fun getUserBalance(userId: Long): UserBalanceResponse {
        val user = userRepository.findById(userId)
            .orElseThrow { EntityNotFoundException("User with id $userId not found") }

        return UserBalanceResponse(
            userId = user.id!!,
            username = user.username,
            balance = user.balance
        )
    }
}