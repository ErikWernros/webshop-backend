package com.example.webshop.model;

public class OrderItem {
    private Long productId;
    private int quantity;
    private double priceAtPurchase;

    // Konstruktor
    public OrderItem(Long productId, int quantity, double priceAtPurchase) {
        this.productId = productId;
        this.quantity = quantity;
        this.priceAtPurchase = priceAtPurchase;
    }

    // Getter och Setter
    public Long getProductId() { 
        return productId; 
    }
    
    public void setProductId(Long productId) { 
        this.productId = productId; 
    }

    public int getQuantity() { 
        return quantity; 
    }
    
    public void setQuantity(int quantity) { 
        this.quantity = quantity; 
    }

    public double getPriceAtPurchase() { 
        return priceAtPurchase; 
    }
    
    public void setPriceAtPurchase(double priceAtPurchase) { 
        this.priceAtPurchase = priceAtPurchase; 
    }

    @Override
    public String toString() {
        return "OrderItem{" +
                "productId=" + productId +
                ", quantity=" + quantity +
                ", priceAtPurchase=" + priceAtPurchase +
                '}';
    }
}