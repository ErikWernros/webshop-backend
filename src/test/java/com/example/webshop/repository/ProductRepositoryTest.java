package com.example.webshop.repository;

import com.example.webshop.model.Product;
import com.example.webshop.service.DummyJsonService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductRepositoryTest {

    @Mock
    private DummyJsonService dummyJsonService;

    private ProductRepository productRepository;

    @BeforeEach
    void setUp() {
        // Skapa mockade produkter för testet
        List<Product> mockProducts = Arrays.asList(
            new Product(1L, "Test Product 1", "Description 1", 100.0, "image1.jpg", 10),
            new Product(2L, "Test Product 2", "Description 2", 200.0, "image2.jpg", 5)
        );

        when(dummyJsonService.fetchProductsFromApi()).thenReturn(mockProducts);

        // Skapa repository med mockad service
        productRepository = new ProductRepository(dummyJsonService);
    }

    @Test
    void findAll_ShouldReturnAllProducts() {
        // Act
        List<Product> products = productRepository.findAll();

        // Assert
        assertEquals(2, products.size());
        assertEquals("Test Product 1", products.get(0).getName());
        assertEquals("Test Product 2", products.get(1).getName());
    }

    @Test
    void findById_WhenProductExists_ShouldReturnProduct() {
        // Act
        Optional<Product> product = productRepository.findById(1L);

        // Assert
        assertTrue(product.isPresent());
        assertEquals("Test Product 1", product.get().getName());
        assertEquals(100.0, product.get().getPrice());
    }

    @Test
    void findById_WhenProductNotExists_ShouldReturnEmpty() {
        // Act
        Optional<Product> product = productRepository.findById(999L);

        // Assert
        assertFalse(product.isPresent());
    }

    @Test
    void save_WhenNewProduct_ShouldAssignIdAndAddToList() {
        // Arrange
        Product newProduct = new Product("New Product", "New Description", 150.0, "new.jpg", 8);

        // Act
        Product savedProduct = productRepository.save(newProduct);

        // Assert
        assertNotNull(savedProduct.getId());
        assertEquals(3L, savedProduct.getId()); // Next ID should be 3
        assertEquals("New Product", savedProduct.getName());

        // Verify it was added to the list
        List<Product> allProducts = productRepository.findAll();
        assertEquals(3, allProducts.size());
    }

    @Test
    void save_WhenExistingProduct_ShouldUpdateProduct() {
        // Arrange
        Product existingProduct = productRepository.findById(1L).get();
        existingProduct.setName("Updated Name");
        existingProduct.setPrice(999.0);

        // Act
        Product updatedProduct = productRepository.save(existingProduct);

        // Assert
        assertEquals("Updated Name", updatedProduct.getName());
        assertEquals(999.0, updatedProduct.getPrice());

        // Verify the product was updated in the list
        Product retrievedProduct = productRepository.findById(1L).get();
        assertEquals("Updated Name", retrievedProduct.getName());
    }
}