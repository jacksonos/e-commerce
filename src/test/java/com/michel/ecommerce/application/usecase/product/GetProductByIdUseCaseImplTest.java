package com.michel.ecommerce.application.usecase.product;

import com.michel.ecommerce.application.usecase.product.GetProductByIdUseCaseImpl;
import com.michel.ecommerce.domain.exception.ProductNotFoundException;
import com.michel.ecommerce.domain.model.Product;
import com.michel.ecommerce.domain.repository.ProductRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GetProductByIdUseCaseImplTest {

    @Test
    void shouldReturnProductWhenExists() {

        // Arrange

        ProductRepository repository = mock(ProductRepository.class);
        GetProductByIdUseCaseImpl useCase = new GetProductByIdUseCaseImpl(repository);
        Product product =
                new Product(
                        1L,
                        "Laptop Lenovo",
                        "ThinkPad T14",
                        BigDecimal.valueOf(4500),
                        10,
                        LocalDateTime.now(),
                        LocalDateTime.now()
                );
        when(repository.findById(1L)).thenReturn(Optional.of(product));

        // Act

        Product result = useCase.execute(1L);

        // Assert

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Laptop Lenovo", result.getName());

        //Verify

        verify(repository).findById(1L);

    }

    @Test
    void shouldThrowProductNotFoundExceptionWhenProductDoesNotExist() {

        // Arrange

        ProductRepository repository = mock(ProductRepository.class);
        GetProductByIdUseCaseImpl useCase = new GetProductByIdUseCaseImpl(repository);
        when(repository.findById(999L)).thenReturn(Optional.empty());

        // Act + Assert

        assertThrows(
                ProductNotFoundException.class,
                () -> useCase.execute(999L)
        );

        // Verify

        verify(repository).findById(999L);


    }

}
