package com.dione.inventoryservice;

import com.dione.inventoryservice.entities.Product;
import com.dione.inventoryservice.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }
    @Bean
    CommandLineRunner started(ProductRepository productRepository){
       return args -> {
           productRepository.save(Product.builder()
                           .price(1200)
                           .name("Smart Phone")
                           .quantity(20)
                   .build()); productRepository.save(Product.builder()
                           .price(1400)
                           .name("Smart Mac")
                           .quantity(10)
                   .build()); productRepository.save(Product.builder()
                           .price(5000)
                           .name("Smart Linux")
                           .quantity(30)
                   .build());
       } ;
    }
}
