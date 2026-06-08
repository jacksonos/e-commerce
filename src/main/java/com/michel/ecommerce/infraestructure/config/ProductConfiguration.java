package com.michel.ecommerce.infraestructure.config;

import com.michel.ecommerce.application.usecase.product.CreateProductUseCase;
import com.michel.ecommerce.application.usecase.product.CreateProductUseCaseImpl;
import com.michel.ecommerce.application.usecase.product.GetProductByIdUseCase;
import com.michel.ecommerce.application.usecase.product.GetProductByIdUseCaseImpl;
import com.michel.ecommerce.domain.repository.ProductRepository;
import com.michel.ecommerce.infraestructure.persistence.product.JpaProductRepository;
import com.michel.ecommerce.infraestructure.persistence.product.ProductRepositoryAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProductConfiguration {

    @Bean
    public ProductRepository productRepository(JpaProductRepository jpaProductRepository) {
        return new ProductRepositoryAdapter(jpaProductRepository);
    }

    @Bean
    public CreateProductUseCase createProductUseCase(ProductRepository productRepository) {
        return new CreateProductUseCaseImpl(productRepository);
    }

    @Bean
    public GetProductByIdUseCase getProductByIdUseCase(ProductRepository repository) {
        return new GetProductByIdUseCaseImpl(repository);
    }

}
