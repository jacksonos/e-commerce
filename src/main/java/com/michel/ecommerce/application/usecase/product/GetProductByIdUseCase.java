package com.michel.ecommerce.application.usecase.product;

import com.michel.ecommerce.domain.model.Product;

public interface GetProductByIdUseCase {
    Product execute(Long id);
}
