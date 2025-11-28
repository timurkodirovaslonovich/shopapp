package com.tim.shopapp.Entities

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Table
import java.math.BigDecimal

@Entity
@Table(name = "users")
class User(
    var fullname: String,
    @Column(unique = true)
    var username: String,
    var balance: BigDecimal
) : BaseEntity()