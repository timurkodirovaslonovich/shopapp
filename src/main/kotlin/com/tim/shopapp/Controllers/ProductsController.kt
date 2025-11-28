package com.tim.shopapp.Controllers



import com.tim.shopapp.DTOs.CreateProductRequest
import com.tim.shopapp.DTOs.ProductResponse
import com.tim.shopapp.Services.ProductService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*





@RestController
@RequestMapping("/api/products")
@Tag(name = "Product", description = "Product management APIs")
class ProductController(
    private val productService: ProductService
) {

    @PostMapping
    @Operation(summary = "Create a new product")
    fun createProduct(@Valid @RequestBody request: CreateProductRequest): ResponseEntity<ProductResponse> {
        val product = productService.createProduct(request)
        return ResponseEntity.status(HttpStatus.CREATED).body(product)
    }

    @GetMapping
    @Operation(summary = "Get all products")
    fun getAllProducts(): ResponseEntity<List<ProductResponse>> {
        val products = productService.getAllProducts()
        return ResponseEntity.ok(products)
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get product by ID")
    fun getProductById(@PathVariable id: Long): ResponseEntity<ProductResponse> {
        val product = productService.getProductById(id)
        return ResponseEntity.ok(product)
    }

    @GetMapping("/category/{categoryId}")
    @Operation(summary = "Get products by category")
    fun getProductsByCategory(@PathVariable categoryId: Long): ResponseEntity<List<ProductResponse>> {
        val products = productService.getProductsByCategory(categoryId)
        return ResponseEntity.ok(products)
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update product")
    fun updateProduct(
        @PathVariable id: Long,
        @Valid @RequestBody request: CreateProductRequest
    ): ResponseEntity<ProductResponse> {
        val product = productService.updateProduct(id, request)
        return ResponseEntity.ok(product)
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete product")
    fun deleteProduct(@PathVariable id: Long): ResponseEntity<Void> {
        productService.deleteProduct(id)
        return ResponseEntity.noContent().build()
    }
}