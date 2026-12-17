package com.sweetystore.controller;

import com.sweetystore.entity.Product;
import com.sweetystore.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public Product create(@Valid @RequestBody Product product) {
        return service.save(product);
    }

    @GetMapping("/{id}")
    public Optional<Product> getById(@PathVariable Long id) throws Exception {
        return service.getById(id);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Optional<Product>>updateProduct(@Valid @PathVariable long id, @RequestBody Product product) throws Exception {
        return ResponseEntity.ok().body(service.UpdateProduct(id,product));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable long id) throws Exception{
        return ResponseEntity.ok().body(service.deleteProduct(id));
    }

    @GetMapping
    public List<Product> getAll() {
        return service.getAll();
    }
}