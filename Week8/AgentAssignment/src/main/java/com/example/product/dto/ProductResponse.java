package com.example.product.dto;

import com.example.product.entity.Product;

public record ProductResponse(
        Long id,
        String name,
        String description,
        Double price,
        Integer quantity,
        String category
) {
    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getQuantity(),
                product.getCategory()
        );
    }
}
