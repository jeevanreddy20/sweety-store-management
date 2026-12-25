package com.sweetystore.controller;

import com.sweetystore.dto.ProductRequestDto;
import com.sweetystore.dto.ProductResponseDto;
import com.sweetystore.dto.StockAdjustmentRequestDto;
import com.sweetystore.exception.InsufficientStockException;
import com.sweetystore.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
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

    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable long id) throws Exception{
        return ResponseEntity.ok().body(service.deleteProduct(id));
    }

    @PatchMapping("/{id}/stock/deduct")
    public ResponseEntity<ProductResponseDto> deductStock(@PathVariable Long id, @Valid @RequestBody StockAdjustmentRequestDto request) throws InsufficientStockException {
        return ResponseEntity.ok().body(service.deductStock(id, request));
    }

    @PatchMapping("/{id}/stock/add")
    public ResponseEntity<ProductResponseDto> addStock(@PathVariable Long id, @Valid @RequestBody StockAdjustmentRequestDto request){
        return ResponseEntity.ok().body(service.addStock(id,request));
    }

    @GetMapping
    public List<ProductResponseDto> getAll() {
        return service.getAll();
    }

    @GetMapping("/low-stock/{threshold}")
    public List<ProductResponseDto> lowStockAlert(@PathVariable Integer threshold) {
        return service.getLowStockProducts(threshold);
    }

}