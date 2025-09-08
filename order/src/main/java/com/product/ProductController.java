package com.product;

import java.util.List;

import io.micronaut.http.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Controller("/products")
@Tag(name = "Products", description = "Gerenciamento de produtos")
public class ProductController {

    private final ProductRepository repository;

    public ProductController(ProductRepository repository) {
        this.repository = repository;
    }

    @Post
    @Operation(summary = "Cria um produto", description = "Cria um novo produto")
    public Product createProduct(@Body Product product) {
        return repository.save(product);
    }

    @Get
    @Operation(summary = "Lista todos os produtos", description = "Retorna uma lista de todos os produtos")
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    @Get("/search/by-name/{name}")
    @Operation(summary = "Busca produtos por nome", description = "Retorna uma lista de produtos que correspondem ao nome fornecido")
    public List<Product> getProductsByName(String name) {
        return repository.findByName(name);
    }

    @Get("/search/by-price")
    @Operation(summary = "Busca produtos por faixa de preço", description = "Retorna uma lista de produtos dentro da faixa de preço fornecida")
    public List<Product> getProductsByPriceRange(double min, double max) {
        return repository.findByPriceBetween(min, max);
    }

    @Get("/search/by-quantity/{quantity}")
    @Operation(summary = "Busca produtos por quantidade mínima", description = "Retorna uma lista de produtos com quantidade maior que a fornecida")
    public List<Product> getProductsByQuantityGreaterThan(int quantity) {
        return repository.findByQuantityGreaterThan(quantity);
    }

    @Get("/search/{id}")
    @Operation(summary = "Busca produto por ID", description = "Retorna um produto com base no ID fornecido")
    public Product getProductById(Long id) {
        return repository.findById(id).orElse(null);
    }
}
