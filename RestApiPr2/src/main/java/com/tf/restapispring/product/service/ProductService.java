package com.tf.restapispring.product.service;

import com.tf.restapispring.product.api.request.ProductRequest;
import com.tf.restapispring.product.api.request.UpdateProductRequest;
import com.tf.restapispring.product.api.response.ProductResponse;
import com.tf.restapispring.product.domain.Product;
import com.tf.restapispring.product.repository.ProductRepository;
import com.tf.restapispring.product.support.ProductMapper;
import com.tf.restapispring.product.support.exception.ProductExceptionSupplier;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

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

    public ProductResponse find(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(ProductExceptionSupplier.productNotFound(id));
        return productMapper.toProductResponse(product);
    }

    public ProductResponse update(Long id, UpdateProductRequest updateProductRequest) {
        Product product = productRepository.findById(id)
                .orElseThrow(ProductExceptionSupplier.productNotFound(id));
        Product updatedProduct = productRepository.save(productMapper.toProduct(product, updateProductRequest));
        return productMapper.toProductResponse(updatedProduct);
    }

    public List<ProductResponse> findAll() {
        return productRepository.findAll().stream()
                .map(productMapper::toProductResponse)
                .collect(Collectors.toList());
    }

    public void delete(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(ProductExceptionSupplier.productNotFound(id));
        productRepository.deleteById(product.getId());
    }
}