package com.michel.ecommerce.application.usecase.product;

import com.michel.ecommerce.application.dto.CreateProductCommand;
import com.michel.ecommerce.application.usecase.product.CreateProductUseCaseImpl;
import com.michel.ecommerce.application.usecase.product.GetProductByIdUseCaseImpl;
import com.michel.ecommerce.domain.model.Product;
import com.michel.ecommerce.domain.repository.ProductRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.mock;

class CreateProductUseCaseImplTest {

    @Test
    void shouldCreateProductSuccessfully() {

        // Arrange

        ProductRepository productRepository = mock(ProductRepository.class);
        CreateProductUseCaseImpl createProductUseCaseImpl = new CreateProductUseCaseImpl(productRepository);
        CreateProductCommand command = new CreateProductCommand(
                "Laptop Lenovo",
                "ThinkPad 14",
                BigDecimal.valueOf(4500),
                10
        );

        Product savedProduct = new Product(
                1L,
                "Laptop Lenovo",
                "ThinkPad 14",
                BigDecimal.valueOf(4500),
                10,
                LocalDateTime.now(),
                LocalDateTime.now()
        );
        when(productRepository.save(any(Product.class))).thenReturn(savedProduct);

        // Act

        Product result = createProductUseCaseImpl.execute(command);

        // Assert

        assertNotNull(result);
        assertEquals("Laptop Lenovo", result.getName());
        assertEquals(BigDecimal.valueOf(4500), result.getPrice());

        // Verify

        verify(productRepository, times(1)).save(any(Product.class));

    }

}
