package com.tim.shopapp.Entities


import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import java.math.BigDecimal

@Entity
class TransactionItem(

    @ManyToOne
    @JoinColumn(name = "product_id")
    var product: Product,

    var count: Long = 0,
    var amount: BigDecimal,
    var totalAmount: BigDecimal,

    @ManyToOne
    @JoinColumn(name = "transaction_id")
    var transaction: Transaction? = null
) : BaseEntity()
