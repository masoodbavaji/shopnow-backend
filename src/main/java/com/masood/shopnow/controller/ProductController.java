package com.masood.shopnow.controller;

import com.masood.shopnow.entity.Product;
import com.masood.shopnow.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private com.masood.shopnow.service.ProductService productService;

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }

    @GetMapping("/price/{price}")
    public List<Product> getProductsAbovePrice(@PathVariable double price) {
        return productService.getProductsAbovePrice(price);
    }
}