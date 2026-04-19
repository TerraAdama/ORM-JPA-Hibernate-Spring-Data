package org.terra.productmanagement.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.terra.productmanagement.entities.Product;
import org.terra.productmanagement.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;

    @PostMapping
    public Product add(@RequestBody Product product) {
        return productRepository.save(product);
    }

    @GetMapping()
    public List<Product> getAll() {
        return productRepository.findAll();
    }

    @GetMapping("{id}")
    public Product get(@PathVariable Long id) {
        return productRepository.findById(id).orElse(null);
    }

    @PutMapping
    public Product update(@RequestBody Product product) {
        return productRepository.save(product);
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable Long id) {
        Optional<Product> product = productRepository.findById(id);
        product.ifPresent(productRepository::delete);
    }
}
