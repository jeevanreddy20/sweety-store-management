package com.sweetystore.service;

import com.sweetystore.entity.Product;
import com.sweetystore.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product save(Product product) {
        return repository.save(product);
    }

    public Optional<Product> getById(long id) throws Exception {
        if(repository.findById(id).isPresent()){
            return repository.findById(id);
        }else{
            throw new Exception("Id not found");
        }
    }

    public List<Product> getAll() {
        return repository.findAll();
    }
}