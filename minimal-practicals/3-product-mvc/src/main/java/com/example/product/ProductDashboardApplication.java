package com.example.product;

import com.example.product.model.Product;
import com.example.product.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProductDashboardApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductDashboardApplication.class, args);
    }

    @Bean
    public CommandLineRunner dataInitializer(ProductRepository repository) {
        return args -> {
            repository.save(new Product(null, "iPhone 15", "Electronics", 999.99));
            repository.save(new Product(null, "Samsung S24", "Electronics", 899.99));
            repository.save(new Product(null, "MacBook Pro", "Electronics", 1999.99));
            repository.save(new Product(null, "Nike Running Shoes", "Apparel", 120.00));
            repository.save(new Product(null, "Adidas Hoodie", "Apparel", 80.00));
            repository.save(new Product(null, "Java Programming Book", "Books", 45.00));
            repository.save(new Product(null, "Spring Boot Guide", "Books", 50.00));
            repository.save(new Product(null, "Office Chair", "Furniture", 150.00));
            repository.save(new Product(null, "Desk Lamp", "Furniture", 29.99));
            System.out.println("[Database Init] Preloaded sample products.");
        };
    }
}
