package com.example.springboot_demo.repository;

import com.example.springboot_demo.Entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {

}
