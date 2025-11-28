package com.tim.shopapp.Entities

import jakarta.persistence.Entity
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import java.math.BigDecimal
import java.util.Date

@Entity
class UserPaymentTransaction(

    @ManyToOne
    @JoinColumn(name = "user_id")
    var user: User,

    var amount: BigDecimal,
    var date: Date = Date()
) : BaseEntity()
