package com.re.btth.service.impl;

import com.re.btth.dto.request.ProductDtoRequest;
import com.re.btth.dto.response.ProductDtoResponse;
import com.re.btth.mapper.ProductMapper;
import com.re.btth.entity.Product;
import com.re.btth.repository.ProductRepository;
import com.re.btth.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    public List<ProductDtoResponse> getProducts() {
        return ProductMapper.toResponseList(productRepository.findAll());
    }

    public Optional<ProductDtoResponse> getProductById(Long id) {
        return productRepository.findById(id)
                .map(ProductMapper::toResponse);
    }

    public ProductDtoResponse createProduct(ProductDtoRequest request) {
        Product savedProduct = productRepository.save(ProductMapper.toEntity(request));
        return ProductMapper.toResponse(savedProduct);
    }
}
