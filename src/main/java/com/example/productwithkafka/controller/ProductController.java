package com.example.productwithkafka.controller;

import com.example.productwithkafka.entity.ProductEntity;
import com.example.productwithkafka.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    ProductService productService;

    @PostMapping("/productsave")
    public ProductEntity savingProduct(@RequestBody ProductEntity productEntity){
        return  productService.save(productEntity);
    }

    @GetMapping("/{id}")
    public Optional<ProductEntity> findbyId(@PathVariable Long id){
        return productService.findById(id);
    }
}
