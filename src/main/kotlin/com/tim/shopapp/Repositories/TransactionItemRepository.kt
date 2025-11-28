package com.tim.shopapp.Repositories

import com.tim.shopapp.Entities.TransactionItem
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository


@Repository
interface TransactionItemRepository : JpaRepository<TransactionItem, Long> {
    fun findByTransactionId(transactionId: Long): List<TransactionItem>
}