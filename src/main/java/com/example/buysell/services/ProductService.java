package com.example.buysell.services;

import com.example.buysell.models.Product;
import com.example.buysell.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Slf4j
@Service
public class ProductService {
    private final ProductRepository productsRepository;

    public List<Product> listProducts(String title) {
        if (title != null) return productsRepository.findByTitle(title);
        else return productsRepository.findAll();
    }

    public void saveProduct(Product product) {
        log.info("Saving new {}", product);
        productsRepository.save(product);
    }

    public Product getProductById(Long id) {
        return productsRepository.findById(id).orElse(null);
    }

    public void deleteProduct(Long id) {
        productsRepository.deleteById(id);
    }
}
