package com.tf.firstrestapi.product.support;

import com.tf.firstrestapi.product.api.request.ProductRequest;
import com.tf.firstrestapi.product.api.response.ProductResponse;
import com.tf.firstrestapi.product.domain.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toProduct(ProductRequest productRequest) {
        return new Product(productRequest.getName());
    }

    public ProductResponse toProductResponse(Product product) {
        return new ProductResponse(product.getId(), product.getName());
    }
}