package com.tim.shopapp

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class ShopappApplication

fun main(args: Array<String>) {
	runApplication<ShopappApplication>(*args)
    println("http://localhost:3030/swagger-ui.html")
}
