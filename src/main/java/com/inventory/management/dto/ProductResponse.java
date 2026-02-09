package com.inventory.management.dto;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class ProductResponse {
    private Long id;
    private String name;
    private String sku;
    private BigDecimal unitPrice;
    private Integer quantityInStock;
    private String categoryName;
    private LocalDateTime createdAt;
}