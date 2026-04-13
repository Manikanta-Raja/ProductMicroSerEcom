package com.example.productwithkafka.service;

import com.example.productwithkafka.entity.ProductEntity;
import com.example.productwithkafka.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    ProductRepository productRepository;


    public ProductEntity save(ProductEntity productEntity){
        return productRepository.save(productEntity);
    }


    public Optional<ProductEntity> findById(Long id){
        return productRepository.findById(id);
    }
}
