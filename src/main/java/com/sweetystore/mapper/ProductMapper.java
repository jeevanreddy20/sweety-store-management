package com.sweetystore.mapper;

import com.sweetystore.dto.ProductRequestDto;
import com.sweetystore.dto.ProductResponseDto;
import com.sweetystore.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    // Convert Request DTO to Entity
    public Product toEntity(ProductRequestDto request) {

        Product product = new Product();

        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());

        return product;
    }

    // Convert Entity to Response DTO
    public ProductResponseDto toResponseDto(Product product) {

        ProductResponseDto response = new ProductResponseDto();

        response.setId(product.getId());
        response.setName(product.getName());
        response.setPrice(product.getPrice());
        response.setQuantity(product.getQuantity());

        return response;
    }
}