package com.tim.shopapp.Controllers





import com.tim.shopapp.DTOs.TransactionResponse
import com.tim.shopapp.Services.TransactionService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/admin")
@Tag(name = "Admin", description = "Admin APIs for viewing all transactions")
class AdminController(
    private val transactionService: TransactionService
) {

    @GetMapping("/transactions")
    @Operation(summary = "Get all transactions (admin view)")
    fun getAllTransactions(): ResponseEntity<List<TransactionResponse>> {
        // Note: You'll need to add this method to TransactionService
        // For now, this is a placeholder
        return ResponseEntity.ok(emptyList())
    }
}