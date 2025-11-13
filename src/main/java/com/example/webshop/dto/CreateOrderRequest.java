package com.example.webshop.dto;

import java.util.List;

public class CreateOrderRequest {
    private CustomerInfoDTO customerInfo;
    private List<OrderItemDTO> items;

    // Getter och Setter
    public CustomerInfoDTO getCustomerInfo() { return customerInfo; }
    public void setCustomerInfo(CustomerInfoDTO customerInfo) { this.customerInfo = customerInfo; }

    public List<OrderItemDTO> getItems() { return items; }
    public void setItems(List<OrderItemDTO> items) { this.items = items; }

    // Inner DTO classes
    public static class CustomerInfoDTO {
        private String name;
        private String address;
        private String email;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }

    public static class OrderItemDTO {
        private Long productId;
        private int quantity;

        public Long getProductId() { return productId; }
        public void setProductId(Long productId) { this.productId = productId; }

        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
    }
}