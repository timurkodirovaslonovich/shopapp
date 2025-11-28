package com.tim.shopapp.Entities

import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import jakarta.persistence.Temporal
import jakarta.persistence.TemporalType
import java.math.BigDecimal
import java.util.Date

@Entity
@Table(name = "transaction")
class Transaction(
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    var user: User? = null,

    @Column(name = "total_amount")
    var totalAmount: BigDecimal = BigDecimal.ZERO,

    @Temporal(TemporalType.TIMESTAMP)
    var date: Date = Date(),

    @OneToMany(mappedBy = "transaction", cascade = [CascadeType.ALL], orphanRemoval = true)
    var transactionItems: MutableList<TransactionItem> = mutableListOf()
) : BaseEntity()