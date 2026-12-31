package com.example.product;

import com.example.product.entity.Product;
import com.example.product.repository.ProductRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ProductIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ProductRepository productRepository;

    @BeforeEach
    void cleanDatabase() {
        productRepository.deleteAll();
    }

    @AfterEach
    void cleanDatabaseAfterTest() {
        productRepository.deleteAll();
    }

    @Test
    @DisplayName("RULE-001: Accept product names at minimum and maximum trimmed lengths")
    void shouldAcceptNameBoundaryLengths() throws Exception {
        createProduct("Abc", "ELECTRONICS", 10.0, 1)
                .andExpect(status().isCreated());
        createProduct("A".repeat(50), "BOOKS", 10.0, 1)
                .andExpect(status().isCreated());

        assertThat(productRepository.count()).isEqualTo(2);
    }

    @Test
    @DisplayName("RULE-001: Reject product names below and above trimmed length boundaries")
    void shouldRejectNameOutsideBoundaryLengthsWithoutChanges() throws Exception {
        long before = productRepository.count();

        createProduct("  ab  ", "ELECTRONICS", 10.0, 1)
                .andExpect(status().isBadRequest());
        createProduct("A".repeat(51), "BOOKS", 10.0, 1)
                .andExpect(status().isBadRequest());

        assertThat(productRepository.count()).isEqualTo(before);
    }

    @Test
    @DisplayName("RULE-001: Reject missing, null, empty, and whitespace-only product names")
    void shouldRejectInvalidMissingNameForms() throws Exception {
        long before = productRepository.count();

        postProduct(Map.of("description", "Missing", "price", 10.0, "quantity", 1, "category", "BOOKS"))
                .andExpect(status().isBadRequest());
        postProduct(Map.of("name", "", "description", "Empty", "price", 10.0, "quantity", 1, "category", "BOOKS"))
                .andExpect(status().isBadRequest());
        postProduct(Map.of("name", "   ", "description", "Blank", "price", 10.0, "quantity", 1, "category", "BOOKS"))
                .andExpect(status().isBadRequest());
        Map<String, Object> nullName = new HashMap<>();
        nullName.put("name", null);
        nullName.put("description", "Null");
        nullName.put("price", 10.0);
        nullName.put("quantity", 1);
        nullName.put("category", "BOOKS");
        postProduct(nullName).andExpect(status().isBadRequest());

        assertThat(productRepository.count()).isEqualTo(before);
    }

    @Test
    @DisplayName("RULE-002: Accept prices immediately above zero and at maximum")
    void shouldAcceptPriceBoundaries() throws Exception {
        createProduct("Small Price", "ELECTRONICS", 0.01, 1)
                .andExpect(status().isCreated());
        createProduct("Maximum Price", "BOOKS", 100000.0, 1)
                .andExpect(status().isCreated());

        assertThat(productRepository.count()).isEqualTo(2);
    }

    @Test
    @DisplayName("RULE-002: Reject zero, negative, and above-maximum prices")
    void shouldRejectInvalidPricesWithoutChanges() throws Exception {
        long before = productRepository.count();

        createProduct("Zero Price", "ELECTRONICS", 0.0, 1).andExpect(status().isBadRequest());
        createProduct("Negative Price", "ELECTRONICS", -0.01, 1).andExpect(status().isBadRequest());
        createProduct("High Price", "ELECTRONICS", 100000.01, 1).andExpect(status().isBadRequest());

        assertThat(productRepository.count()).isEqualTo(before);
    }

    @Test
    @DisplayName("RULE-003: Accept quantity minimum and maximum boundaries")
    void shouldAcceptQuantityBoundaries() throws Exception {
        createProduct("Zero Quantity", "GROCERY", 10.0, 0)
                .andExpect(status().isCreated());
        createProduct("Maximum Quantity", "GROCERY", 10.0, 1000)
                .andExpect(status().isCreated());

        assertThat(productRepository.count()).isEqualTo(2);
    }

    @Test
    @DisplayName("RULE-003: Reject quantities immediately below and above boundaries")
    void shouldRejectInvalidQuantitiesWithoutChanges() throws Exception {
        long before = productRepository.count();

        createProduct("Negative Quantity", "GROCERY", 10.0, -1)
                .andExpect(status().isBadRequest());
        createProduct("High Quantity", "GROCERY", 10.0, 1001)
                .andExpect(status().isBadRequest());

        assertThat(productRepository.count()).isEqualTo(before);
    }

    @Test
    @DisplayName("RULE-004: Accept every allowed category")
    void shouldAcceptAllowedCategories() throws Exception {
        for (String category : new String[]{"ELECTRONICS", "BOOKS", "CLOTHING", "GROCERY"}) {
            createProduct("Product " + category, category, 10.0, 1)
                    .andExpect(status().isCreated());
        }

        assertThat(productRepository.count()).isEqualTo(4);
    }

    @Test
    @DisplayName("RULE-004: Reject unsupported, missing, and null categories")
    void shouldRejectInvalidCategoriesWithoutChanges() throws Exception {
        long before = productRepository.count();

        createProduct("Unsupported", "SPORTS", 10.0, 1).andExpect(status().isBadRequest());
        postProduct(Map.of("name", "Missing", "description", "Missing", "price", 10.0, "quantity", 1))
                .andExpect(status().isBadRequest());
        postProduct(Map.of("name", "Empty", "description", "Empty", "price", 10.0, "quantity", 1,
                        "category", ""))
                .andExpect(status().isBadRequest());
        Map<String, Object> nullCategory = new HashMap<>();
        nullCategory.put("name", "Null");
        nullCategory.put("description", "Null");
        nullCategory.put("price", 10.0);
        nullCategory.put("quantity", 1);
        nullCategory.put("category", null);
        postProduct(nullCategory).andExpect(status().isBadRequest());

        assertThat(productRepository.count()).isEqualTo(before);
    }

    @Test
    @DisplayName("RULE-005: Reject duplicate product names and categories case-insensitively")
    void shouldRejectCaseInsensitiveDuplicate() throws Exception {
        createProduct("Keyboard", "ELECTRONICS", 20.0, 2)
                .andExpect(status().isCreated());

        createProduct("  KEYBOARD ", "ELECTRONICS", 30.0, 3)
                .andExpect(status().isConflict());

        assertThat(productRepository.count()).isEqualTo(1);
    }

    @Test
    @DisplayName("RULE-006: Retrieve an existing product with HTTP 200")
    void shouldRetrieveExistingProduct() throws Exception {
        Long id = extractId(createProduct("Existing", "BOOKS", 15.0, 4)
                .andExpect(status().isCreated()));

        mockMvc.perform(get("/api/products/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.name").value("Existing"));
    }

    @Test
    @DisplayName("RULE-006: Return HTTP 404 for a non-existing product")
    void shouldReturnNotFoundForMissingProduct() throws Exception {
        mockMvc.perform(get("/api/products/{id}", 999999))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("RULE-007: Update an existing product and preserve its ID")
    void shouldUpdateExistingProduct() throws Exception {
        Long id = extractId(createProduct("Before", "CLOTHING", 10.0, 5)
                .andExpect(status().isCreated()));

        postPut(id, "After", "CLOTHING", 12.0, 6)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.name").value("After"))
                .andExpect(jsonPath("$.price").value(12.0));

        Product saved = productRepository.findById(id).orElseThrow();
        assertThat(saved.getId()).isEqualTo(id);
        assertThat(saved.getName()).isEqualTo("After");
    }

    @Test
    @DisplayName("RULE-007: Return HTTP 404 when updating a non-existing product")
    void shouldReturnNotFoundWhenUpdatingMissingProduct() throws Exception {
        postPut(999999L, "Missing", "BOOKS", 10.0, 1)
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("RULE-007 and RULE-009: Invalid update must leave existing product unchanged")
    void shouldRejectInvalidUpdateWithoutChanges() throws Exception {
        Long id = extractId(createProduct("Original", "BOOKS", 10.0, 5)
                .andExpect(status().isCreated()));
        Product before = productRepository.findById(id).orElseThrow();

        postPut(id, "X", "BOOKS", -1.0, 1001)
                .andExpect(status().isBadRequest());

        Product after = productRepository.findById(id).orElseThrow();
        assertThat(after.getName()).isEqualTo(before.getName());
        assertThat(after.getPrice()).isEqualTo(before.getPrice());
        assertThat(after.getQuantity()).isEqualTo(before.getQuantity());
        assertThat(after.getCategory()).isEqualTo(before.getCategory());
        assertThat(after.getId()).isEqualTo(before.getId());
    }

    @Test
    @DisplayName("RULE-008: Delete an existing product with HTTP 204")
    void shouldDeleteExistingProduct() throws Exception {
        Long id = extractId(createProduct("Delete Me", "GROCERY", 5.0, 1)
                .andExpect(status().isCreated()));

        mockMvc.perform(delete("/api/products/{id}", id))
                .andExpect(status().isNoContent());

        assertThat(productRepository.existsById(id)).isFalse();
    }

    @Test
    @DisplayName("RULE-008: Return HTTP 404 when deleting a non-existing product")
    void shouldReturnNotFoundWhenDeletingMissingProduct() throws Exception {
        mockMvc.perform(delete("/api/products/{id}", 999999))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("RULE-009: Rejected create must leave database unchanged")
    void shouldLeaveDatabaseUnchangedAfterRejectedCreate() throws Exception {
        createProduct("Existing", "BOOKS", 10.0, 1).andExpect(status().isCreated());
        long before = productRepository.count();

        createProduct("Bad", "SPORTS", 10.0, 1).andExpect(status().isBadRequest());

        assertThat(productRepository.count()).isEqualTo(before);
    }

    @Test
    @DisplayName("RULE-010: Return all products")
    void shouldReturnAllProducts() throws Exception {
        createProduct("One", "BOOKS", 10.0, 1).andExpect(status().isCreated());
        createProduct("Two", "GROCERY", 20.0, 2).andExpect(status().isCreated());

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    @DisplayName("RULE-010: Return HTTP 200 with an empty array when no products exist")
    void shouldReturnEmptyProductArray() throws Exception {
        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    private org.springframework.test.web.servlet.ResultActions createProduct(
            String name,
            String category,
            double price,
            int quantity
    ) throws Exception {
        return postProduct(Map.of(
                "name", name,
                "description", "Description",
                "price", price,
                "quantity", quantity,
                "category", category
        ));
    }

    private org.springframework.test.web.servlet.ResultActions postPut(
            Long id,
            String name,
            String category,
            double price,
            int quantity
    ) throws Exception {
        return mockMvc.perform(put("/api/products/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(Map.of(
                        "name", name,
                        "description", "Updated",
                        "price", price,
                        "quantity", quantity,
                        "category", category
                ))));
    }

    private org.springframework.test.web.servlet.ResultActions postProduct(Object body) throws Exception {
        return mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(body)));
    }

    private Long extractId(org.springframework.test.web.servlet.ResultActions resultActions) throws Exception {
        JsonNode response = objectMapper.readTree(resultActions.andReturn().getResponse().getContentAsString());
        return response.get("id").asLong();
    }
}
