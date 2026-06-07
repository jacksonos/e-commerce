package com.michel.ecommerce.api.product;

import com.michel.ecommerce.application.dto.CreateProductCommand;
import com.michel.ecommerce.application.usecase.product.CreateProductUseCase;
import com.michel.ecommerce.domain.model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final CreateProductUseCase createProductUseCase;

    public ProductController(CreateProductUseCase createProductUseCase) {
        this.createProductUseCase = createProductUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product createProduct(
            @RequestBody CreateProductRequest createProductRequest) {

        return createProductUseCase.execute(
                new CreateProductCommand(
                        createProductRequest.name(),
                        createProductRequest.description(),
                        createProductRequest.price(),
                        createProductRequest.stock()
                )
        );
    }
}
