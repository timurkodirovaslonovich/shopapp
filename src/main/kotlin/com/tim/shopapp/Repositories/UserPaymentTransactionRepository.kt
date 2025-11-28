package com.tim.shopapp.Repositories

import com.tim.shopapp.Entities.UserPaymentTransaction
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository


@Repository
interface UserPaymentTransactionRepository : JpaRepository<UserPaymentTransaction, Long> {
    fun findByUserId(userId: Long): List<UserPaymentTransaction>
}

