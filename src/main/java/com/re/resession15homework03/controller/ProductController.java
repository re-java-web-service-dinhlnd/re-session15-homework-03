package com.re.resession15homework03.controller;

import com.re.resession15homework03.entity.Product;
import com.re.resession15homework03.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ProductController {

    private final ProductRepository productRepository;

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @GetMapping("/")
    public String home() {
        return "Welcome to SmartRetail Hub!";
    }
}
