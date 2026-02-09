package com.inventory.management.config;

import com.inventory.management.model.Category;
import com.inventory.management.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final CategoryRepository categoryRepository;

    @Override
    public void run(String... args) {
        if (categoryRepository.count() == 0) {
            Category electronics = Category.builder().name("Electronics").description("Gadgets and devices").build();
            Category furniture = Category.builder().name("Furniture").description("Home and office furniture").build();
            categoryRepository.saveAll(Arrays.asList(electronics, furniture));
            System.out.println("--> Seeded initial categories.");
        }
    }
}