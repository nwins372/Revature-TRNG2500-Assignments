package com.example.product.service;

import com.example.product.dto.ProductRequest;
import com.example.product.dto.ProductResponse;
import com.example.product.entity.Product;
import com.example.product.exception.DuplicateProductException;
import com.example.product.exception.InvalidProductException;
import com.example.product.exception.ProductNotFoundException;
import com.example.product.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
public class ProductService {

    private static final Set<String> ALLOWED_CATEGORIES =
            Set.of("ELECTRONICS", "BOOKS", "CLOTHING", "GROCERY");

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional
    public ProductResponse create(ProductRequest request) {
        validate(request);
        String normalizedName = request.name().trim();
        ensureNoDuplicate(normalizedName, request.category(), null);
        Product product = new Product(
                normalizedName,
                request.description(),
                request.price(),
                request.quantity(),
                request.category()
        );
        return ProductResponse.from(productRepository.save(product));
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> findAll() {
        return productRepository.findAll().stream().map(ProductResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public ProductResponse findById(Long id) {
        return ProductResponse.from(getProduct(id));
    }

    @Transactional
    public ProductResponse update(Long id, ProductRequest request) {
        validate(request);
        Product existing = getProduct(id);
        String normalizedName = request.name().trim();
        ensureNoDuplicate(normalizedName, request.category(), id);
        existing.update(
                normalizedName,
                request.description(),
                request.price(),
                request.quantity(),
                request.category()
        );
        return ProductResponse.from(productRepository.save(existing));
    }

    @Transactional
    public void delete(Long id) {
        Product product = getProduct(id);
        productRepository.delete(product);
    }

    private Product getProduct(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found: " + id));
    }

    private void ensureNoDuplicate(String name, String category, Long excludedId) {
        productRepository.findByNameIgnoreCaseAndCategoryIgnoreCase(name, category)
                .filter(product -> !product.getId().equals(excludedId))
                .ifPresent(product -> {
                    throw new DuplicateProductException("A product with the same name and category already exists");
                });
    }

    private void validate(ProductRequest request) {
        if (request == null) {
            throw new InvalidProductException("Product request is required");
        }

        String normalizedName = request.name() == null ? "" : request.name().trim();
        if (normalizedName.length() < 3 || normalizedName.length() > 50) {
            throw new InvalidProductException("Product name must contain 3 to 50 characters");
        }
        if (request.price() == null || request.price() <= 0 || request.price() > 100000) {
            throw new InvalidProductException("Product price must be greater than 0 and at most 100000");
        }
        if (request.quantity() == null || request.quantity() < 0 || request.quantity() > 1000) {
            throw new InvalidProductException("Product quantity must be between 0 and 1000");
        }
        if (request.category() == null || !ALLOWED_CATEGORIES.contains(request.category())) {
            throw new InvalidProductException("Category must be one of ELECTRONICS, BOOKS, CLOTHING, or GROCERY");
        }
    }
}
