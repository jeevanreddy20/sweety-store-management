package com.sweetystore.controller;

import com.sweetystore.dto.ProductRequestDto;
import com.sweetystore.dto.ProductResponseDto;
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
    public ProductResponseDto create(@Valid @RequestBody ProductRequestDto request) {
        return service.saveProduct(request);
    }

    @GetMapping("/{id}")
    public ProductResponseDto getById(@PathVariable Long id) throws Exception {
        return service.getById(id);
    }

    @PatchMapping("update/{id}")
    public ResponseEntity<ProductResponseDto> updateProduct(@PathVariable long id, @Valid @RequestBody ProductRequestDto product) throws Exception {
        return ResponseEntity.ok().body(service.updateProduct(id,product));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable long id) throws Exception{
        return ResponseEntity.ok().body(service.deleteProduct(id));
    }

    @GetMapping
    public List<ProductResponseDto> getAll() {
        return service.getAll();
    }
}