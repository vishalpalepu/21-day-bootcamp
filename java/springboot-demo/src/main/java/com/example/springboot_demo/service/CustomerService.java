package com.example.springboot_demo.service;

import com.example.springboot_demo.repository.CustomerRepository;
import com.example.springboot_demo.Entity.Customer;
import com.example.springboot_demo.dto.request.request;
import com.example.springboot_demo.dto.response.response;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    // 1. Accept request -> Map to Entity -> Save -> Map back to
    // response
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public response createCustomer(request request) {
        Customer customer = mapToEntity(request);
        Customer savedCustomer = customerRepository.save(customer);
        return mapToResponse(savedCustomer);
    }

    public List<response> getAllCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public Optional<response> getCustomerById(Long id) {
        return customerRepository.findById(id).map(this::mapToResponse);
    }

    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return customerRepository.existsById(id);
    }

    private Customer mapToEntity(request request) {
        Customer customer = new Customer();

        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());
        return customer;
    }

    private response mapToResponse(Customer customer) {
        response response = new response();

        response.setId(customer.getId());
        response.setName(customer.getName());
        response.setEmail(customer.getEmail());
        response.setPhone(customer.getPhone());
        return response;
    }
}
