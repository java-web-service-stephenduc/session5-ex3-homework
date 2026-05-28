package com.re.btth.service;

import com.re.btth.dto.request.ProductDtoRequest;
import com.re.btth.dto.response.ProductDtoResponse;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    List<ProductDtoResponse> getProducts();

    Optional<ProductDtoResponse> getProductById(Long id);

    ProductDtoResponse createProduct(ProductDtoRequest request);
}
