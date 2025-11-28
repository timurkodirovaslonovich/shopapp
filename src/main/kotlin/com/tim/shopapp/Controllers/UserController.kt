package com.tim.shopapp.Controllers



import com.tim.shopapp.DTOs.AddBalanceRequest
import com.tim.shopapp.DTOs.UserBalanceResponse
import com.tim.shopapp.Entities.User
import com.tim.shopapp.Services.UserPaymentService
import com.tim.shopapp.Services.UserCreationService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.math.BigDecimal

@RestController
@RequestMapping("/api/users")
@Tag(name = "User", description = "User management APIs")
class UserController(
    private val userCreationService: UserCreationService,
    private val userPaymentService: UserPaymentService
) {

    @PostMapping
    @Operation(summary = "Create a new user")
    fun createUser(@Valid @RequestBody request: CreateUserRequest): ResponseEntity<UserResponse> {
        val user = User(
            fullname = request.fullname,
            username = request.username,
            balance = request.initialBalance ?: BigDecimal.ZERO
        )
        val created = userCreationService.createUser(user.fullname, user.username, user.balance)

        val response = UserResponse(
            id = created.id!!,
            fullname = created.fullname,
            username = created.username,
            balance = created.balance
        )
        return ResponseEntity.status(HttpStatus.CREATED).body(response)
    }

    @GetMapping("/{userId}/balance")
    @Operation(summary = "Get user balance")
    fun getUserBalance(@PathVariable userId: Long): ResponseEntity<UserBalanceResponse> {
        val balance = userPaymentService.getUserBalance(userId)
        return ResponseEntity.ok(balance)
    }

    @PostMapping("/add-balance")
    @Operation(summary = "Add balance to user account")
    fun addBalance(@Valid @RequestBody request: AddBalanceRequest): ResponseEntity<UserBalanceResponse> {
        val result = userPaymentService.addBalance(request)
        return ResponseEntity.ok(result)
    }

    @GetMapping("/{userId}")
    @Operation(summary = "Get user by ID")
    fun getUserById(@PathVariable userId: Long): ResponseEntity<UserResponse> {
        val user = userCreationService.getUserById(userId)
        val response = UserResponse(
            id = user.id!!,
            fullname = user.fullname,
            username = user.username,
            balance = user.balance
        )
        return ResponseEntity.ok(response)
    }
}

// DTOs for User
data class CreateUserRequest(
    val fullname: String,
    val username: String,
    val initialBalance: BigDecimal? = null
)

data class UserResponse(
    val id: Long,
    val fullname: String,
    val username: String,
    val balance: BigDecimal
)