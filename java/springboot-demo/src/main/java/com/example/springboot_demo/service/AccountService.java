package com.example.springboot_demo.service;

import com.example.springboot_demo.repository.AccountRepository;
import com.example.springboot_demo.repository.CustomerRepository;
import com.example.springboot_demo.Entity.Account;
import com.example.springboot_demo.Entity.Customer;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccountService {
    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;

    public AccountService(AccountRepository accountRepository, CustomerRepository customerRepository) {
        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
    }

    public Account createAccount(Long customerId, Account account) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer Not Found"));

        // customer is neccessary for an Account, if No Customer No account at all
        // Check if Customer exists, then set the Customer to have a relationship
        account.setCustomer(customer);

        return accountRepository.save(account);
    }

    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    public Optional<Account> getAccountById(Long id) {
        return accountRepository.findById(id);
    }

    public void deleteAccountById(Long id) {
        accountRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return accountRepository.existsById(id);
    }
}
