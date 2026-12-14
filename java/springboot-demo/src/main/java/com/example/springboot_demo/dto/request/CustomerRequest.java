package com.example.springboot_demo.dto.request;

import jakarta.validation.constraints.*;

public class CustomerRequest {

    @NotBlank(message = "Name is Required")
    @Size(min = 3, max = 25, message = "Name should be between 3 and 25 characters")
    private String name;

    @NotBlank(message = "Email is Required")
    @Email(message = "Enter a valid email address")
    private String email;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must contain exactly 10 digits")
    private String phone;

    CustomerRequest() {
    }

    // we can't use directly on Repository - becuase the CustomerRepository uses
    // Customer Object
    // Not a DTO object which just holds the data by controller
    // -> so we use a mapper / mapping to convert it into in Customer Object
    // DTO is used to transfer data between layers cleanly and securely
    public CustomerRequest(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
