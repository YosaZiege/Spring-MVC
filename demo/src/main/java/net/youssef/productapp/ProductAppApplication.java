package net.youssef.productapp;

import net.youssef.productapp.entities.Product;
import net.youssef.productapp.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProductAppApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProductAppApplication.class, args);
    }

    @Bean
    public CommandLineRunner start(ProductRepository productRepository) {
        return args -> {
            productRepository.save(Product.builder()
                    .name("PCS")
                    .price(6000)
                    .quantity(20)
                    .build());
            productRepository.save(Product.builder()
                    .name("Telephone")
                    .price(1400)
                    .quantity(10)
                    .build());
            productRepository.save(Product.builder()
                    .name("Tablet")
                    .price(2000)
                    .quantity(5)
                    .build());
            productRepository.findAll().forEach(p->{
                System.out.println(p.toString());
            });
        };
    }
}
