package com.michel.ecommerce.application.usecase.product;

import com.michel.ecommerce.application.dto.CreateProductCommand;
import com.michel.ecommerce.domain.model.Product;
import com.michel.ecommerce.domain.repository.ProductRepository;

import java.time.LocalDateTime;

public class CreateProductUseCaseImpl implements CreateProductUseCase {
    private final ProductRepository productRepository;

    public CreateProductUseCaseImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Product execute(CreateProductCommand command) {
        Product product = new Product(
                null,
                command.name(),
                command.description(),
                command.price(),
                command.stock(),
                LocalDateTime.now(),
                LocalDateTime.now()
        );
        return productRepository.save(product);
    }
}
