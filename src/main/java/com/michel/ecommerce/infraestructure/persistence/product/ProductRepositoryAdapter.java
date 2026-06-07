package com.michel.ecommerce.infraestructure.persistence.product;

import com.michel.ecommerce.domain.model.Product;
import com.michel.ecommerce.domain.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

public class ProductRepositoryAdapter implements ProductRepository {

    private final JpaProductRepository jpaProductRepository;

    public ProductRepositoryAdapter(JpaProductRepository jpaProductRepository) {
        this.jpaProductRepository = jpaProductRepository;
    }

    @Override
    public Product save(Product product) {
        ProductEntity productEntity = ProductMapper.toEntity(product);
        ProductEntity saved = jpaProductRepository.save(productEntity);
        return ProductMapper.toDomain(saved);
    }

    @Override
    public Optional<Product> findById(Long id) {
        return jpaProductRepository.findById(id)
                .map(ProductMapper::toDomain);
    }

    @Override
    public List<Product> findAll() {
        return jpaProductRepository.findAll()
                .stream()
                .map(ProductMapper::toDomain)
                .toList();
    }

}
