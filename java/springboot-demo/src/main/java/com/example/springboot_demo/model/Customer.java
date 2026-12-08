package com.example.springboot_demo.model;

public record Customer(Long id, String name, String email) {
    public Customer withId(Long newId) {
        return new Customer(newId, this.name, this.email);
    }
}