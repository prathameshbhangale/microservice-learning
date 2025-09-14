package com.microservices.product_service.controller;


import com.microservices.product_service.dto.ProductRequest;
import com.microservices.product_service.dto.ProductResponse;
import com.microservices.product_service.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/products")
@Tag(name = "Product Controller", description = "Operations related to products")
public class ProductController {

    private final ProductService productService;

    @PostMapping
    @Operation(summary = "Create a new product", description = "This endpoint allows you to create a new product in the system.")
    public ResponseEntity<?> createProduct(@RequestBody ProductRequest productRequest) {
        // Logic to create a product
        ProductResponse resp = productService.createProduct(productRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(resp);
    }

    @GetMapping
    @Operation(summary = "Get all products", description = "This endpoint retrieves all products from the system.")
    public ResponseEntity<?> getAllProducts() {
        // Logic to get all products
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get product by ID", description = "This endpoint retrieves a product by its ID.")
    public ResponseEntity<?> getProductById(@PathVariable String id) {
        // Logic to get a product by ID
        return ResponseEntity.ok(productService.getProductById(id));
    }

}
