package com.example.demo.interfaces.rest;

import com.example.demo.application.dto.ProductRequest;
import com.example.demo.application.dto.ProductResponse;

import com.example.demo.application.servive.ProductService;
import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController

@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/create")
    public ResponseEntity<ProductResponse> createProduct(@Valid @RequestBody ProductRequest productRequest) {
        ProductResponse createProduct = productService.createProduct(productRequest);
        return ResponseEntity.ok(createProduct);
    }
    @GetMapping("/ping")
    public String ping() {
        return "product-service OK";
    }


}
