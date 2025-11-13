package com.example.webshop.service;

import com.example.webshop.model.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

@Service
public class DummyJsonService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String DUMMY_JSON_URL = "https://dummyjson.com/products";

    public List<Product> fetchProductsFromApi() {
        try {
            System.out.println("Hamtar produkter fran DummyJSON API...");
            
            ResponseEntity<DummyJsonResponse> response = restTemplate.getForEntity(
                DUMMY_JSON_URL, DummyJsonResponse.class);
            
            if (response.getBody() != null && response.getBody().products != null) {
                List<Product> products = convertToOurProducts(response.getBody().products);
                System.out.println("Hamtade " + products.size() + " produkter fran DummyJSON");
                return products;
            }
            
        } catch (Exception e) {
            System.out.println("Kunde inte hamta fran DummyJSON: " + e.getMessage());
            System.out.println("Anvander egna produkter som fallback...");
        }
        
        return createFallbackProducts();
    }

    private List<Product> convertToOurProducts(DummyJsonProduct[] dummyProducts) {
        List<Product> ourProducts = new ArrayList<>();
        long id = 1;
        
        for (DummyJsonProduct dummyProduct : dummyProducts) {
            Product product = new Product(
                id++,
                dummyProduct.title,
                dummyProduct.description,
                dummyProduct.price,
                dummyProduct.thumbnail,
                dummyProduct.stock
            );
            ourProducts.add(product);
        }
        
        return ourProducts;
    }

    private List<Product> createFallbackProducts() {
        System.out.println("Skapar egna produkter...");
        return Arrays.asList(
            new Product(1L, "Java Programming Book", "Learn Java programming from scratch", 299.00, 
                       "https://via.placeholder.com/150?text=Java+Book", 10),
            new Product(2L, "Spring Boot Guide", "Complete Spring Boot development guide", 199.00, 
                       "https://via.placeholder.com/150?text=Spring+Boot", 15),
            new Product(3L, "Web Development", "Fullstack web development course", 399.00, 
                       "https://via.placeholder.com/150?text=Web+Dev", 5)
        );
    }

    public static class DummyJsonResponse {
        public DummyJsonProduct[] products;
    }

    public static class DummyJsonProduct {
        public String title;
        public String description;
        public double price;
        public String thumbnail;
        public int stock;
    }
}