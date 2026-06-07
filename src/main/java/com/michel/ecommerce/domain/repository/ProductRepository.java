package com.michel.ecommerce.domain.repository;

import com.michel.ecommerce.domain.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    Product save(Product product);

    Optional<Product> findById(Long id);

    List<Product> findAll();

}
