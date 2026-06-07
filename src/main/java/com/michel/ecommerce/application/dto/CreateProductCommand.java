package com.michel.ecommerce.application.dto;

import java.math.BigDecimal;

public record CreateProductCommand(
        String name,
        String description,
        BigDecimal price,
        Integer stock
) {
}
