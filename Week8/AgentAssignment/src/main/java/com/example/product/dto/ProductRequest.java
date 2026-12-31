package com.example.product.dto;

public record ProductRequest(
        String name,
        String description,
        Double price,
        Integer quantity,
        String category
) {
}
