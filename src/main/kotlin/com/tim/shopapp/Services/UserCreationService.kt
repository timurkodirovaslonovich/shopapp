package com.tim.shopapp.Services

import com.tim.shopapp.Entities.User
import com.tim.shopapp.Entities.UserPaymentTransaction
import com.tim.shopapp.Repositories.UserRepository
import jakarta.persistence.EntityNotFoundException
import org.springframework.stereotype.Service
import java.math.BigDecimal

interface UserCreationService {
    fun createUser(fullname: String, username: String, balance: BigDecimal): User
    fun getUserBalance(userId: Long): BigDecimal
    fun getUserById(userId: Long): User
//    fun getUserDepositHistory(userId: Long): List<UserPaymentTransaction>
//    fun getUserPayments(userId: Long): List<UserPaymentTransaction>
//    fun getUserTransaction(userId: Long): UserPaymentTransaction?
}


@Service
class UserCreationServiceImpl(
    private val userRepository: UserRepository,

): UserCreationService {
    override fun createUser(fullname: String, username: String, balance: BigDecimal): User {
        if (userRepository.findByUsername(username).isPresent)
            throw IllegalArgumentException("Username already taken")

        val user = User(
            fullname = fullname,
            username = username,
            balance = balance
        )

        return userRepository.save(user)
    }

    override fun getUserBalance(userId: Long): BigDecimal {
        val user = userRepository.findById(userId).orElseThrow{EntityNotFoundException("User with id $userId NOT FOUND")}
        return user.balance
    }

    override fun getUserById(userId: Long): User {
        val user = userRepository.findById(userId).get()
        return user
    }

}