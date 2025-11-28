package com.tim.shopapp.Entities

import jakarta.persistence.Column
import jakarta.persistence.Entity

@Entity
class Category(
    var name: String,
    @Column(name = "orders") var order: Long,
    var description: String
): BaseEntity()