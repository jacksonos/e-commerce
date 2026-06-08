package com.michel.ecommerce.application.usecase.product;

import com.michel.ecommerce.domain.exception.ProductNotFoundException;
import com.michel.ecommerce.domain.model.Product;
import com.michel.ecommerce.domain.repository.ProductRepository;

public class GetProductByIdUseCaseImpl implements GetProductByIdUseCase {

    private final ProductRepository productRepository;

    public GetProductByIdUseCaseImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Product execute(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(id));
    }
}
