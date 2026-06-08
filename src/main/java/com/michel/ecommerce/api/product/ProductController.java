package com.michel.ecommerce.api.product;

import com.michel.ecommerce.application.dto.CreateProductCommand;
import com.michel.ecommerce.application.usecase.product.CreateProductUseCase;
import com.michel.ecommerce.application.usecase.product.GetProductByIdUseCase;
import com.michel.ecommerce.domain.model.Product;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final CreateProductUseCase createProductUseCase;
    private final GetProductByIdUseCase getProductByIdUseCase;

    public ProductController(CreateProductUseCase createProductUseCase, GetProductByIdUseCase getProductByIdUseCase) {
        this.createProductUseCase = createProductUseCase;
        this.getProductByIdUseCase = getProductByIdUseCase;
    }

    @GetMapping("/{id}")
    public ProductResponse getById(
            @PathVariable Long id) {

        return ProductResponseMapper.toProductResponse(
                getProductByIdUseCase.execute(id)
        );
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product createProduct(
            @Valid
            @RequestBody
            CreateProductRequest createProductRequest) {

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
