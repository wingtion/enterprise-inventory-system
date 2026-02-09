package com.inventory.management.service;

import com.inventory.management.dto.ProductRequest;
import com.inventory.management.dto.ProductResponse;
import com.inventory.management.model.Category;
import com.inventory.management.model.Product;
import com.inventory.management.repository.CategoryRepository;
import com.inventory.management.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor // This handles Constructor Injection (Best practice)
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Transactional
    public ProductResponse createProduct(ProductRequest request) {

        if (productRepository.existsBySku(request.getSku())) {
            throw new RuntimeException("Product with SKU " + request.getSku() + " already exists!");
        }

        // 1. Find the category
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + request.getCategoryId()));

        // 2. Map DTO to Entity (Manual mapping for now)
        Product product = Product.builder()
                .name(request.getName())
                .sku(request.getSku())
                .unitPrice(request.getUnitPrice())
                .quantityInStock(request.getQuantityInStock())
                .category(category)
                .build();

        // 3. Save to database
        Product savedProduct = productRepository.save(product);

        // 4. Map Entity back to Response DTO
        return mapToResponse(savedProduct);
    }

    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public ProductResponse updateProduct(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + request.getCategoryId()));

        product.setName(request.getName());
        product.setSku(request.getSku());
        product.setUnitPrice(request.getUnitPrice());
        product.setQuantityInStock(request.getQuantityInStock());
        product.setCategory(category);

        return mapToResponse(productRepository.save(product));
    }

    @Transactional
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }

    @Transactional
    public ProductResponse reduceStock(Long id, Integer quantity) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Check if we have enough stock before subtracting
        if (product.getQuantityInStock() < quantity) {
            throw new RuntimeException("Not enough stock! Current stock: " + product.getQuantityInStock());
        }

        product.setQuantityInStock(product.getQuantityInStock() - quantity);

        return mapToResponse(productRepository.save(product));
    }

    @Transactional
    public ProductResponse addStock(Long id, Integer quantity) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setQuantityInStock(product.getQuantityInStock() + quantity);
        return mapToResponse(productRepository.save(product));
    }

    private ProductResponse mapToResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .sku(product.getSku())
                .unitPrice(product.getUnitPrice())
                .quantityInStock(product.getQuantityInStock())
                .categoryName(product.getCategory().getName())
                .createdAt(product.getCreatedAt())
                .build();
    }
}