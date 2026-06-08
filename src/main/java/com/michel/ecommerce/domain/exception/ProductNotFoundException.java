package com.michel.ecommerce.domain.exception;

import com.michel.ecommerce.domain.repository.ProductRepository;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(Long id) {
        super("Could not find product with id: " + id);
    }
}
