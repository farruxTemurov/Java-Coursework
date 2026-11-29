package com.tf.firstrestapi.product.service;

import com.tf.firstrestapi.product.api.request.ProductRequest;
import com.tf.firstrestapi.product.api.response.ProductResponse;
import com.tf.firstrestapi.product.domain.Product;
import com.tf.firstrestapi.product.repository.ProductRepository;
import com.tf.firstrestapi.product.support.ProductMapper;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductService(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    public ProductResponse create(ProductRequest productRequest) {
        Product product = productRepository.save(productMapper.toProduct(productRequest));
        return productMapper.toProductResponse(product);
    }
}