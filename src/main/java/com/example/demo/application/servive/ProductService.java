package com.example.demo.application.servive;

import com.example.demo.application.dto.ProductRequest;
import com.example.demo.application.dto.ProductResponse;

public interface ProductService {
    ProductResponse createProduct(ProductRequest productRequest);

}
