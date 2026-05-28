package com.re.btth.controller;

import com.re.btth.dto.request.ProductDtoRequest;
import com.re.btth.dto.response.ProductDtoResponse;
import com.re.btth.response.ApiResponse;
import com.re.btth.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductDtoResponse>>> getProducts() {
        return ResponseEntity.ok(ApiResponse.response("Products retrieved successfully", productService.getProducts()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductDtoResponse>> getProductById(@PathVariable Long id) {
        return productService.getProductById(id)
                .map(product -> ResponseEntity.ok(ApiResponse.response("Product retrieved successfully", product)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProductDtoResponse>> createProduct(@RequestBody ProductDtoRequest request) {
        return ResponseEntity.ok(ApiResponse.response("Product created successfully", productService.createProduct(request)));
    }

}
