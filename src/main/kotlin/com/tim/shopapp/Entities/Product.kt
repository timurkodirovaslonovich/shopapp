package com.tim.shopapp.Entities

import jakarta.persistence.Entity
import jakarta.persistence.ManyToOne

@Entity
class Product(
    var name: String,
    var count: Long,
    @ManyToOne var category: Category
) : BaseEntity()