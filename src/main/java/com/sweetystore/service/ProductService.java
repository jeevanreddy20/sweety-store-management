package com.sweetystore.service;

import com.sweetystore.dto.ProductRequestDto;
import com.sweetystore.dto.ProductResponseDto;
import com.sweetystore.entity.Product;
import com.sweetystore.exception.ProductNotFoundException;
import com.sweetystore.mapper.ProductMapper;
import com.sweetystore.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;

    public ProductService(ProductRepository repository, ProductMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public ProductResponseDto saveProduct(ProductRequestDto request) {

        Product product = mapper.toEntity(request);

        Product savedProduct = repository.save(product);

        return mapper.toResponseDto(savedProduct);
    }

    public ProductResponseDto getById(long id) throws Exception {
        Optional<Product> product = repository.findById(id);
        if(product.isPresent()){
            Product productInfo = product.get();
            return mapper.toResponseDto(productInfo);
        }else{
            throw new ProductNotFoundException("Id not found..! please check the product ID");
        }
    }

    public ProductResponseDto updateProduct(Long id, ProductRequestDto prod) throws Exception {
        Optional<Product> existingProduct = repository.findById(id);
        if(existingProduct.isPresent()){
            Product p1 = existingProduct.get();
            p1.setPrice(prod.getPrice());
            p1.setQuantity(prod.getQuantity());
            p1.setName(prod.getName());
            Product updatedProduct =repository.save(p1);

            return  mapper.toResponseDto(updatedProduct);
        }
        else{
            throw new ProductNotFoundException("product Id not found...!");
        }
    }

    public String deleteProduct(long id)throws RuntimeException{
        Optional<Product> prod = repository.findById(id);
        if(prod.isPresent()){
            repository.deleteById(id);
            return "product has been deleted";
        }
        else{
            throw new ProductNotFoundException("Id not present, Please check you  product ID");
        }
    }

    public List<ProductResponseDto> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponseDto)
                .toList();
    }
}