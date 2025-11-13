package com.example.webshop.service;

import com.example.webshop.model.Product;
import com.example.webshop.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void getAllProducts_ShouldReturnAllProducts() {
        // Arrange
        Product product1 = new Product(1L, "Product 1", "Description 1", 100.0, "image1.jpg", 10);
        Product product2 = new Product(2L, "Product 2", "Description 2", 200.0, "image2.jpg", 5);
        List<Product> expectedProducts = Arrays.asList(product1, product2);

        when(productRepository.findAll()).thenReturn(expectedProducts);

        // Act
        List<Product> actualProducts = productService.getAllProducts();

        // Assert
        assertEquals(2, actualProducts.size());
        assertEquals("Product 1", actualProducts.get(0).getName());
        verify(productRepository, times(1)).findAll();
    }

    @Test
    void getProductById_WhenProductExists_ShouldReturnProduct() {
        // Arrange
        Long productId = 1L;
        Product expectedProduct = new Product(productId, "Product 1", "Description 1", 100.0, "image1.jpg", 10);
        
        when(productRepository.findById(productId)).thenReturn(Optional.of(expectedProduct));

        // Act
        Optional<Product> actualProduct = productService.getProductById(productId);

        // Assert
        assertTrue(actualProduct.isPresent());
        assertEquals("Product 1", actualProduct.get().getName());
        verify(productRepository, times(1)).findById(productId);
    }

    @Test
    void getProductById_WhenProductNotExists_ShouldReturnEmpty() {
        // Arrange
        Long productId = 999L;
        when(productRepository.findById(productId)).thenReturn(Optional.empty());

        // Act
        Optional<Product> actualProduct = productService.getProductById(productId);

        // Assert
        assertFalse(actualProduct.isPresent());
        verify(productRepository, times(1)).findById(productId);
    }

    @Test
    void isProductAvailable_WhenProductHasEnoughStock_ShouldReturnTrue() {
        // Arrange
        Long productId = 1L;
        Product product = new Product(productId, "Product 1", "Description 1", 100.0, "image1.jpg", 10);
        
        when(productRepository.findById(productId)).thenReturn(Optional.of(product));

        // Act
        boolean isAvailable = productService.isProductAvailable(productId, 5);

        // Assert
        assertTrue(isAvailable);
    }

    @Test
    void isProductAvailable_WhenProductHasInsufficientStock_ShouldReturnFalse() {
        // Arrange
        Long productId = 1L;
        Product product = new Product(productId, "Product 1", "Description 1", 100.0, "image1.jpg", 3);
        
        when(productRepository.findById(productId)).thenReturn(Optional.of(product));

        // Act
        boolean isAvailable = productService.isProductAvailable(productId, 5);

        // Assert
        assertFalse(isAvailable);
    }

    @Test
    void isProductAvailable_WhenProductNotExists_ShouldReturnFalse() {
        // Arrange
        Long productId = 999L;
        when(productRepository.findById(productId)).thenReturn(Optional.empty());

        // Act
        boolean isAvailable = productService.isProductAvailable(productId, 1);

        // Assert
        assertFalse(isAvailable);
    }
}