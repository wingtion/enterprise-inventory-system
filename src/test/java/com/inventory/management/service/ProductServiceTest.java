package com.inventory.management.service;

import com.inventory.management.model.Category;
import com.inventory.management.model.Product;
import com.inventory.management.repository.ProductRepository;
import com.inventory.management.repository.CategoryRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    @DisplayName("Should reduce stock when quantity is sufficient")
    void shouldReduceStockSuccessfully() {
        Category mockCategory = Category.builder().name("Electronics").build();

        Product mockProduct = Product.builder()
                .quantityInStock(10)
                .category(mockCategory)
                .build();

        when(productRepository.findById(1L)).thenReturn(Optional.of(mockProduct));
        when(productRepository.save(any())).thenReturn(mockProduct);

        // Act
        productService.reduceStock(1L, 3);

        // Assert
        assertEquals(7, mockProduct.getQuantityInStock());
        verify(productRepository, times(1)).save(any());
    }

    @Test
    @DisplayName("Should throw exception when stock is insufficient")
    void shouldThrowExceptionWhenStockIsInsufficient() {
        // Arrange
        Product mockProduct = Product.builder()
                .quantityInStock(2)
                // no need for a category here because the code crashes BEFORE mapping
                .build();
        when(productRepository.findById(1L)).thenReturn(Optional.of(mockProduct));

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            productService.reduceStock(1L, 5);
        });

        assertEquals("Not enough stock! Current stock: 2", exception.getMessage());
        verify(productRepository, never()).save(any());
    }
}