package com.masood.shopnow;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;

import com.masood.shopnow.entity.Product;
import com.masood.shopnow.repository.ProductRepository;

@SpringBootApplication
public class ShopnowApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShopnowApplication.class, args);
    }

    // 🔥 Runs when app starts
    @Bean
    CommandLineRunner runner(ProductRepository productRepository) {
        return args -> {

            // ✅ Insert ONLY if table is empty
            if (productRepository.count() == 0) {

                productRepository.save(new Product("iPhone 15", 80000, "Apple phone"));
                productRepository.save(new Product("Samsung S23", 70000, "Samsung phone"));
                productRepository.save(new Product("OnePlus 12", 60000, "OnePlus phone"));

                System.out.println("Products inserted!");
            } else {
                System.out.println("Products already exist, skipping insert.");
            }

            productRepository.findAll()
                    .forEach(p -> System.out.println(p.getName()));
        };
    }
}