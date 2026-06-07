package com.michel.ecommerce.application.usecase.product;

import com.michel.ecommerce.application.dto.CreateProductCommand;
import com.michel.ecommerce.domain.model.Product;

public interface CreateProductUseCase {
    Product execute(CreateProductCommand command);
}
