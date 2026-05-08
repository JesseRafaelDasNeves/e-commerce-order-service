package com.example.order.useCases;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.order.models.Product;
import com.example.order.repositorys.ProductRepository;

@Service
public class CreateProductUseCase {

    @Autowired
    private ProductRepository productRepository;

    public Product execute(Product product) {
        return productRepository.save(product);
    }
}
