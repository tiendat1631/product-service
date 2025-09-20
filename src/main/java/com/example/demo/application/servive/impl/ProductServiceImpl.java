package com.example.demo.application.servive.impl;

import com.example.demo.application.dto.ProductRequest;
import com.example.demo.application.dto.ProductResponse;
import com.example.demo.application.mapper.ProductMapper;
import com.example.demo.domain.model.Product;
import com.example.demo.domain.repository.ProductRepository;
import com.example.demo.application.servive.ProductService;
import lombok.RequiredArgsConstructor;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService, ProductMapper {
    private final ProductRepository productRepository;


    @Override
    public ProductResponse createProduct (ProductRequest productRequest) {
        final String name = productRequest.getName();
        final String description = productRequest.getDescription();
        final BigDecimal price = productRequest.getPrice();
        final Integer stock = productRequest.getStock();
        final String category = productRequest.getCategory();
        final boolean active = productRequest.getActive();
        // xu li da ton tai product
        if (productRepository.existsByNameIgnoreCase(name)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Product already exists");
        }

        Product product = Product.builder()
                .name(name)
                .description(description)
                .price(price)
                .stock(stock)
                .category(category)
                .active(active)
                .build();

        try {
            Product savedProduct = productRepository.save(product);
            return toResponse(savedProduct);
        }catch (DataIntegrityViolationException exception) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Product violates unique constraints");
        }
    }

    @Override
    public ProductResponse toResponse(Product p) {
        return ProductResponse.builder()
                .name(p.getName())
                .description(p.getDescription())
                .price(p.getPrice())
                .category(p.getCategory())
                .active(p.isActive())
                .build();
    }

}
