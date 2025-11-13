package com.example.webshop.model;

public class CustomerInfo {
    private String name;
    private String address;
    private String email;

    // Konstruktor
    public CustomerInfo(String name, String address, String email) {
        this.name = name;
        this.address = address;
        this.email = email;
    }

    // Getter och Setter
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "CustomerInfo{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}