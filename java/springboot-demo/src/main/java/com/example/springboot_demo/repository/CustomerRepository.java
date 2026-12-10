package com.example.springboot_demo.repository;

import com.example.springboot_demo.Entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;// 

// JpaRepository is an interface that provides CRUD (Create, Read, Update, Delete) operations for an entity.

// <Customer, Long> :-> Customer: The entity this repository manages., Long: The data type of the entity's primary key (id).
public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
