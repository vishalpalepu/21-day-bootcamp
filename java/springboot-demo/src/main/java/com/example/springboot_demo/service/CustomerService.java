package com.example.springboot_demo.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

import com.example.springboot_demo.model.Customer;

@Service
public class CustomerService {
    private final List<Customer> customers = new ArrayList<>();

    private Long nextId = 1L;

    public Customer createCustomer(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("the Customer data is empty");
        }
        Customer new_customer = customer.withId(nextId++);
        customers.add(new_customer);
        return new_customer;
    }

    public List<Customer> getAllCustomers() {
        return customers;
    }

    public Customer getCustomerById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Id Should not be Empty");
        }

        return customers.stream().filter(cus -> cus.id().equals(id)).findFirst().orElse(null);
    }

    public boolean deleteCustomer(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Id should not be null");
        }
        return customers.removeIf(customer -> customer.id().equals(id));
    }
}
