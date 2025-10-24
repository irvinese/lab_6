package com.elkabani.firstspringboot;

import com.elkabani.firstspringboot.entities.Category;
import com.elkabani.firstspringboot.entities.Product;
import com.elkabani.firstspringboot.repositories.CategoryRepository;
import com.elkabani.firstspringboot.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataLoader implements CommandLineRunner {

    private final CategoryRepository categoryRepo;
    private final ProductRepository productRepo;

    public DataLoader(CategoryRepository categoryRepo, ProductRepository productRepo) {
        this.categoryRepo = categoryRepo;
        this.productRepo = productRepo;
    }

    @Override
    public void run(String... args) {

        Category electronics = new Category("Electronics");
        categoryRepo.save(electronics);

        Product camera = new Product("Camera", new BigDecimal("499.99"), electronics);
        productRepo.save(camera);
        System.out.println("Saved new category and product.");

        Product headphones = new Product("Headphones", new BigDecimal("149.99"), electronics);
        productRepo.save(headphones);
        System.out.println("Added second product under same category.");

        productRepo.delete(headphones);
        System.out.println("Deleted Headphones from DB.");
    }
}
