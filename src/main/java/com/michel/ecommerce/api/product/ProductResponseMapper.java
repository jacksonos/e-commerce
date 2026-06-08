package com.michel.ecommerce.api.product;

import com.michel.ecommerce.domain.model.Product;

public final class ProductResponseMapper {
    private ProductResponseMapper() {
    }

    public static ProductResponse toProductResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStock()
        );
    }
}
