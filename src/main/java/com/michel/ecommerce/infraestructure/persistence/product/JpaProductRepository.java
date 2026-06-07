package com.michel.ecommerce.infraestructure.persistence.product;

import com.michel.ecommerce.domain.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaProductRepository extends JpaRepository<ProductEntity, Long> {
}
