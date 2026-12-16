package com.sweetystore.service;

import com.sweetystore.entity.Product;
import com.sweetystore.exception.ProductNotFoundException;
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
            throw new ProductNotFoundException("Id not found..! please check the product ID");
        }
    }

    public Optional<Product> UpdateProduct(Long id, Product prod) throws Exception {
        Optional<Product> existingProduct = repository.findById(id);
        if(existingProduct.isPresent()){
            Product p1 = existingProduct.get();
            p1.setPrice(prod.getPrice());
            p1.setQuantity(prod.getQuantity());
            p1.setName(prod.getName());
            repository.save(p1);

            return  Optional.of(p1);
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

    public List<Product> getAll() {
        return repository.findAll();
    }
}