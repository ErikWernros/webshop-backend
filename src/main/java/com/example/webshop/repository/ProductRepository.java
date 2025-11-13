package com.example.webshop.repository;

import com.example.webshop.model.Product;
import com.example.webshop.service.DummyJsonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ProductRepository {
    private final List<Product> products = new ArrayList<>();
    private final DummyJsonService dummyJsonService;

    @Autowired
    public ProductRepository(DummyJsonService dummyJsonService) {
        this.dummyJsonService = dummyJsonService;
        System.out.println("=== PRODUCT REPOSITORY CONSTRUCTOR CALLED ===");
        initializeProducts();
    }

    private void initializeProducts() {
        System.out.println("=== INITIALIZING PRODUCTS ===");
        try {
            List<Product> fetchedProducts = dummyJsonService.fetchProductsFromApi();
            products.addAll(fetchedProducts);
            System.out.println("Webshop laddad med " + products.size() + " produkter");
        } catch (Exception e) {
            System.out.println("Error initializing products: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public List<Product> findAll() {
        return new ArrayList<>(products);
    }

    public Optional<Product> findById(Long id) {
        return products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst();
    }

    public Product save(Product product) {
        if (product.getId() == null) {
            long newId = products.stream()
                    .mapToLong(Product::getId)
                    .max()
                    .orElse(0) + 1;
            product.setId(newId);
        }
        products.add(product);
        return product;
    }
}